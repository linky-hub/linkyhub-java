

# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsSeo

Search indexing and share meta. Title and description templates: seoTitle / seoDescription labels.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**index** | **Boolean** | Let search engines list the page. Default true (drafts and locked pages are never indexed). |  [optional] |
|**follow** | **Boolean** | Let search engines follow the page’s links. Default true. |  [optional] |
|**noarchive** | **Boolean** | Ask search engines not to keep a cached copy. Default false. |  [optional] |
|**noimageindex** | **Boolean** | Ask search engines not to index the page’s images. Default false. |  [optional] |
|**ogType** | [**OgTypeEnum**](#OgTypeEnum) | Open Graph type. Default profile. |  [optional] |
|**twitterCard** | [**TwitterCardEnum**](#TwitterCardEnum) | X/Twitter card size. Default summary_large_image. |  [optional] |
|**twitterHandle** | **String** | The creator’s X handle (twitter:creator). |  [optional] |
|**ogImageAlt** | **String** | Alt text of the share image. Default the page title. |  [optional] |
|**siteName** | **String** | og:site_name, {name}/{username} filled in. Default {name}. |  [optional] |
|**twitterSite** | **String** | twitter:site handle. Default none. |  [optional] |
|**lockedPreview** | [**LockedPreviewEnum**](#LockedPreviewEnum) | Password-protected pages: full shares name and bio as usual; minimal shares only the name. Default full. |  [optional] |
|**shareImageHost** | [**ShareImageHostEnum**](#ShareImageHostEnum) | Served through your own site (proxy): site links the share image on your address (needs a proxy snippet copied after this option existed). Default linkyhub. |  [optional] |
|**schemaType** | [**SchemaTypeEnum**](#SchemaTypeEnum) | What the page is about. Default Person. |  [optional] |
|**schemaSameAs** | [**SchemaSameAsEnum**](#SchemaSameAsEnum) | auto: the social links become sameAs. Default auto. |  [optional] |
|**schemaBlocks** | **Boolean** | Include the blocks’ nodes (FAQ, products, events, reviews, videos, locations, releases). Default true. |  [optional] |
|**includeInSitemap** | **Boolean** | List the page in sitemaps. Default true (never when not indexed). |  [optional] |
|**verifyGoogle** | **String** | google-site-verification content. |  [optional] |
|**verifyBing** | **String** | msvalidate.01 content. |  [optional] |
|**verifyPinterest** | **String** | p:domain_verify content. |  [optional] |
|**verifyYandex** | **String** | yandex-verification content. |  [optional] |
|**verifyFacebook** | **String** | facebook-domain-verification content. |  [optional] |
|**titleSuffix** | **String** | Appended to the title, e.g. \&quot; | Shop\&quot;. Default none. |  [optional] |
|**descriptionMaxLength** | **Integer** | Trim the description at a word boundary to this length. Unset &#x3D; as written. |  [optional] |
|**ogLocale** | **Boolean** | Emit og:locale and og:locale:alternate from the page’s languages. Default true. |  [optional] |
|**canonical** | [**CanonicalEnum**](#CanonicalEnum) | auto: site URL &gt; custom domain &gt; Linky Hub URL; verified: like auto, but the site URL only once the site check has passed; url: canonicalUrl. Default auto. |  [optional] |
|**canonicalUrl** | **String** | The canonical when canonical is url. |  [optional] |
|**siteRecheckDays** | **Integer** | canonical verified: re-run the site check this often (days); a site that no longer serves the page loses the mark. 0 &#x3D; never. Default 7. |  [optional] |
|**aiCrawlers** | [**AiCrawlersEnum**](#AiCrawlersEnum) | On a custom domain, robots.txt allows or blocks AI crawlers (GPTBot, ClaudeBot, PerplexityBot…). Default allow. |  [optional] |
|**llmsTxt** | **Boolean** | Serve an llms.txt for the page (/{username}/llms.txt, /llms.txt on a custom domain). Default false. |  [optional] |
|**indexNow** | **Boolean** | Tell IndexNow engines (Bing, Yandex…) when the page changes. Default false. |  [optional] |
|**renameRedirectDays** | **Integer** | After a username change, the old /{username} redirects here for this many days. Default 0 (off). |  [optional] |
|**preloadHero** | **Boolean** | Load the header avatar first (fetchpriority&#x3D;high) for a faster LCP. Default false. |  [optional] |
|**listInSitemap** | **Boolean** | List the page in the linkyhub.net sitemap. Default false. |  [optional] |
|**sitemapPriority** | **BigDecimal** | Sitemap priority, 0–1. Default 0.5 (not emitted when unset). |  [optional] |
|**focusKeyword** | **String** | Keyword the SEO checklist looks for in title, description, name and alt text. |  [optional] |
|**checklist** | **Boolean** | Show the SEO checklist in the editor. Default true. |  [optional] |
|**publishWarnings** | **Boolean** | Show the count of open SEO checklist items on the Publish button. Default true. |  [optional] |
|**previewTargets** | [**PreviewTargetsEnum**](#PreviewTargetsEnum) | Previews in the SEO tab: all (Google, iMessage, X), google, share (iMessage and X) or none. Default all. |  [optional] |
|**structuredData** | **Boolean** | One schema.org JSON-LD graph: ProfilePage and its entity, plus FAQ, products, events, reviews, videos, releases and locations from blocks (schemaBlocks; each block can opt out). Default false. |  [optional] |



## Enum: OgTypeEnum

| Name | Value |
|---- | -----|
| PROFILE | &quot;profile&quot; |
| WEBSITE | &quot;website&quot; |



## Enum: TwitterCardEnum

| Name | Value |
|---- | -----|
| SUMMARY_LARGE_IMAGE | &quot;summary_large_image&quot; |
| SUMMARY | &quot;summary&quot; |



## Enum: LockedPreviewEnum

| Name | Value |
|---- | -----|
| FULL | &quot;full&quot; |
| MINIMAL | &quot;minimal&quot; |



## Enum: ShareImageHostEnum

| Name | Value |
|---- | -----|
| LINKYHUB | &quot;linkyhub&quot; |
| SITE | &quot;site&quot; |



## Enum: SchemaTypeEnum

| Name | Value |
|---- | -----|
| PERSON | &quot;Person&quot; |
| ORGANIZATION | &quot;Organization&quot; |
| LOCAL_BUSINESS | &quot;LocalBusiness&quot; |
| BRAND | &quot;Brand&quot; |



## Enum: SchemaSameAsEnum

| Name | Value |
|---- | -----|
| AUTO | &quot;auto&quot; |
| OFF | &quot;off&quot; |



## Enum: CanonicalEnum

| Name | Value |
|---- | -----|
| AUTO | &quot;auto&quot; |
| VERIFIED | &quot;verified&quot; |
| LINKYHUB | &quot;linkyhub&quot; |
| DOMAIN | &quot;domain&quot; |
| URL | &quot;url&quot; |



## Enum: AiCrawlersEnum

| Name | Value |
|---- | -----|
| ALLOW | &quot;allow&quot; |
| BLOCK | &quot;block&quot; |



## Enum: PreviewTargetsEnum

| Name | Value |
|---- | -----|
| ALL | &quot;all&quot; |
| GOOGLE | &quot;google&quot; |
| SHARE | &quot;share&quot; |
| NONE | &quot;none&quot; |



