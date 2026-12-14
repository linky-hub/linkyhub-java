

# PagesPlanRequestTheme

The whole theme, as GET /theme-schema describes it. Omitted leaves the theme alone; null on a field resets it to the default.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**backgroundColor** | **String** | Use a colour like #4f46e5, #4f46e580 (with transparency), rgb(79 70 229 / 50%), hsl(243 75% 59%), oklch(0.51 0.23 277) or a name like white. |  |
|**textColor** | **String** | Use a colour like #4f46e5, #4f46e580 (with transparency), rgb(79 70 229 / 50%), hsl(243 75% 59%), oklch(0.51 0.23 277) or a name like white. |  |
|**buttonColor** | **String** | Use a colour like #4f46e5, #4f46e580 (with transparency), rgb(79 70 229 / 50%), hsl(243 75% 59%), oklch(0.51 0.23 277) or a name like white. |  |
|**accentColor** | **String** | Use a colour like #4f46e5, #4f46e580 (with transparency), rgb(79 70 229 / 50%), hsl(243 75% 59%), oklch(0.51 0.23 277) or a name like white. |  |
|**secondaryColor** | **String** | Use a colour like #4f46e5, #4f46e580 (with transparency), rgb(79 70 229 / 50%), hsl(243 75% 59%), oklch(0.51 0.23 277) or a name like white. |  |
|**fontFamily** | **String** |  |  |
|**fontSource** | [**FontSourceEnum**](#FontSourceEnum) |  |  |
|**typography** | [**PagesThemeRequestThemeTypography**](PagesThemeRequestThemeTypography.md) |  |  [optional] |
|**layout** | [**LayoutEnum**](#LayoutEnum) |  |  |
|**buttonStyle** | [**ButtonStyleEnum**](#ButtonStyleEnum) |  |  |
|**buttonRadius** | **Integer** |  |  |
|**backgroundType** | [**BackgroundTypeEnum**](#BackgroundTypeEnum) |  |  |
|**backgroundImageUrl** | **URI** |  |  [optional] |
|**backgroundVideoUrl** | **URI** |  |  [optional] |
|**backgroundConfig** | **Object** |  |  [optional] |
|**motion** | [**PagesThemeRequestThemeMotion**](PagesThemeRequestThemeMotion.md) |  |  [optional] |
|**responsive** | [**PagesThemeRequestThemeResponsive**](PagesThemeRequestThemeResponsive.md) |  |  [optional] |
|**components** | [**PagesThemeRequestThemeComponents**](PagesThemeRequestThemeComponents.md) |  |  [optional] |



## Enum: FontSourceEnum

| Name | Value |
|---- | -----|
| SYSTEM | &quot;system&quot; |
| GOOGLE | &quot;google&quot; |
| CUSTOM | &quot;custom&quot; |



## Enum: LayoutEnum

| Name | Value |
|---- | -----|
| CENTERED | &quot;CENTERED&quot; |
| LEFT_ALIGNED | &quot;LEFT_ALIGNED&quot; |
| CARD | &quot;CARD&quot; |
| MINIMAL | &quot;MINIMAL&quot; |
| FULL_WIDTH | &quot;FULL_WIDTH&quot; |



## Enum: ButtonStyleEnum

| Name | Value |
|---- | -----|
| ROUNDED | &quot;rounded&quot; |
| PILL | &quot;pill&quot; |
| SQUARE | &quot;square&quot; |
| OUTLINE | &quot;outline&quot; |
| SHADOW | &quot;shadow&quot; |



## Enum: BackgroundTypeEnum

| Name | Value |
|---- | -----|
| SOLID | &quot;SOLID&quot; |
| GRADIENT | &quot;GRADIENT&quot; |
| IMAGE | &quot;IMAGE&quot; |
| VIDEO | &quot;VIDEO&quot; |
| ANIMATED | &quot;ANIMATED&quot; |



