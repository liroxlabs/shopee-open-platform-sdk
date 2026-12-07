# v2.add_on_deal.get_add_on_deal_main_item

method: GET  path: /api/v2/add_on_deal/get_add_on_deal_main_item

## Request Parameters

- add_on_deal_id (int) REQUIRED
  sample: 12069
  desc: Shopee's unique identifier for add on deal activity.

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
    "request_id": "1d62706c18d2b40692cc41976a27e01e",
    "response": {
        "main_item_list": [
            {
                "status": 1,
                "item_id": 100862623
            }
        ],
        "add_on_deal_id": 12069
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
