# v2.discount.delete_discount_item

method: POST  path: /api/v2/discount/delete_discount_item

## Request Parameters

- discount_id (int) REQUIRED
  sample: 665123666665499
  desc: Shopee's unique identifier for a discount activity.
- item_id (int) REQUIRED
  sample: 1776783
  desc: Shopee's unique identifier for an item.
- model_id (int) REQUIRED
  sample: 1467683
  desc: Shopee's unique identifier for a variation of an item. If there is no variation of this item, you don't need to input this param. Dafault is 0.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking
response (object): Detail informations you are querying.
  discount_id (int): Shopee's unique identifier for a discount activity.
  error_list (object[]): Detail informations about error.
    item_id (int): Shopee's unique identifier for an item.
    model_id (int): Shopee's unique identifier for a variation of an item.
    fail_message (string): Indicate error details if one element hit error.
    fail_error (string): Indicate error type if one element hit error.

## Response Sample

```json
{
    "message": "",
    "request_id": "9b0bbba0757f9fee6eacbf8a48486398",
    "response": {
        "discount_id": 665123666665499,
        "error_list": []
    },
    "error": ""
}
```
