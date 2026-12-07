# v2.shop_category.delete_shop_category

method: POST  path: /api/v2/shop_category/delete_shop_category

## Request Parameters

- shop_category_id (int) REQUIRED
  sample: 9209570
  desc: ShopCategory's unique identifier.

## Response Parameters

request_id (string): The identifier of the API request for error tracking
error (string): The name of the error raised in the request. The error will be empty if the request succeeds.
message (string): The detailed description of the error. The message will be empty if the request succeeds.
response (object): 
  shop_category_id (int): ShopCategory's unique identifier.
  msg (string): The return message of the operation result

## Response Sample

```json
{
  "message": "",
  "error": "",
  "response": {
    "shop_category_id": 9209570
  },
  "request_id": "7d5a89985a362f381d82e6499454ac6f"
}
```
