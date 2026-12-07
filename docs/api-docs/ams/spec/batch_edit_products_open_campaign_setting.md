# v2.ams.batch_edit_products_open_campaign_setting

method: POST  path: /api/v2/ams/batch_edit_products_open_campaign_setting

## Request Parameters

- campaign_ids (int64[]) REQUIRED
  sample: [123]
  desc: <p>The list of campaign_id,&nbsp;max limit: 50</p>
- commission_rate (float) REQUIRED
  sample: 1.1
  desc: <p>Commission Rate, 1.1 means 1.1%, support two decimal places</p>
- period_start_time (timestamp) REQUIRED
  sample: 1735660800
  desc: <p>Period start time, in seconds, if missing, will skip and do not update</p><p>Only allow to update on UPCOMING status, when in other status, will sk
- period_end_time (timestamp) REQUIRED
  sample: 1735660800
  desc: <p>Period end time, in seconds, if missing, will skip and do not update</p><p>Can set 32503651199 to make period no limit</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  failed_list (object[]): 
    campaign_id (int64): <p>Campaign ID</p>
    fail_error (string): <p>Fail error</p>
    fail_message (string): <p>Fail message</p>
  success_list (int64[]): <p>Success Campaign ID List</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"success_list": [
			123
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/ams/batch_edit_products_open_campaign_setting?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"campaign_ids\": [
      123
   ],
   \"commission_rate\": 1.1,
   \"period_end_time\": 1735660800,
   \"period_start_time\": 1735660800
}")
.asString();
```
