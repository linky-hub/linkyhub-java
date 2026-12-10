

# DiscountsCreateRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**code** | **String** |  |  |
|**kind** | [**KindEnum**](#KindEnum) |  |  |
|**value** | **Integer** | 1–100 for PERCENT; minor units for FIXED. |  |
|**currency** | **String** |  |  [optional] |
|**maxRedemptions** | **Integer** |  |  [optional] |
|**maxPerBuyer** | **Integer** |  |  [optional] |
|**minSubtotalCents** | **Integer** |  |  [optional] |
|**startsAt** | **OffsetDateTime** |  |  [optional] |
|**endsAt** | **OffsetDateTime** |  |  [optional] |
|**productIds** | **List&lt;String&gt;** | Omitted: every product. |  [optional] |



## Enum: KindEnum

| Name | Value |
|---- | -----|
| PERCENT | &quot;PERCENT&quot; |
| FIXED | &quot;FIXED&quot; |



