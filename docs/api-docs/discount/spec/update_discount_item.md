# v2.discount.update_discount_item

method: POST  path: /api/v2/discount/update_discount_item

## Request Parameters

- discount_id (int64) REQUIRED
  sample: 1000029745
  desc: Shopee's unique identifier for a discount activity.
- item_list (object[]) REQUIRED
  desc: The items selected to this discount. You can update at most 50 items per call.
    - item_id (int64) REQUIRED
      sample: 1776783
      desc: Shopee's unique identifier for an item.
    - item_promotion_price (float) REQUIRED
      sample: 96.0
      desc: The discount price of the item.
    - model_list (object[]) REQUIRED
      desc: The models selected to this discount.
        - model_id (int64) REQUIRED
          sample: 1776782
          desc: Shopee's unique identifier for a variation of an item. If there is no variation of this item, you don't need to input this param. Dafault is 0.
        - model_promotion_price (float) REQUIRED
          sample: 96.0
          desc: The discount price of the item.
    - purchase_limit (int32) REQUIRED
      sample: 1
      desc: The max number of this product in the promotion price.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Indicate warning message you should take care.
request_id (string): The identifier of the API request for error tracking
response (object): Detail informations you are querying.
  discount_id (int64): Shopee's unique identifier for a discount activity.
  count (int32): The number of items that modify successfully.
  error_list (object[]): Error list of this discount.
    item_id (int64): The items which have something error.
    model_id (int64): The models which have something error.
    fail_message (string): Indicate error details if one element hit error.
    fail_error (string): Indicate error type if one element hit error.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "da6b348a4a5e4162b885ecc73c85297f",
    "warning": "",
    "response": {
        "discount_id": 1000029745,
        "count": 1,
        "error_list": [{
            "item_id": 1776783,
            "model_id": 1776782,
            "fail_message": "time error",
            "fail_error": "discount.error_time"
        }]
    }
}
```
