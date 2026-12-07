# v2.add_on_deal.add_add_on_deal

method: POST  path: /api/v2/add_on_deal/add_add_on_deal

## Request Parameters

- add_on_deal_name (string) REQUIRED limits=length [1,25]
  sample: add on deal name test
  desc: Title of the add on deal
- start_time (int) REQUIRED
  sample: 1624864213
  desc: The time when add on deal activity start.
- end_time (int) REQUIRED
  sample: 1625382613
  desc: The time when add on deal activity end
- promotion_type (int) REQUIRED limits=[0,1]
  sample: 0
  desc: The type of add on deal：add on discount =0；gift with mini spend=1
- purchase_min_spend (float) REQUIRED
  sample: 11.1
  desc: The minimum purchase amount that needs to be met to buy the gift with min.Spend
- per_gift_num (int) REQUIRED limits=[1,50]
  sample: 11
  desc: Number of gifts that buyers can get
- promotion_purchase_limit (int) REQUIRED limits=[1,100]
  sample: 12
  desc: promotion_purchase_limit

## Response Parameters

error (string): Error code
message (string): The description of error code
request_id (string): The identifier of the API request for error tracking
response (object): 
  add_on_deal_id (int): Shopee's unique identifier for an add on deal activity.

## Response Sample

```json
{
    "message": "",
    "request_id": "c4fbe50a634200235c10a2b3e95ae99a",
    "response": {
        "add_on_deal_id": 20142
    },
    "error": ""
}
```
