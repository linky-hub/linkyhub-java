

# PagesThemeRequestThemeTypography


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**headingFont** | **String** |  |  [optional] |
|**buttonFont** | **String** |  |  [optional] |
|**nameSize** | **Integer** | Number in px, 14 to 72. |  [optional] |
|**bodySize** | **Integer** | Number in px, 12 to 22. |  [optional] |
|**buttonSize** | **Integer** | Number in px, 12 to 22. |  [optional] |
|**headingSize** | **Integer** | Block titles and section headings (h2, h3). Absent &#x3D; each one&#39;s built-in size. |  [optional] |
|**bioSize** | **Integer** | Number in px, 11 to 24. |  [optional] |
|**captionSize** | **Integer** | Image and media captions. |  [optional] |
|**headingWeight** | [**HeadingWeightEnum**](#HeadingWeightEnum) |  |  [optional] |
|**bodyWeight** | [**BodyWeightEnum**](#BodyWeightEnum) |  |  [optional] |
|**nameWeight** | [**NameWeightEnum**](#NameWeightEnum) |  |  [optional] |
|**buttonWeight** | [**ButtonWeightEnum**](#ButtonWeightEnum) | Link buttons. |  [optional] |
|**nameCase** | [**NameCaseEnum**](#NameCaseEnum) |  |  [optional] |
|**headingCase** | [**HeadingCaseEnum**](#HeadingCaseEnum) |  |  [optional] |
|**textWrap** | [**TextWrapEnum**](#TextWrapEnum) | balance evens out heading lines; pretty avoids a lone last word in paragraphs. Absent &#x3D; auto. |  [optional] |
|**lineHeight** | **BigDecimal** | Number in × the font size (unitless), 1 to 2.2. |  [optional] |
|**letterSpacing** | **BigDecimal** | Number in em, -0.05 to 0.3. |  [optional] |
|**headingLetterSpacing** | **BigDecimal** | Number in em, -0.05 to 0.3. |  [optional] |
|**customFonts** | [**List&lt;PagesThemeRequestThemeTypographyCustomFontsInner&gt;**](PagesThemeRequestThemeTypographyCustomFontsInner.md) | Uploaded fonts; several files may share a family (one per weight/style). |  [optional] |



## Enum: HeadingWeightEnum

| Name | Value |
|---- | -----|
| _400 | &quot;400&quot; |
| _500 | &quot;500&quot; |
| _600 | &quot;600&quot; |
| _700 | &quot;700&quot; |
| _800 | &quot;800&quot; |
| _900 | &quot;900&quot; |



## Enum: BodyWeightEnum

| Name | Value |
|---- | -----|
| _300 | &quot;300&quot; |
| _400 | &quot;400&quot; |
| _500 | &quot;500&quot; |
| _600 | &quot;600&quot; |
| _700 | &quot;700&quot; |
| _800 | &quot;800&quot; |
| _900 | &quot;900&quot; |



## Enum: NameWeightEnum

| Name | Value |
|---- | -----|
| _300 | &quot;300&quot; |
| _400 | &quot;400&quot; |
| _500 | &quot;500&quot; |
| _600 | &quot;600&quot; |
| _700 | &quot;700&quot; |
| _800 | &quot;800&quot; |
| _900 | &quot;900&quot; |



## Enum: ButtonWeightEnum

| Name | Value |
|---- | -----|
| _300 | &quot;300&quot; |
| _400 | &quot;400&quot; |
| _500 | &quot;500&quot; |
| _600 | &quot;600&quot; |
| _700 | &quot;700&quot; |
| _800 | &quot;800&quot; |
| _900 | &quot;900&quot; |



## Enum: NameCaseEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| UPPERCASE | &quot;uppercase&quot; |
| LOWERCASE | &quot;lowercase&quot; |
| CAPITALIZE | &quot;capitalize&quot; |



## Enum: HeadingCaseEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| UPPERCASE | &quot;uppercase&quot; |
| LOWERCASE | &quot;lowercase&quot; |
| CAPITALIZE | &quot;capitalize&quot; |



## Enum: TextWrapEnum

| Name | Value |
|---- | -----|
| AUTO | &quot;auto&quot; |
| BALANCE | &quot;balance&quot; |
| PRETTY | &quot;pretty&quot; |



