

# BlocksUpdateRequestStyleSurface

Card surface for every card-like part of this block (cards, tiles, plans, options, rows): fill, border, shadow, padding, radius, text, hover. { preset: \"glass\" } expands; explicit keys override.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**preset** | [**PresetEnum**](#PresetEnum) | Named starting point; the other keys override it. |  [optional] |
|**fill** | [**FillEnum**](#FillEnum) | none | solid (color) | gradient | image | glass | tint (accent/secondary wash). |  [optional] |
|**color** | **String** | Solid fill colour. |  [optional] |
|**gradient** | [**BlocksCreateRequestStyleSurfaceGradient**](BlocksCreateRequestStyleSurfaceGradient.md) |  |  [optional] |
|**image** | [**BlocksCreateRequestStyleSurfaceImage**](BlocksCreateRequestStyleSurfaceImage.md) |  |  [optional] |
|**glass** | [**BlocksCreateRequestStyleSurfaceGlass**](BlocksCreateRequestStyleSurfaceGlass.md) |  |  [optional] |
|**tint** | [**BlocksCreateRequestStyleSurfaceTint**](BlocksCreateRequestStyleSurfaceTint.md) |  |  [optional] |
|**border** | [**BlocksUpdateRequestStyleSurfaceBorder**](BlocksUpdateRequestStyleSurfaceBorder.md) |  |  [optional] |
|**shadow** | [**BlocksCreateRequestStyleSurfaceShadow**](BlocksCreateRequestStyleSurfaceShadow.md) |  |  [optional] |
|**padding** | [**PaddingEnum**](#PaddingEnum) | Density. |  [optional] |
|**radius** | **Integer** | Corner radius in px (sets the card shape token). |  [optional] |
|**text** | **String** | Use a colour like #4f46e5, #4f46e580 (with transparency), rgb(79 70 229 / 50%), hsl(243 75% 59%), oklch(0.51 0.23 277) or a name like white. |  [optional] |
|**hover** | [**HoverEnum**](#HoverEnum) |  |  [optional] |
|**hoverMs** | **Integer** | Hover transition in ms (off under reduced motion). |  [optional] |
|**accent** | **String** | Accent for this surface: icon tile, accent borders, glow. |  [optional] |



## Enum: PresetEnum

| Name | Value |
|---- | -----|
| GLASS | &quot;glass&quot; |
| SOFT_TINT | &quot;soft-tint&quot; |
| OUTLINE | &quot;outline&quot; |
| ELEVATED | &quot;elevated&quot; |
| GRADIENT_POP | &quot;gradient-pop&quot; |
| NEON_EDGE | &quot;neon-edge&quot; |
| PAPER | &quot;paper&quot; |



## Enum: FillEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| SOLID | &quot;solid&quot; |
| GRADIENT | &quot;gradient&quot; |
| IMAGE | &quot;image&quot; |
| GLASS | &quot;glass&quot; |
| TINT | &quot;tint&quot; |



## Enum: PaddingEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| COMPACT | &quot;compact&quot; |
| NORMAL | &quot;normal&quot; |
| ROOMY | &quot;roomy&quot; |
| SPACIOUS | &quot;spacious&quot; |



## Enum: HoverEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| LIFT | &quot;lift&quot; |
| GLOW | &quot;glow&quot; |
| TILT | &quot;tilt&quot; |
| BORDER_ACCENT | &quot;border-accent&quot; |
| FILL_SHIFT | &quot;fill-shift&quot; |
| SCALE | &quot;scale&quot; |



