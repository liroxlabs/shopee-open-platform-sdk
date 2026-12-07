# v2.product.delete_item

method: POST  path: /api/v2/product/delete_item

## Request Parameters

- item_id (int64) REQUIRED
  sample: 34001
  desc: The identity of product item.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Indicate waring details if hit waring. Empty if no waring happened.
request_id (string): The identifier for an API request for error tracking

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "558ce5454c9b461aad47aa5cd8bb1e9f",
}
```
