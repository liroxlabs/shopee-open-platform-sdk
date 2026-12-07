# v2.shop_category.delete_item_list

method: POST  path: /api/v2/shop_category/delete_item_list

## Request Parameters

- shop_category_id (int) REQUIRED
  sample: 29333
  desc: The list of items need to be deleted. To note that the items which can be deleted successfully should be under this category.
- item_list (int[]) REQUIRED
  sample: [100908152,100908153]
  desc: ShopCategory's unique identifier.

## Response Parameters

request_id (string): The identifier of the API request for error tracking
error (string): 
message (string): 
response (object): 
  shop_category_id (int): ShopCategory's unique identifier.
  invalid_item_id (int[]): The list of item ids which are invalid; In other words, the item ids not being under the category.
  current_count (int): count of items under this shop category after deleting

## Response Sample

```json
{
    "request_id": "2bf799cd6f6bb4a1486519c3def3280c",
    "message": "",
    "error": "",
    "response": {
        "shop_category_id": 29333,
        "current_count": 0,
        "invalid_item_id_list": [
            {
                "item_id": 100908152,
                "fail_message": "The item id you provided not exist in category. Please check.",
                "fail_error": "err_not_exist_item"
            },
            {
                "item_id": 100908153,
                "fail_message": "The item id you provided not exist in category. Please check.",
                "fail_error": "err_not_exist_item"
            }
        ]
    }
}
```
