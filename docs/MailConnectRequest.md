

# MailConnectRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**channel** | [**ChannelEnum**](#ChannelEnum) |  |  |
|**kind** | **String** | A provider kind from GET /mail/providers. |  |
|**values** | **Map&lt;String, String&gt;** | The kind’s credentialFields; passed straight to the provider gateway and never stored. |  |



## Enum: ChannelEnum

| Name | Value |
|---- | -----|
| EMAIL | &quot;email&quot; |
| SMS | &quot;sms&quot; |



