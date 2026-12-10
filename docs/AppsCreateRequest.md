

# AppsCreateRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**slug** | **String** | Lowercase letters, numbers and single hyphens. Fixed once registered. |  |
|**name** | **String** |  |  |
|**tagline** | **String** |  |  [optional] |
|**description** | **String** |  |  [optional] |
|**homepageUrl** | **String** | https, on a public host. |  |
|**widgetUrl** | **String** | Framed on pages that connect the app. Omit for an API-only app. |  [optional] |
|**redirectUris** | **List&lt;String&gt;** | Matched exactly. Public clients may also use http://127.0.0.1:&lt;port&gt; or com.example.app:/callback. |  |
|**category** | [**CategoryEnum**](#CategoryEnum) |  |  [optional] |
|**scopes** | [**List&lt;ScopesEnum&gt;**](#List&lt;ScopesEnum&gt;) | Catalogue scopes the app will ask creators for. |  |
|**isPublic** | **Boolean** | No secret: mobile, desktop and CLI apps (PKCE and the device flow). Fixed once registered. |  [optional] |
|**acceptTerms** | **Object** |  |  |



## Enum: CategoryEnum

| Name | Value |
|---- | -----|
| MUSIC | &quot;music&quot; |
| VIDEO | &quot;video&quot; |
| COMMERCE | &quot;commerce&quot; |
| COMMUNITY | &quot;community&quot; |
| PRODUCTIVITY | &quot;productivity&quot; |
| ANALYTICS | &quot;analytics&quot; |
| OTHER | &quot;other&quot; |



## Enum: List&lt;ScopesEnum&gt;

| Name | Value |
|---- | -----|
| PROFILE_READ | &quot;profile:read&quot; |
| ANALYTICS_READ | &quot;analytics:read&quot; |
| PAGES_READ | &quot;pages:read&quot; |
| PAGES_WRITE | &quot;pages:write&quot; |
| PRODUCTS_READ | &quot;products:read&quot; |
| PRODUCTS_WRITE | &quot;products:write&quot; |
| INVENTORY_WRITE | &quot;inventory:write&quot; |
| ORDERS_READ | &quot;orders:read&quot; |
| ORDERS_READ_CUSTOMER | &quot;orders:read_customer&quot; |
| ORDERS_WRITE | &quot;orders:write&quot; |
| DISCOUNTS_READ | &quot;discounts:read&quot; |
| DISCOUNTS_WRITE | &quot;discounts:write&quot; |
| AFFILIATES_READ | &quot;affiliates:read&quot; |
| AFFILIATES_WRITE | &quot;affiliates:write&quot; |
| AUDIENCE_READ | &quot;audience:read&quot; |
| AUDIENCE_WRITE | &quot;audience:write&quot; |
| BROADCASTS_WRITE | &quot;broadcasts:write&quot; |
| PAYOUTS_READ | &quot;payouts:read&quot; |
| LINKS_READ | &quot;links:read&quot; |
| LINKS_WRITE | &quot;links:write&quot; |
| MEDIA_WRITE | &quot;media:write&quot; |
| ORDERS_REFUND | &quot;orders:refund&quot; |
| EVENTS_READ | &quot;events:read&quot; |
| EVENTS_WRITE | &quot;events:write&quot; |
| EVENTS_READ_ATTENDEES | &quot;events:read_attendees&quot; |
| BOOKINGS_READ | &quot;bookings:read&quot; |
| BOOKINGS_WRITE | &quot;bookings:write&quot; |
| INVOICES_READ | &quot;invoices:read&quot; |
| INVOICES_WRITE | &quot;invoices:write&quot; |
| DEALS_READ | &quot;deals:read&quot; |
| DEALS_WRITE | &quot;deals:write&quot; |
| TEAMS_READ | &quot;teams:read&quot; |
| TEAMS_WRITE | &quot;teams:write&quot; |
| PROFILE_WRITE | &quot;profile:write&quot; |
| ACCOUNT_EXPORT | &quot;account:export&quot; |
| SOCIAL_READ | &quot;social:read&quot; |
| SOCIAL_WRITE | &quot;social:write&quot; |
| AI_GENERATE | &quot;ai:generate&quot; |
| DOMAINS_WRITE | &quot;domains:write&quot; |
| PIXELS_WRITE | &quot;pixels:write&quot; |



