

# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsPwa

Home-screen app (web app manifest).

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**enabled** | **Boolean** | Serve a web app manifest so the page can be added to a home screen with its own name and icon. Default true. |  [optional] |
|**display** | [**DisplayEnum**](#DisplayEnum) | How it opens from the home screen. Default browser. |  [optional] |
|**shortName** | **String** | Name under the home-screen icon. Default the display name, clipped to 12. |  [optional] |
|**maskablePadding** | **Integer** | Android adaptive icon: safe-zone inset in percent. Default 10. |  [optional] |



## Enum: DisplayEnum

| Name | Value |
|---- | -----|
| BROWSER | &quot;browser&quot; |
| STANDALONE | &quot;standalone&quot; |
| MINIMAL_UI | &quot;minimal-ui&quot; |



