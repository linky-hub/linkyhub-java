# DomainsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**domainsCreate**](DomainsApi.md#domainsCreate) | **POST** /domains | Connect a custom domain (Pro). Returns the TXT token to publish, and &#x60;connectUrl&#x60; when the domain’s DNS host supports Domain Connect (one click adds both records; else null); then call domains.verify. |
| [**domainsDelete**](DomainsApi.md#domainsDelete) | **DELETE** /domains/{domainId} | Disconnect a custom domain. The page stays at its Linky Hub address. |
| [**domainsList**](DomainsApi.md#domainsList) | **GET** /domains | Custom domains, their status, and the DNS records each one needs. |
| [**domainsVerify**](DomainsApi.md#domainsVerify) | **POST** /domains/{domainId}/verify | Check the domain’s TXT and CNAME records and advance its status. |


<a id="domainsCreate"></a>
# **domainsCreate**
> Object domainsCreate(domainsCreateRequest, idempotencyKey)

Connect a custom domain (Pro). Returns the TXT token to publish, and &#x60;connectUrl&#x60; when the domain’s DNS host supports Domain Connect (one click adds both records; else null); then call domains.verify.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.DomainsApi;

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

    DomainsApi apiInstance = new DomainsApi(defaultClient);
    DomainsCreateRequest domainsCreateRequest = new DomainsCreateRequest(); // DomainsCreateRequest | 
    String idempotencyKey = "idempotencyKey_example"; // String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
    try {
      Object result = apiInstance.domainsCreate(domainsCreateRequest, idempotencyKey);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DomainsApi#domainsCreate");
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
| **domainsCreateRequest** | [**DomainsCreateRequest**](DomainsCreateRequest.md)|  | |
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
| **201** | Done. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |
| **0** | An error. |  * RateLimit-Limit - Requests allowed in the current window. <br>  * RateLimit-Remaining - Requests left in the current window. <br>  * RateLimit-Reset - Seconds until the window resets. <br>  |

<a id="domainsDelete"></a>
# **domainsDelete**
> Object domainsDelete(domainId, idempotencyKey)

Disconnect a custom domain. The page stays at its Linky Hub address.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.DomainsApi;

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

    DomainsApi apiInstance = new DomainsApi(defaultClient);
    String domainId = "domainId_example"; // String | 
    String idempotencyKey = "idempotencyKey_example"; // String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
    try {
      Object result = apiInstance.domainsDelete(domainId, idempotencyKey);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DomainsApi#domainsDelete");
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
| **domainId** | **String**|  | |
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

<a id="domainsList"></a>
# **domainsList**
> PagesList200Response domainsList()

Custom domains, their status, and the DNS records each one needs.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.DomainsApi;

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

    DomainsApi apiInstance = new DomainsApi(defaultClient);
    try {
      PagesList200Response result = apiInstance.domainsList();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DomainsApi#domainsList");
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

<a id="domainsVerify"></a>
# **domainsVerify**
> Object domainsVerify(domainId, idempotencyKey)

Check the domain’s TXT and CNAME records and advance its status.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.DomainsApi;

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

    DomainsApi apiInstance = new DomainsApi(defaultClient);
    String domainId = "domainId_example"; // String | 
    String idempotencyKey = "idempotencyKey_example"; // String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
    try {
      Object result = apiInstance.domainsVerify(domainId, idempotencyKey);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling DomainsApi#domainsVerify");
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
| **domainId** | **String**|  | |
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

