# v2.shop_category.get_shop_category_list

method: GET  path: /api/v2/shop_category/get_shop_category_list

## Request Parameters

- page_size (int) REQUIRED
  sample: 100
  desc: Specifies the starting entry of data to return in the current call. The parameter range of page_size should be [1, 2147483647]
- page_no (int) REQUIRED
  sample: 1
  desc: Specifies the total returned data per entry. The parameter range of page_no should be [1, 100]

## Response Parameters

request_id (string): The identifier of the API request for error tracking
error (string): The name of the error raised in the request. The error will be empty if the request succeeds.
message (string): The detailed description of the error. The message will be empty if the request succeeds.
response (object): 
  shop_categorys (object[]): ShopCategory's unique identifier.
    shop_category_id (int): ShopCategory's unique identifier.
    status (int): ShopCategory's status. Applicable values--1: 'NORMAL', 2: 'INACTIVE', 0: 'DELETED'
    name (string): ShopCategory's name.
    sort_weight (int): ShopCategory's sort weight.
  total_count (int): This is to indicate the whole number of  in-shop categories under the shop.
  more (boolean): This is to indicate whether the list is more than one page. If this value is true, you may want to continue to check nex

## Response Sample

```json
{
    "request_id": "26982ef64176bd5730503d0342514f9e",
    "message": "",
    "error": "",
    "response": {
        "shop_categorys": [
            {
                "shop_category_id": 114559550,
                "status": 2,
                "name": "rule-based joandy test",
                "sort_weight": 52,
                "created_by": "Seller | Rule Selection"
            },
            {
                "shop_category_id": 136321997,
                "status": 2,
                "name": "12345",
                "sort_weight": 31,
                "created_by": "Seller | Rule Selection"
            },
            {
                "shop_category_id": 136318379,
                "status": 2,
                "name": "rule",
                "sort_weight": 30,
                "created_by": "Seller | Rule Selection"
            },
            {
                "shop_category_id": 136315463,
                "status": 2,
                "name": "123",
                "sort_weight": 29,
                "created_by": "Seller | Rule Selection"
            },
            {
                "shop_category_id": 134037428,
                "status": 2,
                "name": "test",
                "sort_weight": 27,
                "created_by": "Seller | Rule Selection"
            },
            {
                "shop_category_id": 129856824,
                "status": 2,
                "name": "最近",
                "sort_weight": 25,
                "created_by": "Seller | Manual Selection"
            },
            {
                "shop_category_id": 129739934,
                "status": 2,
                "name": "Dream_test",
                "sort_weight": 24,
                "created_by": "Seller | Manual Selection"
            },
            {
                "shop_category_id": 147916931,
                "status": 2,
                "name": "Pants & Leggings",
                "sort_weight": -1,
                "created_by": "System | Pants & Leggings"
            },
            {
                "shop_category_id": 147916930,
                "status": 2,
                "name": "Shorts",
                "sort_weight": -1,
                "created_by": "System | Shorts"
            },
            {
                "shop_category_id": 147916929,
                "status": 2,
                "name": "Anklets",
                "sort_weight": -1,
                "created_by": "System | Anklets"
            }
        ],
        "more": true,
        "total_count": 45
    }
}
```

## Request Sample (Java)

```java
{
    "page_size": 100,
    "page_no": 1
}
```
