

# BlocksCreateRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | **String** | A block type, e.g. LINK, TEXT, PRODUCT. |  |
|**afterBlockId** | **String** |  |  [optional] |
|**settings** | **Object** | Checked against the block type’s schema. |  [optional] |
|**style** | [**BlocksCreateRequestStyle**](BlocksCreateRequestStyle.md) |  |  [optional] |
|**dryRun** | **Boolean** | Validate only: returns the settings as they would be saved, and creates nothing. |  [optional] |
|**allowEmpty** | **Boolean** | Allow a block whose required content (e.g. SOCIAL items, GALLERY images) is empty. Off by default: such blocks render nothing. |  [optional] |



