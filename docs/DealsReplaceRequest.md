

# DealsReplaceRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**brandName** | **String** |  |  |
|**contactName** | **String** |  |  [optional] |
|**contactEmail** | **String** |  |  [optional] |
|**brandUrl** | **String** |  |  [optional] |
|**valueCents** | **Integer** |  |  [optional] |
|**currency** | **String** |  |  [optional] |
|**deliverables** | **List&lt;String&gt;** | One entry per deliverable. |  [optional] |
|**dueAt** | **OffsetDateTime** |  |  [optional] |
|**stage** | [**StageEnum**](#StageEnum) |  |  [optional] |



## Enum: StageEnum

| Name | Value |
|---- | -----|
| LEAD | &quot;LEAD&quot; |
| PITCHED | &quot;PITCHED&quot; |
| NEGOTIATING | &quot;NEGOTIATING&quot; |
| AGREED | &quot;AGREED&quot; |
| DELIVERED | &quot;DELIVERED&quot; |
| PAID | &quot;PAID&quot; |
| LOST | &quot;LOST&quot; |



