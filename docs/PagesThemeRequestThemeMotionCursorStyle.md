

# PagesThemeRequestThemeMotionCursorStyle

Custom cursor look: size, colour, ring border, smoothing, blend, hover growth.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**size** | **Integer** | In px. Default per cursor: dot 10, ring 32, glow 160, emoji 24. |  [optional] |
|**color** | **String** | Default: the theme accent. |  [optional] |
|**borderWidth** | **Integer** | Ring border, px. |  [optional] |
|**smoothing** | **BigDecimal** | How far the ring/glow lags behind the pointer, 0 (none) to 0.9. Dot never lags. |  [optional] |
|**blendMode** | [**BlendModeEnum**](#BlendModeEnum) | difference inverts what is underneath. |  [optional] |
|**hoverScale** | **BigDecimal** | Grows by this much over links and buttons, 1 to 3. |  [optional] |



## Enum: BlendModeEnum

| Name | Value |
|---- | -----|
| NORMAL | &quot;normal&quot; |
| DIFFERENCE | &quot;difference&quot; |



