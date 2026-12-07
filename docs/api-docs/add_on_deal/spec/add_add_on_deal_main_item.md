# v2.add_on_deal.add_add_on_deal_main_item

method: POST  path: /api/v2/add_on_deal/add_add_on_deal_main_item

## Request Parameters

- add_on_deal_id (int) REQUIRED
  sample: 20141
  desc: Shopee's unique identifier for add on deal activity.
- main_item_list (object[]) REQUIRED
  desc: The main items added in this add on deal promotion.
    - item_id (int) REQUIRED
      sample: 38001406131
      desc: Shopee's unique identifier for an item.
    - status (int) REQUIRED limits=[1,2]
      sample: 1
      desc: The status of add on deal item：enable = 1；disable =2

## Response Parameters

error (string): Error code
message (string): The description of error code
request_id (string): The identifier of the API request for error tracking
response (object): 
  main_item_list (object[]): The main items added in this add on deal promotion.
    item_id (int): Shopee's unique identifier for an item.
    status (int): The status of add on deal item：enable = 1；disable =2
  add_on_deal_id (int): Shopee's unique identifier for add on deal activity.

## Response Sample

```json
{
    "message": "",
    "request_id": "cddfba8d635d609e93a55b0a6c9cf8d1",
    "response": {
        "main_item_list": [
            {
                "item_id": 38001406131,
                "status": 1
            }
        ],
        "add_on_deal_id": 20141
    },
    "error": ""
}
```
