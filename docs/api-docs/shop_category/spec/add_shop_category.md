# v2.shop_category.add_shop_category

method: POST  path: /api/v2/shop_category/add_shop_category

## Request Parameters

- name (string) REQUIRED
  sample: OA_V2_1
  desc: ShopCategory's name.
- sort_weight (int) REQUIRED
  sample: 21
  desc: ShopCategory's sort weight. The maximum number should be 2147483546.

## Response Parameters

request_id (string): The identifier of the API request for error tracking
error (string): The name of the error raised in the request. The error will be empty if the request succeeds.
message (string): The detailed description of the error. The message will be empty if the request succeeds.
response (object): 
  shop_category_id (int): ShopCategory's unique identifier.

## Response Sample

```json
{
  "message": "",
  "error": "",
  "response": {
    "shop_category_id": 29333
  },
  "request_id": "7f22f503112102b848045323686d6b6b"
}
```
