# v2.add_on_deal.update_add_on_deal_sub_item

method: POST  path: /api/v2/add_on_deal/update_add_on_deal_sub_item

## Request Parameters

- add_on_deal_id (int) REQUIRED limits=<1
  sample: 12069
  desc: Shopee's unique identifier for add on deal activity.
- sub_item_list (object[]) REQUIRED
  desc: The sub items added in this add on deal promotion.
    - item_id (int) REQUIRED
      sample: 100760424
      desc: Shopee's unique identifier for an item.
    - model_id (int) REQUIRED
      sample: 20760424
      desc: Shopee's unique identifier for a model.
    - status (int) REQUIRED
      sample: 1
      desc: The status of add on deal item：enable = 1；disable =2
    - sub_item_input_price (float) REQUIRED
      sample: 390.0
      desc: Add-on discount price before tax
    - sub_item_limit (int) REQUIRED
      sample: 12
      desc: The purchase limit of sub item.The purchase limit of each sub item. Only the add on discount can be set and the default limit of gift with mini.spend 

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
    sub_item_input_price (float): The discounted price of sub item
    sub_item_limit (int): The purchase limit of sub item.The purchase limit of each sub item. Only the add on discount can be set and the default 
add_on_deal_id (int): Shopee's unique identifier for add on deal activity.

## Response Sample

```json
{
    "message": "",
    "request_id": "0ec1535f87985a5e96a329fc7b51caf9",
    "response": {
        "add_on_deal_id": 12069,
        "sub_item_list": [
            {
                "status": 1,
                "item_id": 100760424,
                "sub_item_limit": 12,
                "sub_item_input_price": 390
            }
        ]
    },
    "error": ""
}
```
