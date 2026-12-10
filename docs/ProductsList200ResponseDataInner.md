

# ProductsList200ResponseDataInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  |
|**blockId** | **String** |  |  [optional] |
|**kind** | **String** |  |  |
|**name** | **String** |  |  |
|**description** | **String** |  |  [optional] |
|**images** | [**List&lt;ProductsList200ResponseDataInnerImagesInner&gt;**](ProductsList200ResponseDataInnerImagesInner.md) |  |  |
|**priceCents** | **Integer** |  |  |
|**compareAtCents** | **Integer** |  |  [optional] |
|**currency** | **String** |  |  |
|**isActive** | **Boolean** |  |  |
|**isPhysical** | **Boolean** |  |  |
|**soldOut** | **Boolean** |  |  |
|**inventory** | **Integer** |  |  [optional] |
|**variants** | [**List&lt;ProductsList200ResponseDataInnerVariantsInner&gt;**](ProductsList200ResponseDataInnerVariantsInner.md) |  |  |
|**salesCount** | **Integer** |  |  |
|**source** | [**SourceEnum**](#SourceEnum) |  |  |
|**editableInPlace** | **Boolean** |  |  |
|**externalId** | **String** | Your own id for the product, as you set it. Other apps never see it. |  [optional] |
|**url** | **String** | The product on the creator’s public page; null when no block sells it. |  [optional] |
|**updatedAt** | **OffsetDateTime** | The latest change to the product or any of its variants. |  |



## Enum: SourceEnum

| Name | Value |
|---- | -----|
| BLOCK | &quot;block&quot; |
| SHOPIFY | &quot;shopify&quot; |
| PRINT_ON_DEMAND | &quot;print-on-demand&quot; |
| EXTERNAL | &quot;external&quot; |



