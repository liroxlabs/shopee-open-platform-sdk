# v2.shop_flash_sale.update_shop_flash_sale_items

method: POST  path: /api/v2/shop_flash_sale/update_shop_flash_sale_items

## Request Parameters

- flash_sale_id (int64) REQUIRED
- items (object[]) REQUIRED
    - item_id (int64) REQUIRED
    - purchase_limit (int32) REQUIRED
      desc: <p>min=0, 0 means no limit</p><p><br /></p><p>if the item is in enabled status or the item has models in enabled status, you can't set this field</p>
    - models (object[]) REQUIRED
      desc: <p>If the item has variation, this param is necessary, otherwise please don't use this field</p>
        - model_id (int64) REQUIRED
          desc: <p>If the item has variation, this param is necessary.</p>
        - status (int32) REQUIRED
          desc: <p>you can use this field to set the status of model</p><p><br /></p><p>0: disable<br /></p><p>1: enable</p>
        - input_promo_price (float) REQUIRED
          desc: <p>promotion price without tax</p><p><br /></p><p>if the model is enabled(status&nbsp; = 1) now, you can't set this field, you can only disable the mo
        - stock (int32) REQUIRED
          desc: <p>min=1, Campaign Stock, Campaign stock can only be reserved from either Shopee stock or Seller stock<br /></p><p><br /></p><p>if the model is enable
    - item_status (int32) REQUIRED
      desc: <p>The status of the item. If the item has no variation, this param is necessary, otherwise don't use this field</p><p><br /></p><p>you can use this f
    - item_input_promo_price (float) REQUIRED
      desc: <p>The promotion price of the item. If the item has no variation, you can use this field to update the promotion price of the item, otherwise don't us
    - item_stock (int32) REQUIRED
      desc: <p>min=1, The campaign stock of the item. If the item has no variation, you can use this field to update the campaign stock of the item, otherwise don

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
    unqualified_conditions (object[]): <p>if the model doesn't meet a criteria, will show the detail in this field<br /></p>
      unqualified_code (int32): 
      unqualified_msg (string): 

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "00f747c0ed91a2504a4e4d96e70ecf41",
    "response": {
        "failed_items": [
            {
                "err_code": 1400101718,
                "err_msg": "This item cannot be added as it does not meet the criteria required. Please check the Product Criteria.",
                "item_id": 3744624265,
                "model_id": 438069051,
                "unqualified_conditions": [
                    {
                        "unqualified_code": 10009,
                        "unqualified_msg": "Not meet the Promotion Price criteria"
                    }
                ]
            }
        ]
    }
}
```
