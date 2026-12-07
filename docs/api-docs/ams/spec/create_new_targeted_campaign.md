# v2.ams.create_new_targeted_campaign

method: POST  path: /api/v2/ams/create_new_targeted_campaign

## Request Parameters

- campaign_name (string) REQUIRED
  sample: CAMPAIGN_NAME
  desc: <p>The name of the current campaign.</p>
- period_start_time (timestamp) REQUIRED
  sample: 1735660800
  desc: <p>The period start time of campaign, in seconds.</p>
- period_end_time (timestamp) REQUIRED
  sample: 32503651199
  desc: <p>The period end time of campaign, in seconds.</p><p>Can set&nbsp;32503651199 (2999-12-31 23:59:59) represent of no limit.</p>
- is_set_budget (boolean) REQUIRED
  sample: true
  desc: <p>Budget allocation toggle for the current campaign.</p><p><br /></p><p>Note: TH not supported</p>
- budget (float) REQUIRED
  sample: 500000.0
  desc: <p>Budget value set for the current campaign.</p><p><br /></p><p>Note: TH not supported</p>
- seller_message (string) REQUIRED
  sample: Hello, pleasant cooperation.
  desc: <p>The message displayed to affiliates.</p>
- item_list (object[]) REQUIRED
  desc: <p>The&nbsp;list of items associated with the current campaign.</p>
    - item_id (int64) REQUIRED
      sample: 101
      desc: <p>Item ID.</p>
    - rate (float) REQUIRED
      sample: 1.1
      desc: <p>Commission rate of current item, 1.1 means 1.1%, support two decimal places.</p>
- affiliate_list (object[]) REQUIRED
  desc: <p>The&nbsp;list of affiliates associated with the current campaign.</p>
    - affiliate_id (int64) REQUIRED
      sample: 11301234567
      desc: <p>The unique key for affiliate.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Successful elements will not be returned.&nbsp;</p><p>If error and message are not empty, it means that all settings 
  campaign_id (int64): <p>The unique key for campaign.</p>
  fail_item_list (object[]): <p>Failed Item List.</p>
    item_id (int64): <p>Item ID.</p>
    fail_error (string): <p>Fail error.</p>
    fail_message (string): <p>Fail message.</p>
  fail_affiliate_list (object[]): <p>Fail Affiliate List.</p>
    affiliate_id (int64): <p>Affiliate ID.</p>
    fail_error (string): <p>Fail error.</p>
    fail_message (string): <p>Fail message.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"campaign_id": 101,
		"fail_item_list": [],
		"fail_affiliate_list": []
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/ams/create_new_targeted_campaign?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"affiliate_list\": [
      {
         \"affiliate_id\": 11301234567
      }
   ],
   \"budget\": 500000,
   \"campaign_name\": \"CAMPAIGN_NAME\",
   \"is_set_budget\": true,
   \"item_list\": [
      {
         \"item_id\": 101,
         \"rate\": 1.1
      }
   ],
   \"period_end_time\": 32503651199,
   \"period_start_time\": 1735660800,
   \"seller_message\": \"Hello, pleasant cooperation.\"
}")
.asString();
```
