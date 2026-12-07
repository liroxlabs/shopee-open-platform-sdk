# v2.add_on_deal.get_add_on_deal

method: GET  path: /api/v2/add_on_deal/get_add_on_deal

## Request Parameters

- add_on_deal_id (int) REQUIRED
  sample: 12069
  desc: Shopee's unique identifier for an add on deal activity.

## Response Parameters

error (string): Error code
message (string): The description of error code
request_id (string): The identifier of the API request for error tracking
response (object): 
  start_time (int): The time when add on deal activity start.
  end_time (int): The time when add on deal activity end
  promotion_type (int): The type of add on deal：add on discount =0；gift with mini spend=1
  purchase_min_spend (float): The minimum purchase amount that needs to be met to buy the gift with min.Spend
  add_on_deal_id (int): Shopee's unique identifier for an add on deal activity.
  per_gift_num (int): Number of gifts that buyers can get
  sub_item_priority (int[]): The order of the sub item
  promotion_purchase_limit (int): Max. number of add-on products that a customer can purchase per order.
  add_on_deal_name (string): Title of the add on deal
  source (int): 

## Response Sample

```json
{
    "message": "",
    "request_id": "c1712c064039dfea0eefe73c7f8cc26d",
    "response": {
        "start_time": 1656601200,
        "purchase_min_spend": 0,
        "source": 1,
        "add_on_deal_id": 12069,
        "promotion_purchase_limit": 100,
        "end_time": 1656604800,
        "add_on_deal_name": "add on deal test",
        "per_gift_num": 0,
        "promotion_type": 0,
        "sub_item_priority": []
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
