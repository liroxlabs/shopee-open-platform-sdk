# v2.add_on_deal.update_add_on_deal

method: POST  path: /api/v2/add_on_deal/update_add_on_deal

## Request Parameters

- add_on_deal_id (int) REQUIRED limits=>=1
  sample: 12069
  desc: Shopee's unique identifier for an add on deal activity.
- start_time (int) REQUIRED
  sample: 1656511212
  desc: The time when bundle deal activity start.The start time must be 1 hour than current time.
- end_time (int) REQUIRED
  sample: 1661868012
  desc: The time when bundle deal activity end. The end time must be later than start time.
- purchase_min_spend (float) REQUIRED
  sample: 0.0
  desc: The minimum purchase amount that needs to be met to buy the gift with min.Spend
- per_gift_num (int) REQUIRED
  sample: 0
  desc: Number of gifts that buyers can get
- promotion_purchase_limit (int) REQUIRED
  sample: 100
  desc: Max. number of add-on products that a customer can purchase per order.
- sub_item_priority (int[]) REQUIRED
  sample: [100760424]
  desc: The order of sub item
- add_on_deal_name (string) REQUIRED
  sample: bundle deal test qweass
  desc: Title of the add on deal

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
  promotion_purchase_limit (int): Max. number of add-on products that a customer can purchase per order.
  add_on_deal_name (string): Title of the add on deal

## Response Sample

```json
{
    "message": "",
    "request_id": "a8a6c05ae225bef9e562c7b78a0b2677",
    "response": {
        "start_time": 1656601200,
        "purchase_min_spend": 0,
        "source": 1,
        "add_on_deal_id": 12069,
        "promotion_purchase_limit": 100,
        "end_time": 1656604800,
        "add_on_deal_name": "bundle deal test qweass",
        "per_gift_num": 0,
        "promotion_type": 0,
        "sub_item_priority": [
            100760424
        ]
    },
    "error": ""
}
```
