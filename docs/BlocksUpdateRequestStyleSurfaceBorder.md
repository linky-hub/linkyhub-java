

# BlocksUpdateRequestStyleSurfaceBorder


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**width** | **Integer** | Default 1. |  [optional] |
|**style** | [**StyleEnum**](#StyleEnum) | Default \&quot;solid\&quot;. |  [optional] |
|**color** | **String** | Use a colour like #4f46e5, #4f46e580 (with transparency), rgb(79 70 229 / 50%), hsl(243 75% 59%), oklch(0.51 0.23 277) or a name like white. |  [optional] |
|**gradient** | **List&lt;String&gt;** | Gradient border colours (replaces color). |  [optional] |
|**gradientMask** | **Boolean** | Draw the gradient border as a masked ring, so a translucent fill shows what is behind the card, not the gradient. Default false. |  [optional] |



## Enum: StyleEnum

| Name | Value |
|---- | -----|
| SOLID | &quot;solid&quot; |
| DASHED | &quot;dashed&quot; |
| DOTTED | &quot;dotted&quot; |
| NONE | &quot;none&quot; |



