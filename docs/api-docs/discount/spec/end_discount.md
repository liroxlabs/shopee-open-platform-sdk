# v2.discount.end_discount

method: POST  path: /api/v2/discount/end_discount

## Request Parameters

- discount_id (int) REQUIRED
  sample: 66512366666549900
  desc: Shopee's unique identifier for a discount activity.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier for an API request for error tracking.
response (object): Detail informations you are querying.
  discount_id (int): Shopee's unique identifier for a discount activity.
  modify_time (timestamp): The time to track the modified time.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "47bab8302a3a5f696866eebc3808fc7f",
    "response": {
        "discount_id": 66512366666549900,
        "modify_time": 1656408546
    }
}
```
