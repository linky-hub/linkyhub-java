

# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsUnpublished

What a not-yet-published page shows.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**mode** | [**ModeEnum**](#ModeEnum) | What an unpublished page shows: the notice, a coming-soon page, or a redirect. Default notice. |  [optional] |
|**launchAt** | **OffsetDateTime** | Coming soon: launch time (ISO 8601) for a countdown. |  [optional] |
|**redirectUrl** | **String** | Redirect: where visitors go instead. |  [optional] |
|**collectEmails** | **Boolean** | Coming soon: a waitlist form that adds visitors to the creator’s audience. Default false. |  [optional] |



## Enum: ModeEnum

| Name | Value |
|---- | -----|
| NOTICE | &quot;notice&quot; |
| COMING_SOON | &quot;comingSoon&quot; |
| REDIRECT | &quot;redirect&quot; |



