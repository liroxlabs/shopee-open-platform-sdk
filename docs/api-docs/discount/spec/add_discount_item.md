# v2.discount.add_discount_item

method: POST  path: /api/v2/discount/add_discount_item

## Request Parameters

- discount_id (int64) REQUIRED
  sample: 665123666665499
  desc: Shopee's unique identifier for a discount activity.
- item_list (object[]) REQUIRED
  desc: The items added in this discount promotion.
    - item_id (int64) REQUIRED
      sample: 1776783
      desc: Shopee's unique identifier for an item.
    - item_promotion_price (float) REQUIRED
      sample: 11.0
      desc: The discount price of the item. If the item has no variation, this param is necessary.
    - item_promotion_stock (int32) REQUIRED
      sample: 22
      desc: The reserved stock of the item.
    - model_list (object[]) REQUIRED
      desc: The models which belongs to this item.
        - model_id (int64) REQUIRED
          sample: 1776782
          desc: Shopee's unique identifier for a variation of an item. If there is no variation of this item, you don't need to input this param. Dafault is 0.
        - model_promotion_price (float) REQUIRED
          sample: 11.0
          desc: The discount price of the item.
        - model_promotion_stock (int32) REQUIRED
          sample: 22
          desc: <p>The reserved stock of the model, default is no limit, and can not update. To edit the promotion stock, you need to delete the exist discount and re
    - purchase_limit (int32) REQUIRED
      sample: 2
      desc: The max number of this product in the promotion price. If it's No Limit, please input the 0 for this request data.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking
response (object): Detail informations you are querying.
  discount_id (int64): Shopee's unique identifier for a discount activity.
  count (int32): The number of items that add successfully.
  error_list (object[]): Indicate error details.
    item_id (int64): Shopee's unique identifier for an item.
    model_id (int64): Shopee's unique identifier for a variation of an item. If there is no variation of this item, you don't need to input th
    fail_message (string): Indicate error details if one element hit error.
    fail_error (string): Indicate error type if one element hit error.

## Response Sample

```json
{
    "message": "",
    "request_id": "22d9fd4dc703186b25a1f54d83bd535e",
    "response": {
        "discount_id": 665123666665499,
        "count": 2,
        "error_list": [],
        "warning": ""
    },
    "error": ""
}
```
