

# PagesUpdateRequestLinkSettings

Page link defaults. Per-link settings win. null resets to defaults (direct routing, nofollow).

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**linkRouting** | [**LinkRoutingEnum**](#LinkRoutingEnum) |  |  [optional] |
|**utmSource** | **String** |  |  [optional] |
|**utmMedium** | **String** |  |  [optional] |
|**utmCampaign** | **String** |  |  [optional] |
|**utmContent** | **String** |  |  [optional] |
|**defaultFollow** | [**DefaultFollowEnum**](#DefaultFollowEnum) |  |  [optional] |
|**autoSponsored** | **Boolean** |  |  [optional] |
|**sponsoredDomains** | **List&lt;String&gt;** |  |  [optional] |
|**followDomains** | **List&lt;String&gt;** |  |  [optional] |
|**nofollowDomains** | **List&lt;String&gt;** |  |  [optional] |
|**defaultGate** | [**DefaultGateEnum**](#DefaultGateEnum) | Mark every link on the page as sensitive or age-restricted (links can override). |  [optional] |
|**attributionDays** | **Integer** | Credit a sale to the last link clicked within this many days (0 &#x3D; off). |  [optional] |



## Enum: LinkRoutingEnum

| Name | Value |
|---- | -----|
| DIRECT | &quot;direct&quot; |
| TRACKED | &quot;tracked&quot; |



## Enum: DefaultFollowEnum

| Name | Value |
|---- | -----|
| NOFOLLOW | &quot;nofollow&quot; |
| FOLLOW | &quot;follow&quot; |



## Enum: DefaultGateEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| SENSITIVE | &quot;sensitive&quot; |
| AGE | &quot;age&quot; |



