# v2.top_picks.update_top_picks

method: POST  path: /api/v2/top_picks/update_top_picks

## Request Parameters

- top_picks_id (int32) REQUIRED
  sample: 480
  desc: collection id
- name (string) REQUIRED
  sample: hotsale3
  desc: collection name
- item_id_list (int32[]) REQUIRED
  sample: [13232,1321,11213]
  desc: a list of item id, and we will cover old item_ids by new_item_ids
- is_activated (boolean) REQUIRED
  sample: false
  desc: if true, we will close other collection and open this collection

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  collection_list (object[]): The top picks list in this shop.
    is_activated (boolean): whether is activated
    item_list (object[]): a list of item
      item_name (string): The name of item.
      item_id (int32): The id of item.
      current_price (float): The price before tax of item.
      inflated_price_of_current_price (float): The price after tax of item.
      sales (int32): The sales of item.
    top_picks_id (int32): collection id
    name (string): collection name
request_id (string): The identifier for an API request for error tracking.

## Response Sample

```json
 {
    "request_id": "ce13698485624ddb953e954e17b51229",
    "error": "",
    "message": "",
    "response": {
        "collection_list": [{
            "is_activated": false,
            "item_list": [{
                "item_name": "tools Sep 28 2020 16:57:068",
                "item_id": 3400134771,
                "current_price": "2000.00",
                "inflated_price_of_current_price": "2000.00",
                "sales": 0
            }],
            "top_picks_id": 62,
            "name": "test1234"
        }]
    }
}
```
