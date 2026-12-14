# QrApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**qrGet**](QrApi.md#qrGet) | **GET** /qr | An SVG QR code pointing at the creator’s page, in their colours and optionally with their avatar. |


<a id="qrGet"></a>
# **qrGet**
> Object qrGet(foreground, background, size, logo, margin, track, utmMedium, shortLinkId)

An SVG QR code pointing at the creator’s page, in their colours and optionally with their avatar.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.QrApi;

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

    QrApi apiInstance = new QrApi(defaultClient);
    String foreground = "foreground_example"; // String | 
    String background = "background_example"; // String | 
    Integer size = 56; // Integer | 
    Boolean logo = true; // Boolean | 
    Integer margin = 56; // Integer | 
    Boolean track = true; // Boolean | 
    String utmMedium = "utmMedium_example"; // String | 
    String shortLinkId = "shortLinkId_example"; // String | 
    try {
      Object result = apiInstance.qrGet(foreground, background, size, logo, margin, track, utmMedium, shortLinkId);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling QrApi#qrGet");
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
| **foreground** | **String**|  | [optional] |
| **background** | **String**|  | [optional] |
| **size** | **Integer**|  | [optional] |
| **logo** | **Boolean**|  | [optional] |
| **margin** | **Integer**|  | [optional] |
| **track** | **Boolean**|  | [optional] |
| **utmMedium** | **String**|  | [optional] |
| **shortLinkId** | **String**|  | [optional] |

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

