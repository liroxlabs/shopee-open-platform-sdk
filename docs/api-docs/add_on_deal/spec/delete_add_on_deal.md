# v2.add_on_deal.delete_add_on_deal

method: POST  path: /api/v2/add_on_deal/delete_add_on_deal

## Request Parameters

- add_on_deal_id (int) REQUIRED limits=>=1
  sample: 11223123
  desc: Shopee's unique identifier for an add on deal activity.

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
    "request_id": "1d3223101a7841faadc7f29f903420f9",
    "response": {
        "add_on_deal_id": 11223123
    },
    "error": ""
}
```
