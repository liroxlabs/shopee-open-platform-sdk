# v2.discount.update_discount

method: POST  path: /api/v2/discount/update_discount

## Request Parameters

- discount_id (int) REQUIRED
  sample: 661460179119131
  desc: Shopee's unique identifier for a discount activity.
- discount_name (string) REQUIRED
  sample: The discount 111
  desc: Title of the discount.
- end_time (int) REQUIRED
  sample: 1656494739
  desc: The time when discount activity end. The end time must be 1 hour later than start time.
- start_time (int) REQUIRED
  sample: 1656403800
  desc: The time when discount activity start. The new start time must later than original start time.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking
response (object): Detail informations you are querying.
  discount_id (int): Shopee's unique identifier for a discount activity.
  modify_time (timestamp): The time when discount is updated.
message (string): Indicate error details if hit error. Empty if no error happened.

## Response Sample

```json
{
    "message": "",
    "request_id": "47bab8302a3a5f696866eebc3808fc7f",
    "response": {
        "discount_id": 661460179119131,
        "modify_time": 1656408546
    },
    "error": ""
}
```
