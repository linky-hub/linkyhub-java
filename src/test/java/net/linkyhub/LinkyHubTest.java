package net.linkyhub;

import static org.junit.jupiter.api.Assertions.*;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.linkyhub.api.ProfileApi;
import org.junit.jupiter.api.Test;

class LinkyHubTest {
    @Test
    void retryDelayRules() {
        assertEquals(Duration.ofSeconds(2), LinkyHub.retryDelay(429, "POST", false, "2", 0, 3));
        assertEquals(Duration.ofMillis(1000), LinkyHub.retryDelay(503, "GET", false, null, 1, 3));
        assertNull(LinkyHub.retryDelay(503, "POST", false, null, 0, 3));
        assertNotNull(LinkyHub.retryDelay(503, "POST", true, null, 0, 3));
        assertNull(LinkyHub.retryDelay(429, "GET", false, "1", 3, 3));
        assertNull(LinkyHub.retryDelay(404, "GET", false, null, 0, 3));
        assertEquals(Duration.ofSeconds(60), LinkyHub.retryDelay(429, "GET", false, "3600", 0, 3));
    }

    @Test
    void sendsTokenAndRetries429() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        AtomicInteger calls = new AtomicInteger();
        List<String> auth = new ArrayList<>();
        server.createContext("/api/v3/me", ex -> {
            auth.add(ex.getRequestHeaders().getFirst("Authorization"));
            byte[] body;
            if (calls.incrementAndGet() == 1) {
                ex.getResponseHeaders().add("Retry-After", "0");
                body = "{\"error\":\"rate_limited\",\"message\":\"slow down\"}".getBytes();
                ex.sendResponseHeaders(429, body.length);
            } else {
                ex.getResponseHeaders().add("Content-Type", "application/json");
                body = "{\"data\":{\"id\":\"user_1\",\"username\":\"ana\",\"displayName\":null,\"avatarUrl\":null,\"url\":null},\"id\":\"user_1\"}".getBytes();
                ex.sendResponseHeaders(200, body.length);
            }
            ex.getResponseBody().write(body);
            ex.close();
        });
        server.start();
        try {
            LinkyHub hub = LinkyHub.builder().apiKey("lh_test")
                    .baseUrl("http://127.0.0.1:" + server.getAddress().getPort() + "/api/v3/").build();
            assertEquals("user_1", hub.api(ProfileApi::new).profileGet().getData().getId());
            assertEquals(2, calls.get());
            assertEquals(List.of("Bearer lh_test", "Bearer lh_test"), auth);
        } finally {
            server.stop(0);
        }
    }
}
