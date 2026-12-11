

# PagesPlanRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**username** | **String** | A guard: apply refuses when it is not the page owner’s username. |  [optional] |
|**profile** | [**PagesPlanRequestProfile**](PagesPlanRequestProfile.md) |  |  [optional] |
|**theme** | [**PagesPlanRequestTheme**](PagesPlanRequestTheme.md) |  |  [optional] |
|**seo** | [**PagesPlanRequestSeo**](PagesPlanRequestSeo.md) |  |  [optional] |
|**hideBranding** | **Boolean** |  |  [optional] |
|**site** | **URI** | Where the page lives on your own site (Pro); null clears it. See /site. |  [optional] |
|**linkSettings** | [**PagesPlanRequestLinkSettings**](PagesPlanRequestLinkSettings.md) |  |  [optional] |
|**blocks** | [**List&lt;PagesPlanRequestBlocksInner&gt;**](PagesPlanRequestBlocksInner.md) |  |  |
|**prune** | **Boolean** | Remove blocks that have no key. Default false: they are left alone and listed as unmanaged. |  [optional] |
|**pruneFields** | **Boolean** | Clear block settings the live block has but the spec leaves out (default false: omitted settings are kept). null on a setting always clears it. |  [optional] |
|**allowEmpty** | **Boolean** | Allow new blocks whose required content is empty. |  [optional] |
|**draft** | **Boolean** | Compare with (plan) or write to (apply) the page’s draft instead of the live page. |  [optional] |



