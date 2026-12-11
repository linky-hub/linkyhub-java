

# BlocksUpdateRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**settings** | **Object** | The full settings; checked against the block type’s schema. |  [optional] |
|**hidden** | **Boolean** |  |  [optional] |
|**style** | [**BlocksUpdateRequestStyle**](BlocksUpdateRequestStyle.md) |  |  [optional] |
|**visibleFrom** | **OffsetDateTime** |  |  [optional] |
|**visibleUntil** | **OffsetDateTime** |  |  [optional] |
|**dryRun** | **Boolean** | Validate the settings only; changes nothing. |  [optional] |
|**allowEmpty** | **Boolean** | Allow emptying the type’s required content (see blocks.create). |  [optional] |



