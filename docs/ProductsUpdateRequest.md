

# ProductsUpdateRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** |  |  [optional] |
|**description** | **String** | Plain text; line breaks are kept. |  [optional] |
|**images** | [**List&lt;ProductsCreateRequestImagesInner&gt;**](ProductsCreateRequestImagesInner.md) | The whole gallery, cover first. |  [optional] |
|**priceCents** | **Integer** | In the smallest currency unit: 12.50 is 1250. |  [optional] |
|**compareAtCents** | **Integer** | Shown struck through. Null clears it. |  [optional] |
|**currency** | **String** | ISO 4217. Defaults to USD. |  [optional] |
|**soldOut** | **Boolean** |  |  [optional] |
|**allowCustomAmount** | **Boolean** | Pay what you want: the buyer picks the amount. |  [optional] |
|**minimumCents** | **Integer** | With allowCustomAmount: the lowest amount accepted. |  [optional] |
|**isPhysical** | **Boolean** | Shipped goods: checkout collects a shipping address and the order waits for fulfilment. |  [optional] |
|**isActive** | **Boolean** | False hides it without deleting it. |  [optional] |
|**externalId** | **String** | Your own id for it; null clears it. |  [optional] |



