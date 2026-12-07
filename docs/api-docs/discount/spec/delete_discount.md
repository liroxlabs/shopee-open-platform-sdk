# v2.discount.delete_discount

method: POST  path: /api/v2/discount/delete_discount

## Request Parameters

- discount_id (int) REQUIRED
  sample: 665123666665499
  desc: Shopee's unique identifier for a discount activity.

## Response Parameters

message (string): Indicate error details if hit error. Empty if no error happened.
error (string): Indicate error type if hit error. Empty if no error happened.
response (object): 
  discount_id (int): Shopee's unique identifier for a discount activity.
  modify_time (timestamp): The time when discount has been deleted.
request_id (string): The identifier of the API request for error tracking.

## Response Sample

```json
{
  "message": "",
  "error": "",
  "response": {
    "discount_id": 665123666665499,
    "modify_time": 1610434295
  },
  "request_id": "c8922409fe9c41103daf2200ee92a2ca"
}
```
