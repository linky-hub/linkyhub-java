# TemplatesApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**templatesList**](TemplatesApi.md#templatesList) | **GET** /templates | Templates that can be applied to a page, with a preview of each and whether the plan allows it. |
| [**templatesSubmissions**](TemplatesApi.md#templatesSubmissions) | **GET** /templates/submissions | Templates the creator has submitted to the gallery, and where each is in review. |
| [**templatesSubmit**](TemplatesApi.md#templatesSubmit) | **POST** /templates/submissions | Submit the page’s layout and look to the template gallery. Links and text are stripped first. |
| [**templatesWithdraw**](TemplatesApi.md#templatesWithdraw) | **DELETE** /templates/submissions/{templateId} | Withdraw a submission that is still waiting for review. |


<a id="templatesList"></a>
# **templatesList**
> PagesList200Response templatesList()

Templates that can be applied to a page, with a preview of each and whether the plan allows it.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.TemplatesApi;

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

    TemplatesApi apiInstance = new TemplatesApi(defaultClient);
    try {
      PagesList200Response result = apiInstance.templatesList();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TemplatesApi#templatesList");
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

<a id="templatesSubmissions"></a>
# **templatesSubmissions**
> Object templatesSubmissions()

Templates the creator has submitted to the gallery, and where each is in review.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.TemplatesApi;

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

    TemplatesApi apiInstance = new TemplatesApi(defaultClient);
    try {
      Object result = apiInstance.templatesSubmissions();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TemplatesApi#templatesSubmissions");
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

<a id="templatesSubmit"></a>
# **templatesSubmit**
> Object templatesSubmit(templatesSubmitRequest)

Submit the page’s layout and look to the template gallery. Links and text are stripped first.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.TemplatesApi;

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

    TemplatesApi apiInstance = new TemplatesApi(defaultClient);
    TemplatesSubmitRequest templatesSubmitRequest = new TemplatesSubmitRequest(); // TemplatesSubmitRequest | 
    try {
      Object result = apiInstance.templatesSubmit(templatesSubmitRequest);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TemplatesApi#templatesSubmit");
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
| **templatesSubmitRequest** | [**TemplatesSubmitRequest**](TemplatesSubmitRequest.md)|  | |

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

<a id="templatesWithdraw"></a>
# **templatesWithdraw**
> Object templatesWithdraw(templateId)

Withdraw a submission that is still waiting for review.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.TemplatesApi;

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

    TemplatesApi apiInstance = new TemplatesApi(defaultClient);
    String templateId = "templateId_example"; // String | 
    try {
      Object result = apiInstance.templatesWithdraw(templateId);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling TemplatesApi#templatesWithdraw");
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
| **templateId** | **String**|  | |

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

