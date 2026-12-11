

# PagesPlanRequestBlocksInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**key** | **String** | Stable name, unique on the page; how apply matches blocks. |  |
|**type** | **String** | A block type, e.g. LINK; GET /block-types lists them. |  |
|**settings** | **Object** | The type’s settings. Omitted keeps an existing block’s settings (defaults for a new one); a setting set to null is cleared (back to its default). |  [optional] |
|**style** | [**PagesPlanRequestBlocksInnerStyle**](PagesPlanRequestBlocksInnerStyle.md) |  |  [optional] |
|**visible** | **Boolean** | Default true for a new block; omitted keeps an existing block’s visibility. |  [optional] |
|**responsive** | [**PagesPlanRequestBlocksInnerResponsive**](PagesPlanRequestBlocksInnerResponsive.md) |  |  [optional] |
|**translations** | **Map&lt;String, Object&gt;** | By language: this block’s translation override. Omitted keeps the stored translations. |  [optional] |



