# v2.global_product.update_size_chart

method: POST  path: /api/v2/global_product/update_size_chart

## Request Parameters

- global_item_id (int) REQUIRED
  sample: 3000141126
  desc: Id of global item.
- size_chart (string) REQUIRED
  sample: c54265d475b85e00ffb2404585e32b6f
  desc: Image id of size chart.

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
    "request_id": "98eae35efff24dd0974c21a847127184",
}
```
