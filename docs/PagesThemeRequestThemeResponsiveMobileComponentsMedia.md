

# PagesThemeRequestThemeResponsiveMobileComponentsMedia

Theme-wide media loading for every video and image: placeholder, reveal, preload. Blocks (style.mediaLoad) and items (mediaLoad) override.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**placeholder** | [**PlaceholderEnum**](#PlaceholderEnum) | Placeholder while loading: poster | blur | dominant | surface | skeleton | none |  [optional] |
|**reveal** | [**RevealEnum**](#RevealEnum) | Reveal: fade | blur-to-sharp | scale-in | slide-up | wipe | dissolve | none |  [optional] |
|**duration** | **Integer** | Reveal duration (ms, 0 to 3000) |  [optional] |
|**easing** | [**EasingEnum**](#EasingEnum) | Reveal easing: ease | ease-in | ease-out | ease-in-out | linear | spring |  [optional] |
|**delay** | **Integer** | Reveal delay (ms, 0 to 2000) |  [optional] |
|**background** | **String** | Background behind media |  [optional] |
|**preload** | [**PreloadEnum**](#PreloadEnum) | Loading: eager | near | lazy |  [optional] |
|**nearMargin** | **Integer** | Start loading this far before view (px, 0 to 2000) |  [optional] |
|**keepLastFrame** | **Boolean** | Paused video keeps its last frame (default true) |  [optional] |
|**posterFit** | [**PosterFitEnum**](#PosterFitEnum) | Poster fit: cover | contain |  [optional] |
|**srcset** | [**SrcsetEnum**](#SrcsetEnum) | Responsive image sizes (srcset): off | on |  [optional] |
|**quality** | **Integer** | Image quality with responsive sizes (%, 30 to 100) |  [optional] |
|**priority** | [**PriorityEnum**](#PriorityEnum) | Fetch priority: auto | high | low |  [optional] |



## Enum: PlaceholderEnum

| Name | Value |
|---- | -----|
| POSTER | &quot;poster&quot; |
| BLUR | &quot;blur&quot; |
| DOMINANT | &quot;dominant&quot; |
| SURFACE | &quot;surface&quot; |
| SKELETON | &quot;skeleton&quot; |
| NONE | &quot;none&quot; |



## Enum: RevealEnum

| Name | Value |
|---- | -----|
| FADE | &quot;fade&quot; |
| BLUR_TO_SHARP | &quot;blur-to-sharp&quot; |
| SCALE_IN | &quot;scale-in&quot; |
| SLIDE_UP | &quot;slide-up&quot; |
| WIPE | &quot;wipe&quot; |
| DISSOLVE | &quot;dissolve&quot; |
| NONE | &quot;none&quot; |



## Enum: EasingEnum

| Name | Value |
|---- | -----|
| EASE | &quot;ease&quot; |
| EASE_IN | &quot;ease-in&quot; |
| EASE_OUT | &quot;ease-out&quot; |
| EASE_IN_OUT | &quot;ease-in-out&quot; |
| LINEAR | &quot;linear&quot; |
| SPRING | &quot;spring&quot; |



## Enum: PreloadEnum

| Name | Value |
|---- | -----|
| EAGER | &quot;eager&quot; |
| NEAR | &quot;near&quot; |
| LAZY | &quot;lazy&quot; |



## Enum: PosterFitEnum

| Name | Value |
|---- | -----|
| COVER | &quot;cover&quot; |
| CONTAIN | &quot;contain&quot; |



## Enum: SrcsetEnum

| Name | Value |
|---- | -----|
| OFF | &quot;off&quot; |
| ON | &quot;on&quot; |



## Enum: PriorityEnum

| Name | Value |
|---- | -----|
| AUTO | &quot;auto&quot; |
| HIGH | &quot;high&quot; |
| LOW | &quot;low&quot; |



