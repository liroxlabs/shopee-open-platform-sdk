# v2.follow_prize.update_follow_prize

method: POST  path: /api/v2/follow_prize/update_follow_prize

## Request Parameters

- follow_prize_name (string) REQUIRED
  sample: shop_follow_prize
  desc: <p>The name of the follow prize,The follow prize name length max limit is 20.<br /></p>
- campaign_id (int32) REQUIRED
  sample: 123344
  desc: <p>The unique identifier for the created follow prize.<br /></p>
- start_time (timestamp) REQUIRED
  sample: 1655341211
  desc: <p>The timing from when the follow prize is valid,the start time later than the current time.If the start time and end time passed in by the seller ov
- end_time (timestamp) REQUIRED
  sample: 1657760411
  desc: <p>The timing until when the follow prize is still valid,the end time must be greater than the start time by at least 1 day and end time cannot exceed
- usage_quantity (int32) REQUIRED
  sample: 2000
  desc: <p>Please enter a value between 1 and 200000.</p>
- min_spend (float) REQUIRED
  desc: <p>The minimum spend required for using this follow prize.<br /></p>

## Response Parameters

response (object): <p>Detailed informations you are querying.<br /></p>
  campagin_id (int32): <p>The unique identifier for the created follow prize.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier of the API request for error tracking.<br /></p>

## Response Sample

```json

{
    "response": {
        "campaign_id": 123344
    },
    "request_id": "bf3197ba056a884119dd8aea3d89dcb5",
    "error": "",
    "message": ""
}
```
