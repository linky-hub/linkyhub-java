

# EventsCreateRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**title** | **String** |  |  |
|**description** | **String** |  |  [optional] |
|**slug** | **String** |  |  |
|**startsAt** | **OffsetDateTime** |  |  |
|**endsAt** | **OffsetDateTime** |  |  |
|**timezone** | **String** |  |  |
|**joinUrl** | **String** |  |  [optional] |
|**replayUrl** | **String** |  |  [optional] |
|**capacity** | **Integer** |  |  [optional] |
|**priceCents** | **Integer** |  |  [optional] |
|**currency** | **String** |  |  [optional] |
|**status** | [**StatusEnum**](#StatusEnum) |  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| DRAFT | &quot;DRAFT&quot; |
| PUBLISHED | &quot;PUBLISHED&quot; |
| LIVE | &quot;LIVE&quot; |
| ENDED | &quot;ENDED&quot; |
| CANCELLED | &quot;CANCELLED&quot; |



