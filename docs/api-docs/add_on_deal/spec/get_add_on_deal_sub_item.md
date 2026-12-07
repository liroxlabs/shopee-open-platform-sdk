# v2.add_on_deal.get_add_on_deal_sub_item

method: GET  path: /api/v2/add_on_deal/get_add_on_deal_sub_item

## Request Parameters

- add_on_deal_id (int) REQUIRED
  sample: 12069
  desc: Shopee's unique identifier for add on deal activity.

## Response Parameters

error (string): Error code
message (string): The description of error code
request_id (string): The identifier of the API request for error tracking
response (object): 
  sub_item_list (object[]): The sub items added in this add on deal promotion.
    item_id (int): Shopee's unique identifier for an item.
    status (int): The status of add on deal item：enable = 1；disable =2
    sub_item_limit (int): The purchase limit of each sub item. Only the add on discount can be set and the default limit of gift with mini.spend i
    model_id (int): Shopee's unique identifier for a model.
    price (object): 
      promo_input_price (float): Add-on discount price before tax
      promo_price (float): <p>Add-on discount price after tax<br /></p>
  add_on_deal_id (int): Shopee's unique identifier for add on deal activity.

## Response Sample

```json
{
    "message": "",
    "request_id": "072d25a220636b5f226c592044232885",
    "response": {
        "add_on_deal_id": 12069,
        "sub_item_list": [
            {
                "status": 1,
                "item_id": 100760424,
                "sub_item_limit": 1000000,
                "price": {
                    "promo_input_price": 400,
                    "promo_price": 400
                }
            },
            {
                "status": 2,
                "item_id": 100639503,
                "sub_item_limit": 1000000,
                "price": {
                    "promo_input_price": 700,
                    "promo_price": 700
                }
            }
        ]
    },
    "error": ""
}
```

## Request Sample (Java)

```java
{
    "add_on_deal_id": 12069
}
```
