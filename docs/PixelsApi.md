# PixelsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**pixelsDelete**](PixelsApi.md#pixelsDelete) | **DELETE** /pixels/{provider} | Remove a provider’s pixel from the page. |
| [**pixelsList**](PixelsApi.md#pixelsList) | **GET** /pixels | Tracking pixels on the main page, and the providers that can be added. |
| [**pixelsSet**](PixelsApi.md#pixelsSet) | **PUT** /pixels/{provider} | Add or change a provider’s pixel id (paid plans). An empty id removes it. |


<a id="pixelsDelete"></a>
# **pixelsDelete**
> Object pixelsDelete(provider, idempotencyKey)

Remove a provider’s pixel from the page.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.PixelsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://linkyhub.net/api/v3");
    
    // Configure HTTP bearer authorization: personalKey
    HttpBearerAuth personalKey = (HttpBearerAuth) defaultClient.getAuthentication("personalKey");
    personalKey.setBearerToken("BEARER TOKEN");

    // Configure OAuth2 access token for authorization: atlas
    OAuth atlas = (OAuth) defaultClient.getAuthentication("atlas");
    atlas.setAccessToken("YOUR ACCESS TOKEN");

    PixelsApi apiInstance = new PixelsApi(defaultClient);
    String provider = "COOKIEMUNCH"; // String | 
    String idempotencyKey = "idempotencyKey_example"; // String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
    try {
      Object result = apiInstance.pixelsDelete(provider, idempotencyKey);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PixelsApi#pixelsDelete");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **provider** | **String**|  | [enum: COOKIEMUNCH, COOKIEBOT, ONETRUST, USERCENTRICS, TERMLY, IUBENDA, LUCIDA, GA4, GTM, PLAUSIBLE, FATHOM, UMAMI, POSTHOG, DATADOG, MATOMO, CLARITY, META, TIKTOK, PINTEREST, SNAP, LINKEDIN, X, REDDIT, GOOGLE_ADS, MICROSOFT_ADS, HOTJAR, MIXPANEL, AMPLITUDE, SEGMENT, KLAVIYO, SIMPLE_ANALYTICS, DIDOMI, COOKIEYES, OSANO, AXEPTIO] |
| **idempotencyKey** | **String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

**Object**

### Authorization

[personalKey](../README.md#personalKey), [atlas](../README.md#atlas)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Done. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |
| **0** | An error. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |

<a id="pixelsList"></a>
# **pixelsList**
> PagesList200Response pixelsList()

Tracking pixels on the main page, and the providers that can be added.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.PixelsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://linkyhub.net/api/v3");
    
    // Configure HTTP bearer authorization: personalKey
    HttpBearerAuth personalKey = (HttpBearerAuth) defaultClient.getAuthentication("personalKey");
    personalKey.setBearerToken("BEARER TOKEN");

    // Configure OAuth2 access token for authorization: atlas
    OAuth atlas = (OAuth) defaultClient.getAuthentication("atlas");
    atlas.setAccessToken("YOUR ACCESS TOKEN");

    PixelsApi apiInstance = new PixelsApi(defaultClient);
    try {
      PagesList200Response result = apiInstance.pixelsList();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PixelsApi#pixelsList");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**PagesList200Response**](PagesList200Response.md)

### Authorization

[personalKey](../README.md#personalKey), [atlas](../README.md#atlas)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Done. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |
| **0** | An error. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |

<a id="pixelsSet"></a>
# **pixelsSet**
> Object pixelsSet(provider, pixelsSetRequest, idempotencyKey)

Add or change a provider’s pixel id (paid plans). An empty id removes it.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.PixelsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://linkyhub.net/api/v3");
    
    // Configure HTTP bearer authorization: personalKey
    HttpBearerAuth personalKey = (HttpBearerAuth) defaultClient.getAuthentication("personalKey");
    personalKey.setBearerToken("BEARER TOKEN");

    // Configure OAuth2 access token for authorization: atlas
    OAuth atlas = (OAuth) defaultClient.getAuthentication("atlas");
    atlas.setAccessToken("YOUR ACCESS TOKEN");

    PixelsApi apiInstance = new PixelsApi(defaultClient);
    String provider = "COOKIEMUNCH"; // String | 
    PixelsSetRequest pixelsSetRequest = new PixelsSetRequest(); // PixelsSetRequest | 
    String idempotencyKey = "idempotencyKey_example"; // String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
    try {
      Object result = apiInstance.pixelsSet(provider, pixelsSetRequest, idempotencyKey);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PixelsApi#pixelsSet");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **provider** | **String**|  | [enum: COOKIEMUNCH, COOKIEBOT, ONETRUST, USERCENTRICS, TERMLY, IUBENDA, LUCIDA, GA4, GTM, PLAUSIBLE, FATHOM, UMAMI, POSTHOG, DATADOG, MATOMO, CLARITY, META, TIKTOK, PINTEREST, SNAP, LINKEDIN, X, REDDIT, GOOGLE_ADS, MICROSOFT_ADS, HOTJAR, MIXPANEL, AMPLITUDE, SEGMENT, KLAVIYO, SIMPLE_ANALYTICS, DIDOMI, COOKIEYES, OSANO, AXEPTIO] |
| **pixelsSetRequest** | [**PixelsSetRequest**](PixelsSetRequest.md)|  | |
| **idempotencyKey** | **String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

**Object**

### Authorization

[personalKey](../README.md#personalKey), [atlas](../README.md#atlas)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Done. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |
| **0** | An error. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |

