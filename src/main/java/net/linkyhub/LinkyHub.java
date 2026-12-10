package net.linkyhub;

import java.io.IOException;
import java.time.Duration;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import net.linkyhub.client.ApiClient;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * Entry point to the Linky Hub API.
 *
 * <pre>{@code
 * LinkyHub hub = LinkyHub.builder().apiKey(System.getenv("LINKYHUB_API_KEY")).build();
 * LinksApi links = hub.api(LinksApi::new);
 * }</pre>
 */
public final class LinkyHub {
    public static final String DEFAULT_BASE_URL = "https://linkyhub.net/api/v3";

    private final ApiClient apiClient;

    private LinkyHub(Builder b) {
        OkHttpClient http = new OkHttpClient.Builder()
                .addInterceptor(new AuthAndRetry(b.token, b.maxRetries))
                .build();
        apiClient = new ApiClient(http);
        apiClient.setBasePath(b.baseUrl);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** The generated client, configured with auth, base URL and retries. */
    public ApiClient apiClient() {
        return apiClient;
    }

    /** Creates any generated API class on this client, e.g. {@code hub.api(LinksApi::new)}. */
    public <T> T api(Function<ApiClient, T> factory) {
        return factory.apply(apiClient);
    }

    public static final class Builder {
        private String token;
        private String baseUrl = DEFAULT_BASE_URL;
        private int maxRetries = 3;

        /** A personal API key (Dashboard, Developers, API keys). */
        public Builder apiKey(String apiKey) {
            this.token = apiKey;
            return this;
        }

        /** An OAuth access token from Atlas. */
        public Builder accessToken(String accessToken) {
            this.token = accessToken;
            return this;
        }

        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl.replaceAll("/+$", "");
            return this;
        }

        /** Retries on 429 and 5xx; 0 turns retries off. Default 3. */
        public Builder maxRetries(int maxRetries) {
            this.maxRetries = maxRetries;
            return this;
        }

        public LinkyHub build() {
            Objects.requireNonNull(token, "apiKey or accessToken is required");
            return new LinkyHub(this);
        }
    }

    static final Set<String> IDEMPOTENT = Set.of("GET", "HEAD", "OPTIONS", "PUT", "DELETE");

    /**
     * How long to wait before retry {@code attempt} (0-based), or null to give up.
     * 429 is always retried (the request was refused); 5xx only when repeating it is safe.
     */
    static Duration retryDelay(int status, String method, boolean hasIdempotencyKey, String retryAfter, int attempt, int maxRetries) {
        if (attempt >= maxRetries) return null;
        boolean retryable = status == 429
                || (status >= 500 && (IDEMPOTENT.contains(method) || hasIdempotencyKey));
        if (!retryable) return null;
        if (retryAfter != null) {
            try {
                long s = Long.parseLong(retryAfter.trim());
                if (s >= 0) return Duration.ofSeconds(Math.min(s, 60));
            } catch (NumberFormatException ignored) {
                // HTTP-date form is not sent by Linky Hub; fall back to backoff.
            }
        }
        return Duration.ofMillis(Math.min(500L << attempt, 8000L));
    }

    private static final class AuthAndRetry implements Interceptor {
        private final String token;
        private final int maxRetries;

        AuthAndRetry(String token, int maxRetries) {
            this.token = token;
            this.maxRetries = maxRetries;
        }

        @Override
        public Response intercept(Chain chain) throws IOException {
            Request req = chain.request().newBuilder()
                    .header("Authorization", "Bearer " + token)
                    .header("User-Agent", "linkyhub-java")
                    .build();
            for (int attempt = 0; ; attempt++) {
                Response res = chain.proceed(req);
                Duration wait = retryDelay(res.code(), req.method(), req.header("Idempotency-Key") != null,
                        res.header("Retry-After"), attempt, maxRetries);
                if (wait == null) return res;
                res.close();
                try {
                    Thread.sleep(wait.toMillis());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IOException("interrupted while waiting to retry", e);
                }
            }
        }
    }
}
