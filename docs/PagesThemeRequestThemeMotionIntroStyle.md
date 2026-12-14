

# PagesThemeRequestThemeMotionIntroStyle

Intro look: background, logo size/shape, name size, entrance, exit, tagline.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**background** | **String** | Default: the page background. |  [optional] |
|**logoSize** | **Integer** | px, 48 to 240 |  [optional] |
|**logoShape** | [**LogoShapeEnum**](#LogoShapeEnum) |  |  [optional] |
|**nameSize** | **Integer** | px, 18 to 96 |  [optional] |
|**entrance** | [**EntranceEnum**](#EntranceEnum) |  |  [optional] |
|**exit** | [**ExitEnum**](#ExitEnum) |  |  [optional] |
|**exitMs** | **Integer** | ms, 150 to 1500 |  [optional] |
|**tagline** | **String** | A line under the logo or name. |  [optional] |



## Enum: LogoShapeEnum

| Name | Value |
|---- | -----|
| CIRCLE | &quot;circle&quot; |
| ROUNDED | &quot;rounded&quot; |
| SQUARE | &quot;square&quot; |



## Enum: EntranceEnum

| Name | Value |
|---- | -----|
| ZOOM | &quot;zoom&quot; |
| FADE | &quot;fade&quot; |
| UP | &quot;up&quot; |
| BLUR | &quot;blur&quot; |



## Enum: ExitEnum

| Name | Value |
|---- | -----|
| FADE | &quot;fade&quot; |
| SLIDE_UP | &quot;slide-up&quot; |
| ZOOM_OUT | &quot;zoom-out&quot; |



