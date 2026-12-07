# v2.follow_prize.get_follow_prize_detail

method: GET  path: /api/v2/follow_prize/get_follow_prize_detail

## Request Parameters

- campaign_id (int32) REQUIRED
  sample: 1551
  desc: <p>The unique identifier for the created follow prize.<br /></p>

## Response Parameters

response (object): <p>Detailed informations you are querying.<br /></p>
  campaign_status (string): <p>The status of follow prize,the campagin status have upcoming/ongoing/expired.<br /></p>
  campaign_id (int32): <p>The unique identifier for the created follow prize.<br /></p>
  usage_quantity (int32): <p>Please enter a value between 1 and 200000.<br /></p>
  start_time (timestamp): <p>The timing from when the follow prize is valid,the start time later than the current time.If the start time and end t
  end_time (timestamp): <p>The timing until when the follow prize is still valid,the end time must be greater than the start time by at least 1 
  min_spend (int32): <p>The minimum spend required for using this follow prize.<br /></p>
  reward_type (int32): <p>The reward type of the follow prize.The available values are:1:discount---fix amount,2:discount---by percentage,3:coi
  follow_prize_name (string): <p>The name of the follow prize,The follow prize name length max limit is 20.<br /></p>
  discount_amount (int32): <p>The discount amount set for this particular follow prize.Only fill in when you are creating a fix amount follow prize
  percentage (int32): <p>The discount percentage set for this particular follow prize. Only fill in when you are creating a discount percentag
  max_price (int32): <p>The max amount of discount/value a user can enjoy by using this particular follow prize. Only fill in when you are cr
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier of the API request for error tracking.<br /></p>

## Response Sample

```json
{
    "response": {
        "campaign_status": "ongoing",
        "campaign_id": 1551,
        "usage_quantity": 100,
        "start_time": 1655891400,
        "end_time": 1656581220,
        "min_spend": 100,
        "reward_type": 3,
        "follow_prize_name": "follow prize01",
        "percentage": 1,
        "max_price": 20
    },
    "request_id": "4f0cdb3819658dfb1809a7c39bb785d1",
    "error": "",
    "message": ""
}
```

## Request Sample (Java)

```java
{
    "campaign_id": 1551
}
```
