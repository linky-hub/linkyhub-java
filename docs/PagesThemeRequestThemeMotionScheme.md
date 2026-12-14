

# PagesThemeRequestThemeMotionScheme

Light/dark: the default, the visitor switch (placement, style, size) and how long a choice is remembered.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**_default** | [**DefaultEnum**](#DefaultEnum) | What a first-time visitor sees; system follows their device. |  [optional] |
|**toggle** | [**PagesThemeRequestThemeMotionSchemeToggle**](PagesThemeRequestThemeMotionSchemeToggle.md) |  |  [optional] |
|**remember** | [**RememberEnum**](#RememberEnum) | How long the visitor&#39;s choice is kept on their device. |  [optional] |



## Enum: DefaultEnum

| Name | Value |
|---- | -----|
| SYSTEM | &quot;system&quot; |
| LIGHT | &quot;light&quot; |
| DARK | &quot;dark&quot; |



## Enum: RememberEnum

| Name | Value |
|---- | -----|
| FOREVER | &quot;forever&quot; |
| SESSION | &quot;session&quot; |
| NONE | &quot;none&quot; |



