

# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsCache

CDN caching of the public page and purging your own Cloudflare zone.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**cdn** | **Boolean** | Let CDNs (yours or ours) cache this page when nothing on it varies per visitor. Default false. |  [optional] |
|**sMaxAge** | **Integer** | Seconds a CDN may serve its copy. Default 300. |  [optional] |
|**staleWhileRevalidate** | **Integer** | Seconds a CDN may serve a stale copy while it refetches. Default 3600. |  [optional] |
|**cloudflarePurge** | **Boolean** | Purge your own Cloudflare zone (Integrations → Cloudflare) when the page changes. Default false. |  [optional] |
|**cloudflarePurgeMode** | [**CloudflarePurgeModeEnum**](#CloudflarePurgeModeEnum) | files: every URL of the page (base, each language, ?lang&#x3D;), any plan. prefixes: also purge by path prefix (Cloudflare Enterprise). Default files. |  [optional] |



## Enum: CloudflarePurgeModeEnum

| Name | Value |
|---- | -----|
| FILES | &quot;files&quot; |
| PREFIXES | &quot;prefixes&quot; |



