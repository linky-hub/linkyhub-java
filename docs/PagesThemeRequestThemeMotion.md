

# PagesThemeRequestThemeMotion


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**level** | [**LevelEnum**](#LevelEnum) | none turns every effect off; visitors who prefer reduced motion always get none. |  [optional] |
|**reveal** | [**PagesThemeRequestThemeMotionReveal**](PagesThemeRequestThemeMotionReveal.md) |  |  [optional] |
|**progressBar** | **Boolean** | A thin bar at the top that fills as the visitor scrolls. |  [optional] |
|**progress** | [**PagesThemeRequestThemeMotionProgress**](PagesThemeRequestThemeMotionProgress.md) |  |  [optional] |
|**intro** | [**IntroEnum**](#IntroEnum) | A skippable opening: the avatar (logo) or the display name, once per visit. |  [optional] |
|**introSkip** | [**IntroSkipEnum**](#IntroSkipEnum) | The skip control: a themed pill button, a plain text link, or none (tapping anywhere or any key still skips). |  [optional] |
|**introSkipLabel** | **String** |  |  [optional] |
|**introSkipPosition** | [**IntroSkipPositionEnum**](#IntroSkipPositionEnum) |  |  [optional] |
|**introDurationMs** | **Integer** | How long the intro shows before fading out. |  [optional] |
|**introRepeat** | [**IntroRepeatEnum**](#IntroRepeatEnum) | session: once per visit; always: on every page load. |  [optional] |
|**introStyle** | [**PagesThemeRequestThemeMotionIntroStyle**](PagesThemeRequestThemeMotionIntroStyle.md) |  |  [optional] |
|**cursor** | [**CursorEnum**](#CursorEnum) | Desktop only; the system cursor stays usable. |  [optional] |
|**cursorEmoji** | **String** |  |  [optional] |
|**cursorStyle** | [**PagesThemeRequestThemeMotionCursorStyle**](PagesThemeRequestThemeMotionCursorStyle.md) |  |  [optional] |
|**cursorTrail** | **Boolean** | Fading dots behind the pointer; full level only. |  [optional] |
|**trail** | [**PagesThemeRequestThemeMotionTrail**](PagesThemeRequestThemeMotionTrail.md) |  |  [optional] |
|**effects** | **Boolean** | Global switch for effects (page defaults and every block style.effects); false turns them all off. |  [optional] |
|**effectsPreset** | [**EffectsPresetEnum**](#EffectsPresetEnum) | A ready-made set of effects for the whole page (avatar, name, buttons, cards…). A block&#39;s own style.effects for a target wins there. |  [optional] |
|**effectsDefaults** | [**PagesThemeRequestThemeMotionEffectsDefaults**](PagesThemeRequestThemeMotionEffectsDefaults.md) |  |  [optional] |
|**effectsIntensity** | **BigDecimal** | Multiplies every effect&#39;s intensity; 0 turns them off. |  [optional] |
|**effectsSpeed** | **BigDecimal** | Speeds every effect up (2 &#x3D; twice as fast) or down (0.5 &#x3D; half speed). |  [optional] |
|**colorSchemeToggle** | **Boolean** | Legacy: same as scheme.toggle.enabled. |  [optional] |
|**scheme** | [**PagesThemeRequestThemeMotionScheme**](PagesThemeRequestThemeMotionScheme.md) |  |  [optional] |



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



## Enum: EffectsPresetEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| PLAYFUL | &quot;playful&quot; |
| PREMIUM | &quot;premium&quot; |
| NEON | &quot;neon&quot; |
| CALM | &quot;calm&quot; |



