# v2.account_health.get_penalty_point_history

method: GET  path: /api/v2/account_health/get_penalty_point_history

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- violation_type (int64) REQUIRED
  sample: 5
  desc: <p>Applicable values:&nbsp;</p><p>5: High Late Shipment Rate</p><p>6: High Non-fulfilment Rate</p><p>7: High number of non-fulfilled orders</p><p>8: H

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  penalty_point_list (object[]): <p>The penalty point records generated in the current quarter.<br /></p>
    issue_time (timestamp): <p>The time when penalty points are issued.</p>
    latest_point_num (int32): <p>The latest penalty points issued under current penalty point record.&nbsp;</p><p><br /></p><p>If seller raised appeal
    original_point_num (int32): <p>The original penalty points&nbsp;issued under current penalty point record.</p><p><br /></p><p>If seller raised appea
    reference_id (int64): <p>Reference ID for this penalty point record.</p>
    violation_type (int32): <p>Applicable values:&nbsp;</p><p>5: High Late Shipment Rate</p><p>6: High Non-fulfilment Rate</p><p>7: High number of n
  total_count (int32): <p>Total number of penalty point records.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f32548a9975af4ea6b51bd3c01:01000278f354dc17:00000049413a0a7b",
    "response": {
        "penalty_point_list": [
            {
                "issue_time": 1728634527,
                "latest_point_num": 1,
                "original_point_num": 1,
                "reference_id": 764883879797459160,
                "violation_type": 12
            },
            {
                "issue_time": 1728633960,
                "latest_point_num": 1,
                "original_point_num": 1,
                "reference_id": 764881498321979246,
                "violation_type": 3064
            },
            {
                "issue_time": 1728633764,
                "latest_point_num": 1,
                "original_point_num": 1,
                "reference_id": 764880677236639231,
                "violation_type": 13
            },
            {
                "issue_time": 1728552596,
                "latest_point_num": 1,
                "original_point_num": 1,
                "reference_id": 764540236400165696,
                "violation_type": 3072
            },
            {
                "issue_time": 1728552398,
                "latest_point_num": 1,
                "original_point_num": 1,
                "reference_id": 764539404640322244,
                "violation_type": 23
            },
            {
                "issue_time": 1728552246,
                "latest_point_num": 3,
                "original_point_num": 3,
                "reference_id": 764538765474529390,
                "violation_type": 13
            },
            {
                "issue_time": 1728489600,
                "latest_point_num": 1,
                "original_point_num": 1,
                "reference_id": 17286145180003722,
                "violation_type": 24
            },
            {
                "issue_time": 1728489600,
                "latest_point_num": 1,
                "original_point_num": 1,
                "reference_id": 17286145690002512,
                "violation_type": 24
            }
        ],
        "total_count": 8
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/account_health/get_penalty_point_history?access_token=access_token&page_no=1&page_size=10&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp&violation_type=5")
.asString();
```
