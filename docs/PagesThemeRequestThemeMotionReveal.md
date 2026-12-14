

# PagesThemeRequestThemeMotionReveal

Blocks fade in as they scroll into view: true, or { style, distancePx, durationMs, easing, staggerMs, thresholdPct, once }.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**style** | [**StyleEnum**](#StyleEnum) | How blocks enter: fade, slide from a side (up &#x3D; rises into place), zoom or blur. |  [optional] |
|**distancePx** | **Integer** | Slide distance in px, 0 to 120. Default by level: 10 (subtle), 28 (full). |  [optional] |
|**durationMs** | **Integer** | In ms, 100 to 2000. Default by level: 380 (subtle), 650 (full). |  [optional] |
|**easing** | [**EasingEnum**](#EasingEnum) |  |  [optional] |
|**staggerMs** | **Integer** | Delay between blocks that enter together, ms. |  [optional] |
|**thresholdPct** | **Integer** | How far (% of the screen height) a block must be inside the view before it enters. |  [optional] |
|**once** | **Boolean** | false: blocks hide again when scrolled out and re-enter. |  [optional] |



## Enum: StyleEnum

| Name | Value |
|---- | -----|
| FADE | &quot;fade&quot; |
| UP | &quot;up&quot; |
| DOWN | &quot;down&quot; |
| LEFT | &quot;left&quot; |
| RIGHT | &quot;right&quot; |
| ZOOM | &quot;zoom&quot; |
| BLUR | &quot;blur&quot; |



## Enum: EasingEnum

| Name | Value |
|---- | -----|
| EASE | &quot;ease&quot; |
| EASE_IN | &quot;ease-in&quot; |
| EASE_OUT | &quot;ease-out&quot; |
| EASE_IN_OUT | &quot;ease-in-out&quot; |
| LINEAR | &quot;linear&quot; |



