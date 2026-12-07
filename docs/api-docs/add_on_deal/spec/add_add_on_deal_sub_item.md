# v2.add_on_deal.add_add_on_deal_sub_item

method: POST  path: /api/v2/add_on_deal/add_add_on_deal_sub_item

## Request Parameters

- add_on_deal_id (int) REQUIRED limits=<1
  sample: 1
  desc: Shopee's unique identifier for add on deal activity.
- sub_item_list (object[]) REQUIRED
  desc: The sub items added in this add on deal promotion.
    - item_id (int) REQUIRED
      sample: 3800024281
      desc: Shopee's unique identifier for an item.
    - model_id (int) REQUIRED
      sample: 2741736
      desc: Shopee's unique identifier for a model.
    - status (int) REQUIRED
      sample: 1
      desc: The status of add on deal item：enable = 1；disable =2
    - sub_item_input_price (float) REQUIRED
      sample: 159293.0
      desc: Add-on discount price before tax
    - sub_item_limit (int) REQUIRED
      sample: 10
      desc: The purchase limit of sub item.

## Response Parameters

error (string): Error code
message (string): The description of error code
request_id (string): The identifier of the API request for error tracking
response (object): 
  sub_item_list (object[]): The sub items added in this add on deal promotion.
    item_id (int): Shopee's unique identifier for an item.
    status (int): The status of add on deal item：enable = 1；disable =2
    model_id (int): Shopee's unique identifier for a model.
    fail_error (string): 
    fail_message (string): 
  add_on_deal_id (int): Shopee's unique identifier for add on deal activity.

## Response Sample

```json
{
    "message": "",
    "request_id": "976dbd715c1347bc84ec47fb5e5e5dc8",
    "response": {
        "add_on_deal_id": 20141,
        "sub_item_list": [
            {
                "item_id": 3800024281,
                "model_id": 2741736,
                "fail_message": "Unkown error key ADD_ON_DEAL_PURCHASE_LIMIT_OVER",
                "fail_error": "error_unknown"
            },
            {
                "item_id": 3800024381,
                "model_id": 2741743,
                "fail_message": "Unkown error key ADD_ON_DEAL_PURCHASE_LIMIT_OVER",
                "fail_error": "error_unknown"
            }
        ]
    },
    "error": ""
}
```
