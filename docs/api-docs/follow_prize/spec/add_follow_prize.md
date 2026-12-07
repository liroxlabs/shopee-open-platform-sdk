# v2.follow_prize.add_follow_prize

method: POST  path: /api/v2/follow_prize/add_follow_prize

## Request Parameters

- follow_prize_name (string) REQUIRED
  sample: shop_follow_prize_one
  desc: <p>The name of the follow prize,The follow prize name length max limit is 20.<br /></p>
- start_time (timestamp) REQUIRED
  sample: 1621844677
  desc: <p>The timing from when the follow prize is valid,the start time later than the current time.If the start time and end time passed in by the seller ov
- end_time (timestamp) REQUIRED
  sample: 1621944677
  desc: <p>The timing until when the follow prize is still valid,the end time must be greater than the start time by at least 1 day and end time cannot exceed
- usage_quantity (int32) REQUIRED
  sample: 2000
  desc: <p>Please enter a value between 1 and 200000.</p>
- min_spend (float) REQUIRED
  sample: 200.0
  desc: <p>The minimum spend required for using this follow prize.<br /></p>
- reward_type (int32) REQUIRED
  sample: 1
  desc: <p>The reward type of the follow prize.The available values are:1:discount---fix amount,2:discount---by percentage,3:coin cash back.<br /></p>
- discount_amount (float) REQUIRED
  sample: 50.0
  desc: <p>The discount amount set for this particular follow prize.Only fill in when you are creating a fix amount follow prize.<br /></p>
- percentage (int32) REQUIRED
  sample: 2
  desc: <p>The discount percentage set for this particular follow prize. Only fill in when you are creating a discount percentage follow prize or coins cashba
- max_price (float) REQUIRED
  sample: 300.0
  desc: <p>The max amount of discount/value a user can enjoy by using this particular follow prize. It is required to fill in when you are creating a discount

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): <p>Detailed informations you are querying.<br /></p>
  campagin_id (int32): <p>The unique identifier for the created follow prize.<br /></p>
request_id (string): <p>The identifier of the API request for error tracking.<br /></p>

## Response Sample

```json
{
    "response":{
        "campagin_id":2365452
    },
    "error":"",
    "request_id": "70ef2c3c6e461cd4258f9962409634d5",
    "message":""
}
```
