# v2.product.unlist_item

method: POST  path: /api/v2/product/unlist_item

## Request Parameters

- item_list (object[]) REQUIRED
  desc: Length should be between 1 to 50.
    - item_id (int64) REQUIRED
      sample: 2300069665
      desc: Shopee's unique identifier for an item
    - unlist (boolean) REQUIRED
      sample: true
      desc: Unlist or not

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier of the API request for error tracking.
response (object): 
  failure_list (object[]): 
    item_id (int64): Failed item id
    failed_reason (string): Failed reason
  success_list (object[]): 
    item_id (int64): Success item id
    unlist (boolean): Whether the item is unlisted

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "43133476d40c400897cc8c159a214034",
    "response": {
        "failure_list": [
            {
                "item_id": 2300069665,
                "failed_reason": "Can't unlist item when item is under promotion"
            }
        ],
        "success_list": [
            {
                "item_id": 2400143710,
                "unlist": false
            }
        ]
    }
}
```
