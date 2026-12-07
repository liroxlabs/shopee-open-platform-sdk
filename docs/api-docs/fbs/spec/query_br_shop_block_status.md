# v2.fbs.query_br_shop_block_status

method: GET  path: /api/v2/fbs/query_br_shop_block_status

## Request Parameters


## Response Parameters

message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
response (object): 
  shop_id (int64): <p>Shopee's unique identifier for a shop.</p>
  is_block (boolean): <p>shop blocked status</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>

## Response Sample

```json
(none)
```
