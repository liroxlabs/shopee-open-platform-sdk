# v2.top_picks.add_top_picks

method: POST  path: /api/v2/top_picks/add_top_picks

## Request Parameters

- name (string) REQUIRED
  sample: test create4
- item_id_list (int64[]) REQUIRED
  sample: [2200040632,3000043257,2800026288,3600031776]
- is_activated (boolean) REQUIRED
  sample: false

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  collection_list (object[]): The top picks list in this shop.
    is_activated (boolean): whether collection is activated.
    item_list (object[]): The items of top picks
      item_name (string): The name of item.
      item_id (int32): The id of item.
      current_price (float): The price before tax of item.
      inflated_price_of_current_price (float): The price after tax of item.
      sales (int32): The sales of item.
    top_picks_id (int32): Collection id.
    name (string): The title of top picks.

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
                "inflated_price_of_current_price": "3000.00",
                "sales": 0
            }],
            "top_picks_id": 62,
            "name": "test1234"
        }]
    }
}
```
