

# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsAnalytics

The analytics dashboard and summary email.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**linkDetailRange** | [**LinkDetailRangeEnum**](#LinkDetailRangeEnum) | Range a link’s detail opens on. Default 30d. |  [optional] |
|**campaigns** | **Boolean** | Show a Campaigns table (utm_source / medium / campaign on visits). Default false. |  [optional] |
|**geo** | [**GeoEnum**](#GeoEnum) | Places below country level. Default country (no extra table). |  [optional] |
|**funnel** | **Boolean** | Show the view → product click → checkout → paid funnel and revenue by source. Default false. |  [optional] |
|**digest** | [**DigestEnum**](#DigestEnum) | The email summary: weekly (Mondays, last 7 days) or monthly (first Monday, last 28 days). Default weekly. |  [optional] |
|**digestRecipients** | **String** | Extra addresses for the summary, comma-separated. The account email always gets it. |  [optional] |
|**digestTopLinks** | **Boolean** | Summary: list the top links. Default false. |  [optional] |
|**digestCountries** | **Boolean** | Summary: list the top countries. Default false. |  [optional] |



## Enum: LinkDetailRangeEnum

| Name | Value |
|---- | -----|
| _7D | &quot;7d&quot; |
| _30D | &quot;30d&quot; |
| _90D | &quot;90d&quot; |
| _365D | &quot;365d&quot; |



## Enum: GeoEnum

| Name | Value |
|---- | -----|
| COUNTRY | &quot;country&quot; |
| REGION | &quot;region&quot; |
| CITY | &quot;city&quot; |



## Enum: DigestEnum

| Name | Value |
|---- | -----|
| WEEKLY | &quot;weekly&quot; |
| MONTHLY | &quot;monthly&quot; |
| OFF | &quot;off&quot; |



