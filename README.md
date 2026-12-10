# Linky Hub Java SDK

Official Java client for the [Linky Hub API](https://linkyhub.net/api/v3) (v3). Java 11+.

The API classes in `net.linkyhub.api` and the models in `net.linkyhub.model` are generated from the
[OpenAPI spec](https://github.com/linky-hub/linkyhub-openapi). `net.linkyhub.LinkyHub` is a small
hand-written entry point that adds auth, a base URL override and retries.

## Install

```xml
<dependency>
  <groupId>net.linkyhub</groupId>
  <artifactId>linkyhub</artifactId>
  <version>0.1.0</version>
</dependency>
```

Gradle: `implementation("net.linkyhub:linkyhub:0.1.0")`

## Quick start

```java
import net.linkyhub.LinkyHub;
import net.linkyhub.api.LinksApi;
import net.linkyhub.api.ProfileApi;
import net.linkyhub.model.LinksCreateRequest;

LinkyHub hub = LinkyHub.builder()
    .apiKey(System.getenv("LINKYHUB_API_KEY"))   // a personal API key
    .build();

// Who am I?
var me = hub.api(ProfileApi::new).profileGet().getData();
System.out.println(me.getUsername());

// Short links
LinksApi links = hub.api(LinksApi::new);
links.linksList().getData().forEach(System.out::println);
links.linksCreate(new LinksCreateRequest().destination("https://example.com"));
```

Every operation in the spec is a method on the API class for its tag (`OrdersApi`, `ProductsApi`, ...),
named after its `operationId` (`orders.list` becomes `ordersList`). See [docs/](docs) for all of them.

### Acting for a creator (OAuth)

Apps get access tokens from Atlas (OAuth 2.1 with PKCE). Pass the creator's token instead of an API key:

```java
LinkyHub hub = LinkyHub.builder().accessToken(accessToken).build();
```

### Options

```java
LinkyHub.builder()
    .apiKey(key)
    .baseUrl("https://staging.example.com/api/v3") // default https://linkyhub.net/api/v3
    .maxRetries(5)                                 // default 3, 0 turns retries off
    .build();
```

Retries: `429` is retried after `Retry-After` seconds; `5xx` is retried with exponential backoff
for `GET`, `HEAD`, `PUT`, `DELETE` and for any request carrying an `Idempotency-Key` header.

### Errors

A non-2xx answer throws `net.linkyhub.client.ApiException`. `getCode()` is the HTTP status and
`getResponseBody()` holds `{"error": "...", "message": "..."}`; branch on `error`
(`insufficient_scope`, `not_found`, `rate_limited`, ...).

## Webhooks

Verify webhook deliveries with [linkyhub-webhooks-java](https://github.com/linky-hub/linkyhub-webhooks-java).

## Regenerating

```bash
./scripts/regenerate.sh   # needs Node and a JDK; fetches the latest spec, then regenerates api/, model/, client/ and docs/
mvn test
```

## License

MIT
