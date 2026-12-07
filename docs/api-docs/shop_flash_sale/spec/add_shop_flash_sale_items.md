# v2.shop_flash_sale.add_shop_flash_sale_items

method: POST  path: /api/v2/shop_flash_sale/add_shop_flash_sale_items

## Request Parameters

- flash_sale_id (int64) REQUIRED
- items (object[]) REQUIRED
    - item_id (int64) REQUIRED
    - purchase_limit (int32) REQUIRED
      desc: <p>min=0, 0 means no limit</p>
    - models (object[]) REQUIRED
      desc: <p>If the item has variation, this param is necessary.</p>
        - model_id (int64) REQUIRED
          desc: <p>If the item has variation, this param is necessary.</p>
        - input_promo_price (float) REQUIRED
          desc: <p>promotion price without tax<br /></p>
        - stock (int32) REQUIRED
          desc: <p>min=1, Campaign Stock, Campaign stock can only be reserved from either Shopee stock or Seller stock<br /></p>
    - item_input_promo_price (float) REQUIRED
      desc: <p>promotion price without tax of the item. If the item has no variation, this param is necessary, otherwise don't use this field<br /></p>
    - item_stock (int32) REQUIRED
      desc: <p>min=1, The campaign stock of the item. If the item has no variation, this param is necessary, otherwise don't use this field</p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): 
  failed_items (object[]): 
    item_id (int64): 
    model_id (int64): <p>If the item has no variation, this field will be empty</p>
    err_code (int32): 
    err_msg (string): <p>the reason why the model cannot be added</p>
    unqualified_conditions (object[]): <p>if model or item doesn't meet a criteria, will show the detail in this field<br /></p>
      unqualified_code (int32): <p>error code for unqualified item</p>
      unqualified_msg (string): <p>error message for unqualified item<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "ac629787de7ed827a9f81f736ee15641",
    "response": {
        "failed_items": [
            {
                "err_code": 1400101726,
                "err_msg": "This item cannot be added as there is insufficient stock.",
                "item_id": 3744623870,
                "model_id": 5414485720
            },
            {
                "err_code": 1400101737,
                "err_msg": "item-model invalid",
                "item_id": 3744623870,
                "model_id": 23456
            }
        ]
    }
}
```
