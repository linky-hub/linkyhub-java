

# PagesPlanRequestBlocksInnerStyle

Look overrides; omitted keeps the existing style. null on a field clears it.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**textColor** | **String** |  |  [optional] |
|**backgroundColor** | **String** | Fills the block wrapper. |  [optional] |
|**buttonColor** | **String** | Overrides the theme button colour inside this block. |  [optional] |
|**accentColor** | **String** |  |  [optional] |
|**borderColor** | **String** |  |  [optional] |
|**radius** | **Integer** | Corner radius in px, for the wrapper and the buttons in it. |  [optional] |
|**padding** | **Integer** | Inner padding in px. |  [optional] |
|**fontFamily** | [**FontFamilyEnum**](#FontFamilyEnum) |  |  [optional] |
|**align** | [**AlignEnum**](#AlignEnum) | Content alignment; overrides the theme default (components.spacing.align). |  [optional] |
|**animation** | [**AnimationEnum**](#AnimationEnum) |  |  [optional] |
|**device** | [**DeviceEnum**](#DeviceEnum) | Show the block only on this device (CSS, breakpoint 768px). Absent &#x3D; both. |  [optional] |
|**responsive** | [**BlocksCreateRequestStyleResponsive**](BlocksCreateRequestStyleResponsive.md) |  |  [optional] |



## Enum: FontFamilyEnum

| Name | Value |
|---- | -----|
| SYSTEM | &quot;System&quot; |
| GEORGIA | &quot;Georgia&quot; |
| TIMES_NEW_ROMAN | &quot;Times New Roman&quot; |
| COURIER_NEW | &quot;Courier New&quot; |
| INTER | &quot;Inter&quot; |
| ROBOTO | &quot;Roboto&quot; |
| OPEN_SANS | &quot;Open Sans&quot; |
| LATO | &quot;Lato&quot; |
| MONTSERRAT | &quot;Montserrat&quot; |
| POPPINS | &quot;Poppins&quot; |
| RALEWAY | &quot;Raleway&quot; |
| NUNITO | &quot;Nunito&quot; |
| SPACE_GROTESK | &quot;Space Grotesk&quot; |
| DM_SANS | &quot;DM Sans&quot; |
| WORK_SANS | &quot;Work Sans&quot; |
| OUTFIT | &quot;Outfit&quot; |
| MANROPE | &quot;Manrope&quot; |
| PLUS_JAKARTA_SANS | &quot;Plus Jakarta Sans&quot; |
| SORA | &quot;Sora&quot; |
| FIGTREE | &quot;Figtree&quot; |
| RUBIK | &quot;Rubik&quot; |
| KARLA | &quot;Karla&quot; |
| MULISH | &quot;Mulish&quot; |
| URBANIST | &quot;Urbanist&quot; |
| LEXEND | &quot;Lexend&quot; |
| BARLOW | &quot;Barlow&quot; |
| IBM_PLEX_SANS | &quot;IBM Plex Sans&quot; |
| SOURCE_SANS_3 | &quot;Source Sans 3&quot; |
| NOTO_SANS | &quot;Noto Sans&quot; |
| QUICKSAND | &quot;Quicksand&quot; |
| JOSEFIN_SANS | &quot;Josefin Sans&quot; |
| ARCHIVO | &quot;Archivo&quot; |
| RED_HAT_DISPLAY | &quot;Red Hat Display&quot; |
| EPILOGUE | &quot;Epilogue&quot; |
| ALBERT_SANS | &quot;Albert Sans&quot; |
| ONEST | &quot;Onest&quot; |
| INSTRUMENT_SANS | &quot;Instrument Sans&quot; |
| BRICOLAGE_GROTESQUE | &quot;Bricolage Grotesque&quot; |
| SCHIBSTED_GROTESK | &quot;Schibsted Grotesk&quot; |
| PLAYFAIR_DISPLAY | &quot;Playfair Display&quot; |
| MERRIWEATHER | &quot;Merriweather&quot; |
| LORA | &quot;Lora&quot; |
| LIBRE_BASKERVILLE | &quot;Libre Baskerville&quot; |
| CORMORANT_GARAMOND | &quot;Cormorant Garamond&quot; |
| EB_GARAMOND | &quot;EB Garamond&quot; |
| CRIMSON_PRO | &quot;Crimson Pro&quot; |
| DM_SERIF_DISPLAY | &quot;DM Serif Display&quot; |
| FRAUNCES | &quot;Fraunces&quot; |
| INSTRUMENT_SERIF | &quot;Instrument Serif&quot; |
| SOURCE_SERIF_4 | &quot;Source Serif 4&quot; |
| NOTO_SERIF | &quot;Noto Serif&quot; |
| BODONI_MODA | &quot;Bodoni Moda&quot; |
| YOUNG_SERIF | &quot;Young Serif&quot; |
| BEBAS_NEUE | &quot;Bebas Neue&quot; |
| OSWALD | &quot;Oswald&quot; |
| ANTON | &quot;Anton&quot; |
| ARCHIVO_BLACK | &quot;Archivo Black&quot; |
| ABRIL_FATFACE | &quot;Abril Fatface&quot; |
| RIGHTEOUS | &quot;Righteous&quot; |
| UNBOUNDED | &quot;Unbounded&quot; |
| SYNE | &quot;Syne&quot; |
| LOBSTER | &quot;Lobster&quot; |
| BUNGEE | &quot;Bungee&quot; |
| MONOTON | &quot;Monoton&quot; |
| RUBIK_MONO_ONE | &quot;Rubik Mono One&quot; |
| DELA_GOTHIC_ONE | &quot;Dela Gothic One&quot; |
| PACIFICO | &quot;Pacifico&quot; |
| CAVEAT | &quot;Caveat&quot; |
| DANCING_SCRIPT | &quot;Dancing Script&quot; |
| SATISFY | &quot;Satisfy&quot; |
| GREAT_VIBES | &quot;Great Vibes&quot; |
| PERMANENT_MARKER | &quot;Permanent Marker&quot; |
| SHADOWS_INTO_LIGHT | &quot;Shadows Into Light&quot; |
| KALAM | &quot;Kalam&quot; |
| JET_BRAINS_MONO | &quot;JetBrains Mono&quot; |
| SPACE_MONO | &quot;Space Mono&quot; |
| IBM_PLEX_MONO | &quot;IBM Plex Mono&quot; |
| FIRA_CODE | &quot;Fira Code&quot; |
| DM_MONO | &quot;DM Mono&quot; |
| ROBOTO_MONO | &quot;Roboto Mono&quot; |



## Enum: AlignEnum

| Name | Value |
|---- | -----|
| LEFT | &quot;left&quot; |
| CENTER | &quot;center&quot; |
| RIGHT | &quot;right&quot; |



## Enum: AnimationEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| IN_FADE | &quot;in-fade&quot; |
| IN_UP | &quot;in-up&quot; |
| IN_ZOOM | &quot;in-zoom&quot; |
| PULSE | &quot;pulse&quot; |
| WIGGLE | &quot;wiggle&quot; |
| BOUNCE | &quot;bounce&quot; |
| GLOW | &quot;glow&quot; |



## Enum: DeviceEnum

| Name | Value |
|---- | -----|
| MOBILE | &quot;mobile&quot; |
| DESKTOP | &quot;desktop&quot; |



