# v2.global_product.update_stock

method: POST  path: /api/v2/global_product/update_stock

## Request Parameters

- global_item_id (int64) REQUIRED
  sample: 2700143060
  desc: ID of global item.
- stock_list (object[]) REQUIRED
  desc: Stock setting for global model. Limit is [1,50].
    - global_model_id (int64) REQUIRED
      sample: 123413
      desc: ID of global model.
    - seller_stock (object[]) REQUIRED
        - location_id (string) REQUIRED
          sample: CNZ
          desc: <p>location_id of stock, if the merchant has 3PF shop, the location_id cannot be empty, can use the&nbsp;<a href="https://open.shopee.com/documents/v2
        - stock (int32) REQUIRED
          sample: 100
          desc: <p>stock</p>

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
