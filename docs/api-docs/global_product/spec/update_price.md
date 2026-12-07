# v2.global_product.update_price

method: POST  path: /api/v2/global_product/update_price

## Request Parameters

- global_item_id (int) REQUIRED
  sample: 2700143060
  desc: ID of global item.
- price_list (object[]) REQUIRED
  desc: Price setting for global model. Limit is [1,50].
    - global_model_id (int) REQUIRED
      sample: 2000457157
      desc: ID of global model.
    - original_price (float) REQUIRED
      sample: 124.12
      desc: Original price of global item.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier of the API request for error tracking.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "98eae35efff24dd0974c21a847127184"
}
```
