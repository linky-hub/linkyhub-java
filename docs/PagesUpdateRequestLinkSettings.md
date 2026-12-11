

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



