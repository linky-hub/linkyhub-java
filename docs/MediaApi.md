# MediaApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**mediaFonts**](MediaApi.md#mediaFonts) | **POST** /media/fonts | Upload a custom font (Pro; multipart part \&quot;file\&quot;; WOFF2, WOFF, TTF or OTF, ≤2 MB; 10 font uploads an hour; rebuilt and stored as WOFF2). Use the url in theme.typography.customFonts. |
| [**mediaUpload**](MediaApi.md#mediaUpload) | **POST** /media | Upload an image or SVG icon (multipart, part \&quot;file\&quot;; images ≤8 MB, SVG ≤100 KB, sanitised) and get a URL for product images or block settings. |
| [**mediaVideos**](MediaApi.md#mediaVideos) | **POST** /media/videos | Upload a video (Pro) for a video background or block: multipart part \&quot;file\&quot;, or the raw bytes with Content-Type: video/mp4|video/webm|video/quicktime and options in the query (≤200 MB either way, streamed to disk; 10 video uploads an hour). MP4, MOV or WebM in; out comes a web-ready H.264 MP4 (faststart, longest side &#x60;width&#x60;, default 720) and a WebP poster. Optional start, duration (≤120 s), mute. |


<a id="mediaFonts"></a>
# **mediaFonts**
> Object mediaFonts(_file, idempotencyKey, family)

Upload a custom font (Pro; multipart part \&quot;file\&quot;; WOFF2, WOFF, TTF or OTF, ≤2 MB; 10 font uploads an hour; rebuilt and stored as WOFF2). Use the url in theme.typography.customFonts.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.MediaApi;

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

    MediaApi apiInstance = new MediaApi(defaultClient);
    String _file = "_file_example"; // String | 
    String idempotencyKey = "idempotencyKey_example"; // String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
    String family = "family_example"; // String | Echoed back, for customFonts.
    try {
      Object result = apiInstance.mediaFonts(_file, idempotencyKey, family);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MediaApi#mediaFonts");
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
| **_file** | **String**|  | |
| **idempotencyKey** | **String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |
| **family** | **String**| Echoed back, for customFonts. | [optional] |

### Return type

**Object**

### Authorization

[personalKey](../README.md#personalKey), [atlas](../README.md#atlas)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Done. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |
| **0** | An error. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |

<a id="mediaUpload"></a>
# **mediaUpload**
> Object mediaUpload(_file, idempotencyKey)

Upload an image or SVG icon (multipart, part \&quot;file\&quot;; images ≤8 MB, SVG ≤100 KB, sanitised) and get a URL for product images or block settings.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.MediaApi;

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

    MediaApi apiInstance = new MediaApi(defaultClient);
    String _file = "_file_example"; // String | 
    String idempotencyKey = "idempotencyKey_example"; // String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
    try {
      Object result = apiInstance.mediaUpload(_file, idempotencyKey);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MediaApi#mediaUpload");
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
| **_file** | **String**|  | |
| **idempotencyKey** | **String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

**Object**

### Authorization

[personalKey](../README.md#personalKey), [atlas](../README.md#atlas)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Done. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |
| **0** | An error. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |

<a id="mediaVideos"></a>
# **mediaVideos**
> Object mediaVideos(_file, idempotencyKey, width, start, duration, mute)

Upload a video (Pro) for a video background or block: multipart part \&quot;file\&quot;, or the raw bytes with Content-Type: video/mp4|video/webm|video/quicktime and options in the query (≤200 MB either way, streamed to disk; 10 video uploads an hour). MP4, MOV or WebM in; out comes a web-ready H.264 MP4 (faststart, longest side &#x60;width&#x60;, default 720) and a WebP poster. Optional start, duration (≤120 s), mute.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.MediaApi;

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

    MediaApi apiInstance = new MediaApi(defaultClient);
    String _file = "_file_example"; // String | 
    String idempotencyKey = "idempotencyKey_example"; // String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
    Integer width = 56; // Integer | Longest side of the output in px (default 720).
    BigDecimal start = new BigDecimal(78); // BigDecimal | Seconds to skip from the start.
    BigDecimal duration = new BigDecimal(78); // BigDecimal | Seconds to keep (max 120).
    Boolean mute = true; // Boolean | Drop the audio track.
    try {
      Object result = apiInstance.mediaVideos(_file, idempotencyKey, width, start, duration, mute);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MediaApi#mediaVideos");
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
| **_file** | **String**|  | |
| **idempotencyKey** | **String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |
| **width** | **Integer**| Longest side of the output in px (default 720). | [optional] |
| **start** | **BigDecimal**| Seconds to skip from the start. | [optional] |
| **duration** | **BigDecimal**| Seconds to keep (max 120). | [optional] |
| **mute** | **Boolean**| Drop the audio track. | [optional] |

### Return type

**Object**

### Authorization

[personalKey](../README.md#personalKey), [atlas](../README.md#atlas)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Done. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |
| **0** | An error. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |

