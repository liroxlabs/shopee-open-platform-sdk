# v2.shop_category.add_item_list

method: POST  path: /api/v2/shop_category/add_item_list

## Request Parameters

- shop_category_id (int) REQUIRED
  sample: 29333
  desc: ShopCategory's unique identifier.
- item_list (int[]) REQUIRED
  sample: [100908152,100908153,100908154,100908155]
  desc: Shopee's unique identifiers list for an item. Max. 100 items to be deleted per request.

## Response Parameters

request_id (string): The identifier of the API request for error tracking
error (string): 
message (string): 
response (object): 
  invalid_item_id_list (object[]): List of invalid item ids.
    item_id (int): The invalid item id.
    fail_error (string): The reason of the fail.
    fail_message (string): The detailed reason of the failure and the hints of error fixing
  shop_category_id (int): ShopCategory's unique identifier.
  current_count (int): Count of items under this shop category after deletion.

## Response Sample

```json
{
  "message": "",
  "error": "",
  "response": {
    "shop_category_id": 29333,
    "current_count": 4
  },
  "request_id": "443c21064284ea183afc0305de607902"
}
```
