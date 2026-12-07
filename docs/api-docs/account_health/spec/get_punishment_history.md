# v2.account_health.get_punishment_history

method: GET  path: /api/v2/account_health/get_punishment_history

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- punishment_status (int32) REQUIRED
  sample: 1
  desc: <p>The status of punishment. Applicable values:&nbsp;</p><p>1: Ongoing</p><p>2: Ended<br /></p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  punishment_list (object[]): <p>The punishment records generated in the current quarter.<br /></p>
    issue_time (timestamp): <p>The time when punishment are issued.<br /></p>
    start_time (timestamp): <p>Start time in the duration of this punishment record.</p>
    end_time (timestamp): <p>End time in the duration of this punishment record.<br /></p>
    punishment_type (int32): <p>Punishment Type of this punishment record. Applicable values:&nbsp;</p><p>103: Listings not displayed in category bro
    reason (int32): <p>Reason of this punishment record. Applicable values:&nbsp;</p><p>1: Tier 1</p><p>2: Tier 2</p><p>3: Tier 3</p><p>4: T
    reference_id (int64): <p>Reference ID for this punishment record.<br /></p>
    listing_limit (int32): <p>Return the specific value of listing limit when punishment_type is:&nbsp;</p><p>1109: Listing Limit is reduced<br />1
    order_limit (string): <p>Return the specific percentage of order limit when punishment_type is:&nbsp;</p><p>2008: Order Limit</p><p><br /></p>
  total_count (int32): <p>Total number of punishment records.<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f32548e92b41e998f5fdaaa601:0100028f2ced96f3:0000004e400ff9e3",
    "response": {
        "punishment_list": [
            {
                "end_time": 1731053730,
                "issue_time": 1728634530,
                "punishment_type": 1110,
                "reason": 1110,
                "reference_id": 764883890656512286,
                "start_time": 1728634530
            },
            {
                "end_time": 1731053161,
                "issue_time": 1728633961,
                "punishment_type": 602,
                "reason": 3,
                "reference_id": 764881502478534572,
                "start_time": 1728633961
            },
            {
                "end_time": 1731053161,
                "issue_time": 1728633961,
                "punishment_type": 108,
                "reason": 3,
                "reference_id": 764881502478534575,
                "start_time": 1728633961
            },
            {
                "end_time": 1731053161,
                "issue_time": 1728633961,
                "punishment_type": 107,
                "reason": 3,
                "reference_id": 764881502478534574,
                "start_time": 1728633961
            },
            {
                "end_time": 1730971452,
                "issue_time": 1728552252,
                "punishment_type": 1109,
                "reason": 1109,
                "reference_id": 764538790430638657,
                "start_time": 1728552252
            }
        ],
        "total_count": 5
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/account_health/get_punishment_history?access_token=access_token&page_no=1&page_size=10&partner_id=partner_id&punishment_status=1&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
