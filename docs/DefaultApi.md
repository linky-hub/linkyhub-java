# DefaultApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**webhookEventRegistration**](DefaultApi.md#webhookEventRegistration) | **POST** /event.registration | Delivered by Atlas as &#x60;event.registration&#x60; to apps granted events:read. |
| [**webhookInventoryLow**](DefaultApi.md#webhookInventoryLow) | **POST** /inventory.low | Delivered by Atlas as &#x60;inventory.low&#x60; to apps granted products:read. |
| [**webhookLinkClicked**](DefaultApi.md#webhookLinkClicked) | **POST** /link.clicked | Delivered by Atlas as &#x60;link.clicked&#x60; to apps granted analytics:read. |
| [**webhookOrderFulfilled**](DefaultApi.md#webhookOrderFulfilled) | **POST** /order.fulfilled | Delivered by Atlas as &#x60;order.fulfilled&#x60; to apps granted orders:read. |
| [**webhookOrderPaid**](DefaultApi.md#webhookOrderPaid) | **POST** /order.paid | Delivered by Atlas as &#x60;order.paid&#x60; to apps granted orders:read. |
| [**webhookOrderRefunded**](DefaultApi.md#webhookOrderRefunded) | **POST** /order.refunded | Delivered by Atlas as &#x60;order.refunded&#x60; to apps granted orders:read. |
| [**webhookProductUpdated**](DefaultApi.md#webhookProductUpdated) | **POST** /product.updated | Delivered by Atlas as &#x60;product.updated&#x60; to apps granted products:read. |
| [**webhookSubscriberCreated**](DefaultApi.md#webhookSubscriberCreated) | **POST** /subscriber.created | Delivered by Atlas as &#x60;subscriber.created&#x60; to apps granted audience:read. |


<a id="webhookEventRegistration"></a>
# **webhookEventRegistration**
> webhookEventRegistration(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;event.registration&#x60; to apps granted events:read.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.models.*;
import net.linkyhub.api.DefaultApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://linkyhub.net/api/v3");

    DefaultApi apiInstance = new DefaultApi(defaultClient);
    WebhookOrderPaidRequest webhookOrderPaidRequest = new WebhookOrderPaidRequest(); // WebhookOrderPaidRequest | 
    try {
      apiInstance.webhookEventRegistration(webhookOrderPaidRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling DefaultApi#webhookEventRegistration");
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
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **2XX** | Received. |  -  |

<a id="webhookInventoryLow"></a>
# **webhookInventoryLow**
> webhookInventoryLow(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;inventory.low&#x60; to apps granted products:read.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.models.*;
import net.linkyhub.api.DefaultApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://linkyhub.net/api/v3");

    DefaultApi apiInstance = new DefaultApi(defaultClient);
    WebhookOrderPaidRequest webhookOrderPaidRequest = new WebhookOrderPaidRequest(); // WebhookOrderPaidRequest | 
    try {
      apiInstance.webhookInventoryLow(webhookOrderPaidRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling DefaultApi#webhookInventoryLow");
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
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **2XX** | Received. |  -  |

<a id="webhookLinkClicked"></a>
# **webhookLinkClicked**
> webhookLinkClicked(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;link.clicked&#x60; to apps granted analytics:read.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.models.*;
import net.linkyhub.api.DefaultApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://linkyhub.net/api/v3");

    DefaultApi apiInstance = new DefaultApi(defaultClient);
    WebhookOrderPaidRequest webhookOrderPaidRequest = new WebhookOrderPaidRequest(); // WebhookOrderPaidRequest | 
    try {
      apiInstance.webhookLinkClicked(webhookOrderPaidRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling DefaultApi#webhookLinkClicked");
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
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **2XX** | Received. |  -  |

<a id="webhookOrderFulfilled"></a>
# **webhookOrderFulfilled**
> webhookOrderFulfilled(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;order.fulfilled&#x60; to apps granted orders:read.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.models.*;
import net.linkyhub.api.DefaultApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://linkyhub.net/api/v3");

    DefaultApi apiInstance = new DefaultApi(defaultClient);
    WebhookOrderPaidRequest webhookOrderPaidRequest = new WebhookOrderPaidRequest(); // WebhookOrderPaidRequest | 
    try {
      apiInstance.webhookOrderFulfilled(webhookOrderPaidRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling DefaultApi#webhookOrderFulfilled");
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
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **2XX** | Received. |  -  |

<a id="webhookOrderPaid"></a>
# **webhookOrderPaid**
> webhookOrderPaid(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;order.paid&#x60; to apps granted orders:read.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.models.*;
import net.linkyhub.api.DefaultApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://linkyhub.net/api/v3");

    DefaultApi apiInstance = new DefaultApi(defaultClient);
    WebhookOrderPaidRequest webhookOrderPaidRequest = new WebhookOrderPaidRequest(); // WebhookOrderPaidRequest | 
    try {
      apiInstance.webhookOrderPaid(webhookOrderPaidRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling DefaultApi#webhookOrderPaid");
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
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **2XX** | Received. |  -  |

<a id="webhookOrderRefunded"></a>
# **webhookOrderRefunded**
> webhookOrderRefunded(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;order.refunded&#x60; to apps granted orders:read.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.models.*;
import net.linkyhub.api.DefaultApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://linkyhub.net/api/v3");

    DefaultApi apiInstance = new DefaultApi(defaultClient);
    WebhookOrderPaidRequest webhookOrderPaidRequest = new WebhookOrderPaidRequest(); // WebhookOrderPaidRequest | 
    try {
      apiInstance.webhookOrderRefunded(webhookOrderPaidRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling DefaultApi#webhookOrderRefunded");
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
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **2XX** | Received. |  -  |

<a id="webhookProductUpdated"></a>
# **webhookProductUpdated**
> webhookProductUpdated(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;product.updated&#x60; to apps granted products:read.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.models.*;
import net.linkyhub.api.DefaultApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://linkyhub.net/api/v3");

    DefaultApi apiInstance = new DefaultApi(defaultClient);
    WebhookOrderPaidRequest webhookOrderPaidRequest = new WebhookOrderPaidRequest(); // WebhookOrderPaidRequest | 
    try {
      apiInstance.webhookProductUpdated(webhookOrderPaidRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling DefaultApi#webhookProductUpdated");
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
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **2XX** | Received. |  -  |

<a id="webhookSubscriberCreated"></a>
# **webhookSubscriberCreated**
> webhookSubscriberCreated(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;subscriber.created&#x60; to apps granted audience:read.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.models.*;
import net.linkyhub.api.DefaultApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://linkyhub.net/api/v3");

    DefaultApi apiInstance = new DefaultApi(defaultClient);
    WebhookOrderPaidRequest webhookOrderPaidRequest = new WebhookOrderPaidRequest(); // WebhookOrderPaidRequest | 
    try {
      apiInstance.webhookSubscriberCreated(webhookOrderPaidRequest);
    } catch (ApiException e) {
      System.err.println("Exception when calling DefaultApi#webhookSubscriberCreated");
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
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **2XX** | Received. |  -  |

