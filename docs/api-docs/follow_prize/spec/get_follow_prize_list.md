# v2.follow_prize.get_follow_prize_list

method: GET  path: /api/v2/follow_prize/get_follow_prize_list

## Request Parameters

- page_no (int32) REQUIRED limits=>=1&&<=5000
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Default to be 1.<br /></p>
- page_size (int32) REQUIRED limits=<=100
  sample: 100
  desc: <p>Use the 'page_size' filters to control the maximum number of entries to retrieve per page (i.e., per call). Default to be 20 and allowed input is f
- status (string) REQUIRED limits= upcoming、ongoing 、expired 、all 
  sample: upcoming
  desc: <p>The status filter for retrieving follow prize list. Available value: upcoming/ongoing/expired/all.<br /></p>

## Response Parameters

response (object): <p>Detailed informations you are querying.<br /></p>
  more (boolean): <p>This is to indicate whether the comment list is more than one page. If this value is true, you may want to continue t
  follow_prize_list (object): <p>The list of follow prize.<br /></p>
    campaign_id (int32): <p>The unique identifier for the created follow prize.<br /></p>
    campaign_status (string): <p>The status of follow prize,the campagin status have upcoming/ongoing/expired.<br /></p>
    follow_prize_name (string): <p>The name of the follow prize,The follow prize name length max limit is 20.<br /></p>
    start_time (timestamp): <p>The timing from when the follow prize is valid,the start time later than the current time.If the start time and end t
    end_time (timestamp): <p>The timing until when the follow prize is still valid,the end time must be greater than the start time by at least 1 
    usage_quantity (int32): <p>Please enter a value between 1 and 200000.<br /></p>
    claimed (int32): <p>This is to indicate the quantity of voucher claimed.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier of the API request for error tracking.<br /></p>

## Response Sample

```json
{
    "response": {
        "more": false,
        "follow_prize_list": [
            {
                "campaign_id": 27,
                "campaign_status": "upcoming",
                "follow_prize_name": "shop_follow_prize3",
                "start_time": 1655341211,
                "end_time": 1657760411,
                "usage_quantity": 2000,
                "claimed": 0
            }
        ]
    },
    "request_id": "57a48cf80bec43c7891909bd9acaedb6",
    "error": "",
    "message": ""
}
```

## Request Sample (Java)

```java
{
    "page_no": 1,
    "page_size": 100,
    "status": "upcoming"
}
```
