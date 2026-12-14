

# BlocksCreateRequestStyleEffectsBlockInner


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**kind** | [**KindEnum**](#KindEnum) |  |  |
|**trigger** | [**TriggerEnum**](#TriggerEnum) | Default depends on the kind (spin: hover, float: loop, blurIn: inView, spark: click). Pointer-follow kinds (tilt3d, magnet, spotlight) always follow the pointer. |  [optional] |
|**duration** | **Integer** | ms; default depends on the kind. |  [optional] |
|**delay** | **Integer** | ms |  [optional] |
|**intensity** | **BigDecimal** | 1 is the default strength; for spin and flips it is the number of turns. |  [optional] |
|**easing** | [**EasingEnum**](#EasingEnum) |  |  [optional] |
|**repeat** | **Integer** |  |  [optional] |
|**direction** | [**DirectionEnum**](#DirectionEnum) | reverse spins counter-clockwise. |  [optional] |
|**color** | **String** | For glow, shine, beams, rings, sparks and text effects; default the theme accent. |  [optional] |
|**emoji** | **String** | emoji kind: what bursts out; default 🎉. |  [optional] |
|**separator** | [**SeparatorEnum**](#SeparatorEnum) | rotatingWords: splits the text into the words that take turns; default ·. |  [optional] |
|**swap** | [**SwapEnum**](#SwapEnum) | rotatingWords: how each word comes in; default fade. |  [optional] |
|**order** | [**OrderEnum**](#OrderEnum) | rotatingWords: take turns in order or at random; default sequence. |  [optional] |
|**pauseOnHover** | **Boolean** | rotatingWords: hold the current word while the pointer is over it; default false. |  [optional] |
|**locale** | **String** |  |  [optional] |



## Enum: KindEnum

| Name | Value |
|---- | -----|
| SPIN | &quot;spin&quot; |
| WOBBLE | &quot;wobble&quot; |
| JELLO | &quot;jello&quot; |
| BOUNCE | &quot;bounce&quot; |
| PULSE | &quot;pulse&quot; |
| HEARTBEAT | &quot;heartbeat&quot; |
| SWING | &quot;swing&quot; |
| SHAKE | &quot;shake&quot; |
| FLIP_X | &quot;flipX&quot; |
| FLIP_Y | &quot;flipY&quot; |
| FLOAT | &quot;float&quot; |
| TILT3D | &quot;tilt3d&quot; |
| MAGNET | &quot;magnet&quot; |
| SCALE_POP | &quot;scalePop&quot; |
| RUBBER_BAND | &quot;rubberBand&quot; |
| ROTATE_IN | &quot;rotateIn&quot; |
| GROW | &quot;grow&quot; |
| LIFT | &quot;lift&quot; |
| SHRINK | &quot;shrink&quot; |
| GLOW | &quot;glow&quot; |
| TINT | &quot;tint&quot; |
| SHINE | &quot;shine&quot; |
| SHIMMER | &quot;shimmer&quot; |
| GRADIENT_SHIFT | &quot;gradientShift&quot; |
| HUE_ROTATE | &quot;hueRotate&quot; |
| SPOTLIGHT | &quot;spotlight&quot; |
| BORDER_BEAM | &quot;borderBeam&quot; |
| NEON_FLICKER | &quot;neonFlicker&quot; |
| SHINY_TEXT | &quot;shinyText&quot; |
| GRADIENT_TEXT | &quot;gradientText&quot; |
| SPLIT_LETTERS | &quot;splitLetters&quot; |
| WAVE | &quot;wave&quot; |
| BLUR_IN | &quot;blurIn&quot; |
| GLITCH | &quot;glitch&quot; |
| TYPEWRITER | &quot;typewriter&quot; |
| SCRAMBLE | &quot;scramble&quot; |
| COUNT_UP | &quot;countUp&quot; |
| ROTATING_WORDS | &quot;rotatingWords&quot; |
| SPARK | &quot;spark&quot; |
| RIPPLE | &quot;ripple&quot; |
| CONFETTI | &quot;confetti&quot; |
| EMOJI | &quot;emoji&quot; |
| GLOW_RING | &quot;glowRing&quot; |
| ORBIT_RING | &quot;orbitRing&quot; |
| BLOB | &quot;blob&quot; |
| KEN_BURNS | &quot;kenBurns&quot; |



## Enum: TriggerEnum

| Name | Value |
|---- | -----|
| HOVER | &quot;hover&quot; |
| IN_VIEW | &quot;inView&quot; |
| LOOP | &quot;loop&quot; |
| CLICK | &quot;click&quot; |
| PRESS | &quot;press&quot; |
| LOAD | &quot;load&quot; |



## Enum: EasingEnum

| Name | Value |
|---- | -----|
| EASE | &quot;ease&quot; |
| EASE_IN | &quot;ease-in&quot; |
| EASE_OUT | &quot;ease-out&quot; |
| EASE_IN_OUT | &quot;ease-in-out&quot; |
| LINEAR | &quot;linear&quot; |
| SPRING | &quot;spring&quot; |
| SNAPPY | &quot;snappy&quot; |



## Enum: DirectionEnum

| Name | Value |
|---- | -----|
| NORMAL | &quot;normal&quot; |
| REVERSE | &quot;reverse&quot; |
| ALTERNATE | &quot;alternate&quot; |



## Enum: SeparatorEnum

| Name | Value |
|---- | -----|
| u | &quot;·&quot; |
| PIPE | &quot;|&quot; |
| SLASH | &quot;/&quot; |
| COMMA | &quot;,&quot; |



## Enum: SwapEnum

| Name | Value |
|---- | -----|
| FADE | &quot;fade&quot; |
| SLIDE | &quot;slide&quot; |
| FLIP | &quot;flip&quot; |
| TYPEWRITER | &quot;typewriter&quot; |



## Enum: OrderEnum

| Name | Value |
|---- | -----|
| SEQUENCE | &quot;sequence&quot; |
| RANDOM | &quot;random&quot; |



