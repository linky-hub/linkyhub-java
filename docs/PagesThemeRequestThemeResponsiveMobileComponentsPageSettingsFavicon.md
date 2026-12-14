

# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsFavicon


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**source** | [**SourceEnum**](#SourceEnum) | Tab and home-screen icon. Default avatar. |  [optional] |
|**url** | **String** | upload: the icon image. |  [optional] |
|**emoji** | **String** | emoji: the emoji. |  [optional] |
|**shape** | [**ShapeEnum**](#ShapeEnum) | emoji/initial: tile shape. Default square. |  [optional] |
|**background** | **String** | emoji/initial: tile colour. Default the page accent. |  [optional] |
|**appleBackground** | **String** | Home-screen / share-sheet PNG icon: colour behind transparent areas (iOS paints them black). Default the page background. |  [optional] |
|**applePadding** | **Integer** | Home-screen PNG icon: inset in percent. Default 0. |  [optional] |
|**fallback** | [**FallbackEnum**](#FallbackEnum) | No avatar: the Linky Hub icon (platform) or an initial tile in the accent colour. Default platform. |  [optional] |



## Enum: SourceEnum

| Name | Value |
|---- | -----|
| AVATAR | &quot;avatar&quot; |
| UPLOAD | &quot;upload&quot; |
| EMOJI | &quot;emoji&quot; |
| INITIAL | &quot;initial&quot; |
| NONE | &quot;none&quot; |



## Enum: ShapeEnum

| Name | Value |
|---- | -----|
| CIRCLE | &quot;circle&quot; |
| ROUNDED | &quot;rounded&quot; |
| SQUARE | &quot;square&quot; |



## Enum: FallbackEnum

| Name | Value |
|---- | -----|
| PLATFORM | &quot;platform&quot; |
| INITIAL | &quot;initial&quot; |



