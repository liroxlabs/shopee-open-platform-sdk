# v2.global_product.delete_global_model

method: POST  path: /api/v2/global_product/delete_global_model

## Request Parameters

- global_item_id (int) REQUIRED
  sample: 2600141541
  desc: Shopee's unique identifier for an global item.
- global_model_id (int) REQUIRED
  sample: 10000548194
  desc: Shopee's unique identifier for an global model.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning massage.
request_id (string): The identifier of the API request for error tracking.
response (object): 
  global_model_id (int): Global model id.
  failures (object[]): 
    shop_id (int): Failed shop id.
    item_id (int): Failed item id.
    model_id (int): Failed model id.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "23da5a97cbd24548ba2905a41118b3e5",
    "response": {
        "global_model_id": 2000278746,
        "failures": []
    }
}
```
