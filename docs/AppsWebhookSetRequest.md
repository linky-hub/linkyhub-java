

# AppsWebhookSetRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**url** | **String** | https, on a public host. |  |
|**events** | [**List&lt;EventsEnum&gt;**](#List&lt;EventsEnum&gt;) |  |  |



## Enum: List&lt;EventsEnum&gt;

| Name | Value |
|---- | -----|
| ORDER_PAID | &quot;order.paid&quot; |
| ORDER_REFUNDED | &quot;order.refunded&quot; |
| ORDER_FULFILLED | &quot;order.fulfilled&quot; |
| PRODUCT_UPDATED | &quot;product.updated&quot; |
| INVENTORY_LOW | &quot;inventory.low&quot; |
| SUBSCRIBER_CREATED | &quot;subscriber.created&quot; |
| EVENT_REGISTRATION | &quot;event.registration&quot; |
| LINK_CLICKED | &quot;link.clicked&quot; |
| GRANT_REVOKED | &quot;grant.revoked&quot; |
| USER_UPDATED | &quot;user.updated&quot; |
| USER_DELETED | &quot;user.deleted&quot; |



