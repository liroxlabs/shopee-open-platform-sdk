# v2.shop.update_profile

method: POST  path: /api/v2/shop/update_profile

## Request Parameters

- shop_name (string) REQUIRED
  sample: Shopee 24h Offical Shop
  desc: The new shop name
- shop_logo (string) REQUIRED
  sample: https://cf.shopee.sg/file/8424390be4677b0b3c37ce6499ce261a
  desc: The new shop logo url. Recommend to use images
- description (string) REQUIRED
  sample: Welcome to our shop. All checp prices while good quality
  desc: The new shop description.

## Response Parameters

message (string): Messages about the error and it's cause if there're errors. It will be just return the updated information if there's no
request_id (string): The identifier for an API request for error tracking.
response (string): If update successfully, the information is about shop logo, shop name, shop description.
  shop_logo (string): The Image URL of the shop logo after updated.
  description (string): The content of the shop description after updated.
  shop_name (string): The content of the shop name after updated.
error (string): The error key if there's error.

## Response Sample

```json

{"message":"","request_id":"241cce8492e455f0babeadc939e4b3cb","response":{},"error":""}

```
