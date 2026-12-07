# v2.shop_category.update_shop_category

method: POST  path: /api/v2/shop_category/update_shop_category

## Request Parameters

- shop_category_id (int) REQUIRED
  sample: 29333
  desc: ShopCategory's unique identifier.
- name (string) REQUIRED
  sample: OA_V2_11
  desc: ShopCategory's name.
- sort_weight (int) REQUIRED
  sample: 21
  desc: ShopCategory's sort weight.
- status (string) REQUIRED
  sample: NORMAL
  desc: ShopCategory's status. Applicable values: NORMAL, INACTIVE, DELETED.

## Response Parameters

request_id (string): The identifier of the API request for error tracking
error (string): The name of the error raised in the request. The error will be empty if the request succeeds.
message (string): The detailed description of the error. The message will be empty if the request succeeds.
response (object): 
  shop_category_id (int): This is to indicate whether the shop categories list is more than one page. If this value is true, you may want to conti
  name (string): ShopCategory's name.
  sort_weight (int): ShopCategory's sort weight.
  status (string): ShopCategory's status. Applicable values: NORMAL, INACTIVE, DELETED.

## Response Sample

```json
{
  "message": "",
  "error": "",
  "response": {
    "status": "NORMAL",
    "shop_category_id": 29333,
    "sort_weight": 21,
    "name": "OA_V2_11"
  },
  "request_id": "062afea7ca7c225a7966b5bf97570bc1"
}
```
