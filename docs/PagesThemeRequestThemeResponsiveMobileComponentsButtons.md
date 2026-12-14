

# PagesThemeRequestThemeResponsiveMobileComponentsButtons


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**primaryBg** | **String** | Primary background |  [optional] |
|**primaryText** | **String** | Primary text |  [optional] |
|**primaryBorder** | **String** | Primary border |  [optional] |
|**borderWidth** | **Integer** | Border width (px, 0 to 6) |  [optional] |
|**radius** | **Integer** | Radius (px, 0 to 40) |  [optional] |
|**paddingY** | **Integer** | Padding (vertical) (px, 0 to 32) |  [optional] |
|**paddingX** | **Integer** | Padding (horizontal) (px, 0 to 48) |  [optional] |
|**linkPadding** | [**LinkPaddingEnum**](#LinkPaddingEnum) | Link blocks use this padding |  [optional] |
|**shadow** | [**ShadowEnum**](#ShadowEnum) | Shadow |  [optional] |
|**weight** | [**WeightEnum**](#WeightEnum) | Weight |  [optional] |
|**textCase** | [**TextCaseEnum**](#TextCaseEnum) | Text case |  [optional] |
|**secondaryBg** | **String** | Secondary background |  [optional] |
|**secondaryText** | **String** | Secondary text |  [optional] |
|**secondaryBorder** | **String** | Secondary border |  [optional] |
|**ghostText** | **String** | Ghost text |  [optional] |
|**autoText** | [**AutoTextEnum**](#AutoTextEnum) | Primary text auto-contrast (black or white, whichever reads best on the button colour; overrides Primary text) |  [optional] |
|**hover** | [**HoverEnum**](#HoverEnum) | Hover |  [optional] |
|**hoverAmount** | **Integer** | Hover amount (%, 0 to 30) |  [optional] |
|**hoverBg** | **String** | Primary background on hover |  [optional] |
|**hoverText** | **String** | Primary text on hover |  [optional] |
|**linkHover** | [**LinkHoverEnum**](#LinkHoverEnum) | Link blocks use this hover/press too |  [optional] |
|**feedbackStyle** | [**FeedbackStyleEnum**](#FeedbackStyleEnum) | Link \&quot;Copied\&quot; feedback |  [optional] |
|**pressScale** | **Integer** | Size while pressed (%, 90 to 100) |  [optional] |
|**transitionMs** | **Integer** | Hover/press transition (ms, 0 to 600) |  [optional] |
|**transitionEase** | [**TransitionEaseEnum**](#TransitionEaseEnum) | Hover/press easing |  [optional] |
|**loadingStyle** | [**LoadingStyleEnum**](#LoadingStyleEnum) | While submitting |  [optional] |
|**fontSize** | **Integer** | Text size (px, 11 to 22) |  [optional] |
|**gap** | **Integer** | Gap between icon and text (px, 0 to 24) |  [optional] |
|**secondaryBorderWidth** | **Integer** | Secondary border width (px, 0 to 6) |  [optional] |
|**ghostHoverTint** | **Integer** | Ghost hover tint (%, 0 to 30) |  [optional] |



## Enum: LinkPaddingEnum

| Name | Value |
|---- | -----|
| PRESET | &quot;preset&quot; |
| THEME | &quot;theme&quot; |



## Enum: ShadowEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| SM | &quot;sm&quot; |
| MD | &quot;md&quot; |
| LG | &quot;lg&quot; |
| HARD | &quot;hard&quot; |
| GLOW | &quot;glow&quot; |



## Enum: WeightEnum

| Name | Value |
|---- | -----|
| _400 | &quot;400&quot; |
| _500 | &quot;500&quot; |
| _600 | &quot;600&quot; |
| _700 | &quot;700&quot; |
| _800 | &quot;800&quot; |



## Enum: TextCaseEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| UPPERCASE | &quot;uppercase&quot; |



## Enum: AutoTextEnum

| Name | Value |
|---- | -----|
| ON | &quot;on&quot; |
| OFF | &quot;off&quot; |



## Enum: HoverEnum

| Name | Value |
|---- | -----|
| BRIGHTEN | &quot;brighten&quot; |
| DARKEN | &quot;darken&quot; |
| LIFT | &quot;lift&quot; |
| SCALE | &quot;scale&quot; |
| NONE | &quot;none&quot; |



## Enum: LinkHoverEnum

| Name | Value |
|---- | -----|
| OFF | &quot;off&quot; |
| ON | &quot;on&quot; |



## Enum: FeedbackStyleEnum

| Name | Value |
|---- | -----|
| OVERLAY | &quot;overlay&quot; |
| REPLACE_TEXT | &quot;replaceText&quot; |
| TOAST | &quot;toast&quot; |



## Enum: TransitionEaseEnum

| Name | Value |
|---- | -----|
| EASE | &quot;ease&quot; |
| EASE_OUT | &quot;ease-out&quot; |
| EASE_IN_OUT | &quot;ease-in-out&quot; |
| LINEAR | &quot;linear&quot; |
| SPRING | &quot;spring&quot; |



## Enum: LoadingStyleEnum

| Name | Value |
|---- | -----|
| TEXT | &quot;text&quot; |
| SPINNER | &quot;spinner&quot; |
| SPINNER_TEXT | &quot;spinner+text&quot; |



