# ThemesApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**themesExport**](ThemesApi.md#themesExport) | **GET** /pages/{pageId}/theme/export | The page’s theme as a versioned, portable JSON file (format linkyhub.theme), optionally with its blocks. |
| [**themesImport**](ThemesApi.md#themesImport) | **POST** /pages/{pageId}/theme/import | Apply a theme file from themes.export. Validated like any theme and block write (including Pro checks). Blocks replace the page’s only with includeBlocks. Live by default, with a revision to undo it; toDraft writes the draft instead. |
| [**themesSchema**](ThemesApi.md#themesSchema) | **GET** /theme-schema | Everything a theme can be: the theme fields as JSON Schema, layouts, button styles, fonts, background types with the backgroundConfig each takes, common layers/seasonal/dark-mode keys, the animated preset catalogue with params and defaults, ready-made theme presets, component look settings (inputs, controls, block buttons, surfaces, scrollbars, focus, spacing) with presets, and which values need Pro. Colour fields (format: color) take hex (#rgb, #rgba, #rrggbb, #rrggbbaa), rgb()/rgba(), hsl()/hsla(), hwb(), oklch(), oklab(), lab(), lch(), CSS colour names, transparent and currentColor. |


<a id="themesExport"></a>
# **themesExport**
> Object themesExport(pageId, includeBlocks, source)

The page’s theme as a versioned, portable JSON file (format linkyhub.theme), optionally with its blocks.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.ThemesApi;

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

    ThemesApi apiInstance = new ThemesApi(defaultClient);
    String pageId = "pageId_example"; // String | 
    Boolean includeBlocks = true; // Boolean | 
    String source = "live"; // String | 
    try {
      Object result = apiInstance.themesExport(pageId, includeBlocks, source);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ThemesApi#themesExport");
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
| **pageId** | **String**|  | |
| **includeBlocks** | **Boolean**|  | [optional] |
| **source** | **String**|  | [optional] [enum: live, draft] |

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

<a id="themesImport"></a>
# **themesImport**
> Object themesImport(pageId, themesImportRequest, idempotencyKey)

Apply a theme file from themes.export. Validated like any theme and block write (including Pro checks). Blocks replace the page’s only with includeBlocks. Live by default, with a revision to undo it; toDraft writes the draft instead.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.ThemesApi;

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

    ThemesApi apiInstance = new ThemesApi(defaultClient);
    String pageId = "pageId_example"; // String | 
    ThemesImportRequest themesImportRequest = new ThemesImportRequest(); // ThemesImportRequest | 
    String idempotencyKey = "idempotencyKey_example"; // String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
    try {
      Object result = apiInstance.themesImport(pageId, themesImportRequest, idempotencyKey);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ThemesApi#themesImport");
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
| **pageId** | **String**|  | |
| **themesImportRequest** | [**ThemesImportRequest**](ThemesImportRequest.md)|  | |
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

<a id="themesSchema"></a>
# **themesSchema**
> Object themesSchema()

Everything a theme can be: the theme fields as JSON Schema, layouts, button styles, fonts, background types with the backgroundConfig each takes, common layers/seasonal/dark-mode keys, the animated preset catalogue with params and defaults, ready-made theme presets, component look settings (inputs, controls, block buttons, surfaces, scrollbars, focus, spacing) with presets, and which values need Pro. Colour fields (format: color) take hex (#rgb, #rgba, #rrggbb, #rrggbbaa), rgb()/rgba(), hsl()/hsla(), hwb(), oklch(), oklab(), lab(), lch(), CSS colour names, transparent and currentColor.

### Example
```java
// Import classes:
import net.linkyhub.client.ApiClient;
import net.linkyhub.client.ApiException;
import net.linkyhub.client.Configuration;
import net.linkyhub.client.auth.*;
import net.linkyhub.client.models.*;
import net.linkyhub.api.ThemesApi;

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

    ThemesApi apiInstance = new ThemesApi(defaultClient);
    try {
      Object result = apiInstance.themesSchema();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ThemesApi#themesSchema");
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

