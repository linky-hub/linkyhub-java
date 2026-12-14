

# PagesThemeRequestThemeResponsiveMobileComponentsSurfaces


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**corners** | [**CornersEnum**](#CornersEnum) | Corners |  [optional] |
|**roundness** | **Integer** | Corner roundness (px, 0 to 48) |  [optional] |
|**cardBg** | **String** | Card background |  [optional] |
|**cardBorder** | **String** | Card border |  [optional] |
|**cardBorderWidth** | **Integer** | Card border width (px, 0 to 8) |  [optional] |
|**cardRadius** | **Integer** | Card radius (px, 0 to 48) |  [optional] |
|**cardShadow** | [**CardShadowEnum**](#CardShadowEnum) | Card shadow |  [optional] |
|**cardBlur** | **Integer** | Card glass blur (px, 0 to 40) |  [optional] |
|**outlineColor** | **String** | Outline base colour (cards, tiles, chips; default the text colour) |  [optional] |
|**outlineStrength** | [**OutlineStrengthEnum**](#OutlineStrengthEnum) | Outline strength (% of built-in; keeps weak/normal/hover steps) |  [optional] |
|**tintBg** | **String** | Tint base colour (tiles, rows, placeholders; default the text colour) |  [optional] |
|**tintStrength** | [**TintStrengthEnum**](#TintStrengthEnum) | Tint strength (% of built-in; keeps the steps) |  [optional] |
|**floatShadow** | [**FloatShadowEnum**](#FloatShadowEnum) | Floating element shadow (buttons, popovers) |  [optional] |
|**shadowColor** | **String** | Shadow colour (every shadow preset) |  [optional] |
|**shadowStrength** | **Integer** | Shadow strength (%, 0 to 200) |  [optional] |
|**scrimBg** | **String** | Scrim on media (labels, overlays) |  [optional] |
|**scrimText** | **String** | Text on scrim |  [optional] |
|**mediaBg** | **String** | Media letterbox background |  [optional] |
|**dividerColor** | **String** | Divider colour |  [optional] |
|**dividerWidth** | **Integer** | Divider width (px, 0 to 8) |  [optional] |
|**dividerStyle** | [**DividerStyleEnum**](#DividerStyleEnum) | Divider style |  [optional] |
|**chipBg** | **String** | Badge/chip background |  [optional] |
|**chipText** | **String** | Badge/chip text |  [optional] |
|**chipActiveBg** | **String** | Selected chip background |  [optional] |
|**chipActiveText** | **String** | Selected chip text |  [optional] |
|**chipRadius** | **Integer** | Chip radius (px, 0 to 40) |  [optional] |
|**tooltipBg** | **String** | Tooltip background |  [optional] |
|**tooltipText** | **String** | Tooltip text |  [optional] |
|**tooltipRadius** | **Integer** | Tooltip radius (px, 0 to 24) |  [optional] |
|**overlay** | **String** | Modal overlay |  [optional] |
|**overlayBlur** | **Integer** | Modal overlay blur (px, 0 to 40) |  [optional] |
|**lightboxBg** | **String** | Full-screen image backdrop (unset &#x3D; modal overlay) |  [optional] |
|**lightboxBlur** | **Integer** | Full-screen image backdrop blur (px, 0 to 24) |  [optional] |
|**modalBg** | **String** | Modal background |  [optional] |
|**modalText** | **String** | Modal text |  [optional] |
|**modalRadius** | **Integer** | Modal radius (px, 0 to 48) |  [optional] |
|**modalAnimation** | [**ModalAnimationEnum**](#ModalAnimationEnum) | Modal entrance |  [optional] |
|**modalMs** | **Integer** | Modal entrance duration (ms, 0 to 800) |  [optional] |
|**toastBg** | **String** | Toast background |  [optional] |
|**toastText** | **String** | Toast text |  [optional] |
|**toastRadius** | **Integer** | Toast radius (px, 0 to 32) |  [optional] |
|**toastPosition** | [**ToastPositionEnum**](#ToastPositionEnum) | Toast position |  [optional] |
|**toastOffset** | **Integer** | Toast distance from the screen edge (px, 0 to 96) |  [optional] |
|**toastDurationMs** | **Integer** | Toast shows for (ms, 1000 to 15000) |  [optional] |
|**toastErrorBg** | **String** | Error toast background (unset &#x3D; the error colour) |  [optional] |
|**toastErrorText** | **String** | Error toast text |  [optional] |
|**skeletonBase** | **String** | Loading shimmer base |  [optional] |
|**skeletonShine** | **String** | Loading shimmer shine |  [optional] |
|**skeletonRadius** | **Integer** | Loading shimmer radius (px, 0 to 32) |  [optional] |
|**skeletonStyle** | [**SkeletonStyleEnum**](#SkeletonStyleEnum) | Loading placeholder animation |  [optional] |
|**skeletonMs** | **Integer** | Loading placeholder cycle (ms, 600 to 4000) |  [optional] |
|**cardHover** | [**CardHoverEnum**](#CardHoverEnum) | Card hover |  [optional] |



## Enum: CornersEnum

| Name | Value |
|---- | -----|
| MATCH_BUTTONS | &quot;match-buttons&quot; |
| CUSTOM | &quot;custom&quot; |



## Enum: CardShadowEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| SM | &quot;sm&quot; |
| MD | &quot;md&quot; |
| LG | &quot;lg&quot; |
| HARD | &quot;hard&quot; |
| GLOW | &quot;glow&quot; |



## Enum: OutlineStrengthEnum

| Name | Value |
|---- | -----|
| _0 | &quot;0&quot; |
| _25 | &quot;25&quot; |
| _50 | &quot;50&quot; |
| _75 | &quot;75&quot; |
| _100 | &quot;100&quot; |
| _125 | &quot;125&quot; |
| _150 | &quot;150&quot; |
| _200 | &quot;200&quot; |
| _300 | &quot;300&quot; |



## Enum: TintStrengthEnum

| Name | Value |
|---- | -----|
| _0 | &quot;0&quot; |
| _25 | &quot;25&quot; |
| _50 | &quot;50&quot; |
| _75 | &quot;75&quot; |
| _100 | &quot;100&quot; |
| _125 | &quot;125&quot; |
| _150 | &quot;150&quot; |
| _200 | &quot;200&quot; |
| _300 | &quot;300&quot; |



## Enum: FloatShadowEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| SM | &quot;sm&quot; |
| MD | &quot;md&quot; |
| LG | &quot;lg&quot; |
| HARD | &quot;hard&quot; |
| GLOW | &quot;glow&quot; |



## Enum: DividerStyleEnum

| Name | Value |
|---- | -----|
| SOLID | &quot;solid&quot; |
| DASHED | &quot;dashed&quot; |
| DOTTED | &quot;dotted&quot; |



## Enum: ModalAnimationEnum

| Name | Value |
|---- | -----|
| UP | &quot;up&quot; |
| FADE | &quot;fade&quot; |
| ZOOM | &quot;zoom&quot; |
| NONE | &quot;none&quot; |



## Enum: ToastPositionEnum

| Name | Value |
|---- | -----|
| BOTTOM | &quot;bottom&quot; |
| TOP | &quot;top&quot; |
| BOTTOM_LEFT | &quot;bottom-left&quot; |
| BOTTOM_RIGHT | &quot;bottom-right&quot; |
| TOP_RIGHT | &quot;top-right&quot; |



## Enum: SkeletonStyleEnum

| Name | Value |
|---- | -----|
| SHIMMER | &quot;shimmer&quot; |
| PULSE | &quot;pulse&quot; |
| STATIC | &quot;static&quot; |



## Enum: CardHoverEnum

| Name | Value |
|---- | -----|
| RING | &quot;ring&quot; |
| LIFT | &quot;lift&quot; |
| SHADOW | &quot;shadow&quot; |
| NONE | &quot;none&quot; |



