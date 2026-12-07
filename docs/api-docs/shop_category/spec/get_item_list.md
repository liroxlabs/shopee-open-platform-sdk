# v2.shop_category.get_item_list

method: GET  path: /api/v2/shop_category/get_item_list

## Request Parameters

- shop_category_id (int) REQUIRED
  sample: 231232
  desc: ShopCategory's unique identifier.
- page_size (int) REQUIRED
  sample: 20
  desc: Specifies the starting entry of data to return in the current call. Default is 1000. The input range of page_size is [0, 1000]
- page_no (int) REQUIRED
  sample: 4
  desc: If many items are available to retrieve, you may need to call this api multiple times to retrieve all the data. And the default will be 0. page_size*p

## Response Parameters

request_id (string): The identifier of the API request for error tracking
error (string): 
message (string): 
response (object): 
  item_list (int[]): A list of Shopee's unique identifiers for items.
  total_count (int): This is to indicate the whole number of items under the shop category.
  more (boolean): This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to chec

## Response Sample

```json
{
  "message": "",
  "error": "",
  "response": {
    "item_list": [
      100908154,
      100908155
    ],
    "more": false,
    "total_count": 2
  },
  "request_id": "375ae1023f7396e34904fddfaafed901"
}
```

## Request Sample (Java)

```java
{
    "shop_category_id": 231232,
    "page_size": 20,
    "page_no": 4
}
```
