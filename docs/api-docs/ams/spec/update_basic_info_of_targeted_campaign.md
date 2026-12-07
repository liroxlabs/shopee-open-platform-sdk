# v2.ams.update_basic_info_of_targeted_campaign

method: POST  path: /api/v2/ams/update_basic_info_of_targeted_campaign

## Request Parameters

- campaign_id (int64) REQUIRED
  sample: 101
  desc: <p>The unique key for the current campaign.</p>
- campaign_name (string) REQUIRED
  sample: campaign a
  desc: <p>The name of the current campaign.</p>
- period_start_time (timestamp) REQUIRED
  sample: 1735660800
  desc: <p>The start time of the designated campaign,&nbsp;in seconds.</p>
- period_end_time (timestamp) REQUIRED
  sample: 32503651199
  desc: <p>The period end time of campaign, in seconds.</p><p>Can set&nbsp;32503651199 (2999-12-31 23:59:59) represent of no limit.</p>
- is_set_budget (boolean) REQUIRED
  sample: true
  desc: <p>Budget allocation toggle for the current campaign.</p><p><br /></p><p>Note: TH not supported</p>
- budget (float) REQUIRED
  sample: 10000.0
  desc: <p>Budget value set for the current campaign.</p><p><br /></p><p>Note: TH not supported</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/ams/update_basic_info_of_targeted_campaign?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"budget\": 10000,
   \"campaign_id\": 101,
   \"campaign_name\": \"campaign a\",
   \"is_set_budget\": true,
   \"period_end_time\": 32503651199,
   \"period_start_time\": 1735660800
}")
.asString();
```
