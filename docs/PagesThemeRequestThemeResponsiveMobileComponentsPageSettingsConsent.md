

# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsConsent

Cookie consent banner for tracking pixels.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**mode** | [**ModeEnum**](#ModeEnum) | banner: tracking pixels load only after the visitor accepts. Default none (pixels load at once). |  [optional] |
|**regions** | [**RegionsEnum**](#RegionsEnum) | Who sees the banner: everyone, or only visitors in the EU/EEA, UK and Switzerland (unknown country counts as EU). Default eu-uk. |  [optional] |
|**rememberDays** | **Integer** | Days a choice is remembered. Default 180. |  [optional] |
|**position** | [**PositionEnum**](#PositionEnum) | Where the banner sits. Default bottom. |  [optional] |
|**style** | [**StyleEnum**](#StyleEnum) | Full-width bar or a floating card. Default bar. |  [optional] |
|**showReject** | **Boolean** | Show a Reject button next to Accept. Default true. |  [optional] |
|**googleConsentMode** | **Boolean** | Load Google Analytics at once in Consent Mode (no cookies until accepted). Default true. |  [optional] |
|**granular** | **Boolean** | Banner gets a Preferences panel with an Analytics and a Marketing switch. Default false (Accept/Reject only). |  [optional] |
|**provider** | [**ProviderEnum**](#ProviderEnum) | Who asks for consent: builtin (our banner) or the creator’s own consent tool, connected under Pixels. A tool replaces the banner and gates pixels by its own per-category answer; nothing loads until it grants. Default builtin. |  [optional] |
|**respectGpc** | **Boolean** | Treat Global Privacy Control / Do Not Track as a reject. Default false. |  [optional] |
|**gpcScope** | [**GpcScopeEnum**](#GpcScopeEnum) | What GPC/DNT rejects: marketing only, or analytics too. Default marketing. |  [optional] |
|**euMode** | [**EuModeEnum**](#EuModeEnum) | EU/EEA, UK, Switzerland (and unknown country). Default opt-in. |  [optional] |
|**usMode** | [**UsModeEnum**](#UsModeEnum) | US states with privacy laws (all of the US when the state is unknown). Default: as otherMode. |  [optional] |
|**otherMode** | [**OtherModeEnum**](#OtherModeEnum) | Everywhere else. Default opt-in with regions all, else none. |  [optional] |
|**reopenLink** | [**ReopenLinkEnum**](#ReopenLinkEnum) | Where the “Cookie settings” link sits once a choice is made (label: consentSettings). Default none; window.lhConsent.open() works either way. |  [optional] |
|**doNotSellLink** | **Boolean** | In opt-out regions, show “Do not sell or share my personal information” in the footer (label: doNotSell). Default true. |  [optional] |
|**clientGeo** | **Boolean** | When the server cannot place the visitor (a creator proxy that forwards no visitor IP), the browser asks Linky Hub for its own country/state (up to 1.5 s) before falling back to the strictest rules. Default true. |  [optional] |
|**cmpTimeoutMs** | **Integer** | With a consent tool: how long to wait for its answer before falling back to our own rule, and only in a detected opt-out region (unknown region stays closed). Default 3000. |  [optional] |
|**lucidaMode** | [**LucidaModeEnum**](#LucidaModeEnum) | Lucida before analytics consent. block: not loaded until granted; cookieless: loads at once, counting anonymously with no lc_* cookies or replay (needs cookieless mode on in the Lucida project), upgraded to full identity when analytics is granted. Default block. |  [optional] |
|**reloadOnWithdraw** | **Boolean** | Reload the page after a visitor withdraws consent, as well as revoking at once. Default false. |  [optional] |
|**records** | **Boolean** | Keep proof of each choice (pseudonymous id, choices, banner version, region, browser family; no IP). Default false. |  [optional] |
|**recordRetentionMonths** | **Integer** | Months consent records are kept. Default 12. |  [optional] |
|**googleMode** | [**GoogleModeEnum**](#GoogleModeEnum) | Consent Mode v2. basic: only Google Analytics loads before consent (as before); advanced: Google Ads and GTM load too, sending cookieless pings until granted. Default basic. |  [optional] |
|**googleUrlPassthrough** | **Boolean** | Consent Mode url_passthrough: carry ad click ids in links while cookies are denied. Default false. |  [optional] |
|**googleAdsDataRedaction** | **Boolean** | Consent Mode ads_data_redaction while ad_storage is denied. Default false. |  [optional] |
|**googleWaitForUpdate** | **Integer** | Consent Mode wait_for_update in ms (0 &#x3D; off). Default 0. |  [optional] |
|**googleRegionDefaults** | **Boolean** | Apply the denied defaults only to EU/EEA, UK and Switzerland; granted elsewhere. Default false (denied everywhere). |  [optional] |



## Enum: ModeEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| BANNER | &quot;banner&quot; |



## Enum: RegionsEnum

| Name | Value |
|---- | -----|
| ALL | &quot;all&quot; |
| EU_UK | &quot;eu-uk&quot; |



## Enum: PositionEnum

| Name | Value |
|---- | -----|
| BOTTOM | &quot;bottom&quot; |
| TOP | &quot;top&quot; |
| BOTTOM_LEFT | &quot;bottom-left&quot; |
| BOTTOM_RIGHT | &quot;bottom-right&quot; |



## Enum: StyleEnum

| Name | Value |
|---- | -----|
| BAR | &quot;bar&quot; |
| CARD | &quot;card&quot; |



## Enum: ProviderEnum

| Name | Value |
|---- | -----|
| BUILTIN | &quot;builtin&quot; |
| COOKIEMUNCH | &quot;cookiemunch&quot; |
| COOKIEBOT | &quot;cookiebot&quot; |
| ONETRUST | &quot;onetrust&quot; |
| USERCENTRICS | &quot;usercentrics&quot; |
| TERMLY | &quot;termly&quot; |
| IUBENDA | &quot;iubenda&quot; |
| DIDOMI | &quot;didomi&quot; |
| COOKIEYES | &quot;cookieyes&quot; |
| OSANO | &quot;osano&quot; |
| AXEPTIO | &quot;axeptio&quot; |
| COMPLIANZ | &quot;complianz&quot; |
| TCF | &quot;tcf&quot; |



## Enum: GpcScopeEnum

| Name | Value |
|---- | -----|
| MARKETING | &quot;marketing&quot; |
| ALL | &quot;all&quot; |



## Enum: EuModeEnum

| Name | Value |
|---- | -----|
| OPT_IN | &quot;opt-in&quot; |
| OPT_OUT | &quot;opt-out&quot; |
| NONE | &quot;none&quot; |



## Enum: UsModeEnum

| Name | Value |
|---- | -----|
| OPT_IN | &quot;opt-in&quot; |
| OPT_OUT | &quot;opt-out&quot; |
| NONE | &quot;none&quot; |



## Enum: OtherModeEnum

| Name | Value |
|---- | -----|
| OPT_IN | &quot;opt-in&quot; |
| OPT_OUT | &quot;opt-out&quot; |
| NONE | &quot;none&quot; |



## Enum: ReopenLinkEnum

| Name | Value |
|---- | -----|
| NONE | &quot;none&quot; |
| FOOTER | &quot;footer&quot; |
| FLOATING | &quot;floating&quot; |



## Enum: LucidaModeEnum

| Name | Value |
|---- | -----|
| BLOCK | &quot;block&quot; |
| COOKIELESS | &quot;cookieless&quot; |



## Enum: GoogleModeEnum

| Name | Value |
|---- | -----|
| BASIC | &quot;basic&quot; |
| ADVANCED | &quot;advanced&quot; |



