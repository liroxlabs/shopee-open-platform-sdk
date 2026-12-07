# v2.fbs.query_br_sku_block_status

method: GET  path: /api/v2/fbs/query_br_sku_block_status

## Request Parameters

- shop_sku_id (string) REQUIRED
  sample: 123_234

## Response Parameters

message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
response (object): 
  shop_sku_id (string): <p>itemID_modelID</p>
  is_block (boolean): <p>product is blocked and warehouse stock cannot be sold</p>
  shop_item_id (int64): <p>ID of item</p>
  shop_model_id (int64): <p>ID of model</p>
  shop_item_name (string): <p>Name of Item</p>
  shop_model_name (string): <p>Name of model</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>

## Response Sample

```json
(none)
```
