

# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsPixelEvents

Which events the tracking pixels send.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**pageView** | **Boolean** | Send the page-view event. Default true. |  [optional] |
|**linkClick** | **Boolean** | Send a conversion event when a visitor opens a link. Default false. |  [optional] |
|**linkClickEvent** | [**LinkClickEventEnum**](#LinkClickEventEnum) | Which standard event a link click sends (mapped to each provider’s name). Default ViewContent. |  [optional] |
|**emailSignup** | **Boolean** | Send a Lead event when a visitor signs up to the newsletter. Default false. |  [optional] |
|**checkout** | **Boolean** | Send an InitiateCheckout event when a visitor starts a checkout. Default false. |  [optional] |
|**purchase** | **Boolean** | Send a Purchase event (value and currency) from the order page once a payment completes. Default false. |  [optional] |
|**serverSide** | **Boolean** | Also send Lead and Purchase from the server (Meta CAPI, TikTok Events API, GA4 Measurement Protocol, Pinterest, Snap, Reddit) for pixels with a server token, only with marketing consent; deduplicated by event id. Default false. |  [optional] |



## Enum: LinkClickEventEnum

| Name | Value |
|---- | -----|
| VIEW_CONTENT | &quot;ViewContent&quot; |
| LEAD | &quot;Lead&quot; |
| CONTACT | &quot;Contact&quot; |



