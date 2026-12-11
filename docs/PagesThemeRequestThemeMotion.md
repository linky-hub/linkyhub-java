

# PagesThemeRequestThemeMotion


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**level** | [**LevelEnum**](#LevelEnum) | none turns every effect off; visitors who prefer reduced motion always get none. |  [optional] |
|**reveal** | **Boolean** | Blocks fade in as they scroll into view. |  [optional] |
|**progressBar** | **Boolean** | A thin bar at the top that fills as the visitor scrolls. |  [optional] |
|**intro** | [**IntroEnum**](#IntroEnum) | A skippable opening: the avatar (logo) or the display name, once per visit. |  [optional] |
|**introSkip** | [**IntroSkipEnum**](#IntroSkipEnum) | The skip control: a themed pill button, a plain text link, or none (tapping anywhere or any key still skips). |  [optional] |
|**introSkipLabel** | **String** |  |  [optional] |
|**introSkipPosition** | [**IntroSkipPositionEnum**](#IntroSkipPositionEnum) |  |  [optional] |
|**introDurationMs** | **Integer** | How long the intro shows before fading out. |  [optional] |
|**introRepeat** | [**IntroRepeatEnum**](#IntroRepeatEnum) | session: once per visit; always: on every page load. |  [optional] |
|**cursor** | [**CursorEnum**](#CursorEnum) | Desktop only; the system cursor stays usable. |  [optional] |
|**cursorEmoji** | **String** |  |  [optional] |
|**cursorTrail** | **Boolean** | Fading dots behind the pointer; full level only. |  [optional] |
|**colorSchemeToggle** | **Boolean** | Shows a light/dark switch that sets data-lh-scheme on the page. |  [optional] |



## Enum: LevelEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| SUBTLE | &quot;subtle&quot; |
| FULL | &quot;full&quot; |



## Enum: IntroEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| LOGO | &quot;logo&quot; |
| NAME | &quot;name&quot; |



## Enum: IntroSkipEnum

| Name | Value |
|---- | -----|
| PILL | &quot;pill&quot; |
| LINK | &quot;link&quot; |
| NONE | &quot;none&quot; |



## Enum: IntroSkipPositionEnum

| Name | Value |
|---- | -----|
| BOTTOM_CENTER | &quot;bottom-center&quot; |
| BOTTOM_RIGHT | &quot;bottom-right&quot; |
| TOP_RIGHT | &quot;top-right&quot; |



## Enum: IntroRepeatEnum

| Name | Value |
|---- | -----|
| SESSION | &quot;session&quot; |
| ALWAYS | &quot;always&quot; |



## Enum: CursorEnum

| Name | Value |
|---- | -----|
| DEFAULT | &quot;default&quot; |
| DOT | &quot;dot&quot; |
| RING | &quot;ring&quot; |
| GLOW | &quot;glow&quot; |
| EMOJI | &quot;emoji&quot; |



