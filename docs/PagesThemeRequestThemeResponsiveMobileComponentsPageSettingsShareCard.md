

# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsShareCard

The generated share image.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**layout** | [**LayoutEnum**](#LayoutEnum) | Card layout. Default left (avatar beside the name). |  [optional] |
|**avatarShape** | [**AvatarShapeEnum**](#AvatarShapeEnum) | Default circle. |  [optional] |
|**showAvatar** | **Boolean** | Default true. |  [optional] |
|**showTagline** | **Boolean** | Default true. |  [optional] |
|**tagline** | **String** | Line under the name. Default: first line of the bio. |  [optional] |
|**titleSize** | **Integer** | Name size in px. Default 68. |  [optional] |
|**overlay** | **BigDecimal** | Darkening over the background, 0–1. Default 0. |  [optional] |
|**customImage** | [**CustomImageEnum**](#CustomImageEnum) | An uploaded share image (Page.ogImageUrl): normalize re-renders it as a 1200×630 PNG so WhatsApp, LinkedIn and iMessage accept it; direct links the upload as is. Default normalize. |  [optional] |
|**imageFit** | [**ImageFitEnum**](#ImageFitEnum) | normalize: crop to fill (cover) or fit inside on the page background (contain). Default cover. |  [optional] |
|**focalX** | **Integer** | Horizontal focal point (%) kept when a picture is cropped to fill (uploaded share image, background, cover). Default 50. |  [optional] |
|**focalY** | **Integer** | Vertical focal point (%). Default 50. |  [optional] |
|**template** | [**TemplateEnum**](#TemplateEnum) | classic: avatar and name; cover: the background or avatar full bleed with the name over it; miniPage: a phone-style list of the first links; featured: the first product or link image beside the name. Default classic. |  [optional] |
|**buttons** | **Integer** | Link pills drawn on the card (miniPage defaults to 3, others 0). |  [optional] |
|**taglineLines** | **Integer** | Tagline lines before an ellipsis. Unset &#x3D; no limit. |  [optional] |
|**safeArea** | **Integer** | Padding (px) around the content. Default 80. |  [optional] |
|**squareSafe** | **Boolean** | Keep content inside the central 630×630 so square crops (WhatsApp, iMessage) show all of it. Default false. |  [optional] |
|**squareVariant** | **Boolean** | Also link a 1200×1200 square image (first for the small X card). Default false. |  [optional] |
|**blockPages** | [**BlockPagesEnum**](#BlockPagesEnum) | Share links per block (/{username}/s/{blockId}) with their own preview card. Default off. |  [optional] |
|**showPrice** | **Boolean** | Block share cards show the product price. Default true. |  [optional] |



## Enum: LayoutEnum

| Name | Value |
|---- | -----|
| LEFT | &quot;left&quot; |
| CENTER | &quot;center&quot; |



## Enum: AvatarShapeEnum

| Name | Value |
|---- | -----|
| CIRCLE | &quot;circle&quot; |
| ROUNDED | &quot;rounded&quot; |
| SQUARE | &quot;square&quot; |



## Enum: CustomImageEnum

| Name | Value |
|---- | -----|
| NORMALIZE | &quot;normalize&quot; |
| DIRECT | &quot;direct&quot; |



## Enum: ImageFitEnum

| Name | Value |
|---- | -----|
| COVER | &quot;cover&quot; |
| CONTAIN | &quot;contain&quot; |



## Enum: TemplateEnum

| Name | Value |
|---- | -----|
| CLASSIC | &quot;classic&quot; |
| COVER | &quot;cover&quot; |
| MINI_PAGE | &quot;miniPage&quot; |
| FEATURED | &quot;featured&quot; |



## Enum: BlockPagesEnum

| Name | Value |
|---- | -----|
| OFF | &quot;off&quot; |
| PRODUCTS | &quot;products&quot; |
| ALL | &quot;all&quot; |



