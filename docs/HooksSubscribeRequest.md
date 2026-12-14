

# HooksSubscribeRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**url** | **URI** |  |  |
|**events** | [**List&lt;EventsEnum&gt;**](#List&lt;EventsEnum&gt;) |  |  |
|**source** | **String** | Who subscribed, e.g. zapier. |  [optional] |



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



