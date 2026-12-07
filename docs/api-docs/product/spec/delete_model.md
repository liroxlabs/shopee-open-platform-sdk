# v2.product.delete_model

method: POST  path: /api/v2/product/delete_model

## Request Parameters

- item_id (int64) REQUIRED
  sample: 1000
  desc: ID of item.
- model_id (int64) REQUIRED
  sample: 3456
  desc: ID of model.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.

## Response Sample

```json
{
"error": "",
"message": "",
"warning": "",
"request_id": "aaaaaaa",
}
```
