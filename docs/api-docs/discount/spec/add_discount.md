# v2.discount.add_discount

method: POST  path: /api/v2/discount/add_discount

## Request Parameters

- discount_name (string) REQUIRED
  sample: test-create
  desc: Title of the discount.
- start_time (timestamp) REQUIRED
  sample: 1624864213
  desc: The time when discount activity start.The start time must be 1 hour later than current time.
- end_time (timestamp) REQUIRED
  sample: 1625382613
  desc: <p>The time when discount activity end.The end time must be 1 hour later than start time,and the discount period must be less than 180 days.</p>

## Response Parameters

message (string): The description of error code
error (string): Error code
request_id (string): The identifier of the API request for error tracking
response (object): 
  discount_id (int): Shopee's unique identifier for a discount activity.

## Response Sample

```json
{
    "message": "",
    "request_id": "b4db3f9ee101ceb355448dae39dac0be",
    "response": {
        "discount_id": 665123666665499
    },
    "error": ""
}
```
