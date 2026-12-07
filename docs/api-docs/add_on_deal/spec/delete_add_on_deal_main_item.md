# v2.add_on_deal.delete_add_on_deal_main_item

method: POST  path: /api/v2/add_on_deal/delete_add_on_deal_main_item

## Request Parameters

- add_on_deal_id (int) REQUIRED
  sample: 12068
  desc: Shopee's unique identifier for add on deal activity.
- main_item_list (int[]) REQUIRED
  sample: [100197906]
  desc: The main items added in this add on deal promotion.

## Response Parameters

error (string): Error code
message (string): The description of error code
request_id (string): The identifier of the API request for error tracking
response (object): 
  main_item_list (int[]): The main items added in this add on deal promotion.
  add_on_deal_id (int): Shopee's unique identifier for add on deal activity.

## Response Sample

```json
{
    "message": "",
    "request_id": "a47b92b0e3f2744d6fb78ee0f8579a26",
    "response": {
        "main_item_list": [
            {
                "item_id": 100197906
            }
        ],
        "add_on_deal_id": 12068
    },
    "error": ""
}
```
