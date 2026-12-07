# v2.product.get_item_extra_info

method: GET  path: /api/v2/product/get_item_extra_info

## Request Parameters

- item_id_list (int64[]) REQUIRED limits=[0,50]
  sample: [34001,34002]
  desc: item_id list, limit [0,50]

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Indicate waring details if hit error. Empty if no waring happened.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  item_list (object[]): extra info of item list.
    item_id (int64): Shopee's unique identifier for an item.
    sale (int32): The sales volume of item.
    views (int32): The page view of item.
    likes (int32): The collection number of item.
    rating_star (float): The rating star scores of this item.
    comment_count (int32): Count of comments for the item.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "175d7db49b4245e68cc0e43df07f721c",
    "response": {
        "item_list": [
            {
                "item_id": 2500139861,
                "sale": 1,
                "views": 2,
                "likes": 3,
                "rating_star": 4,
                "comment_count": 5
            },
            {
                "item_id": 2400140868,
                "sale": 0,
                "views": 0,
                "likes": 0,
                "rating_star": 0,
                "comment_count": 0
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_item_extra_info?sign=sign&shop_id=shop_id&item_id_list=34001,34002&partner_id=partner_id&access_token=access_token&timestamp=timestamp")
.asString();
```
