# v2.ams.add_all_products_to_open_campaign

method: POST  path: /api/v2/ams/add_all_products_to_open_campaign

## Request Parameters

- commission_rate (float) REQUIRED
  sample: 1.1
  desc: <p>Commission Rate, 1.1 means 1.1%, support two decimal places</p>
- period_start_time (timestamp) REQUIRED
  sample: 1735660800
  desc: <p>Period start time, in seconds, if missing, will set&nbsp;10 minutes later</p>
- period_end_time (timestamp) REQUIRED
  sample: 1735660800
  desc: <p>Period end time, in seconds, if missing, will set&nbsp;<span style="font-size:14px;">32503651199 (</span><span style="font-size:14px;">2999-12-31 2

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  task_type (string): <p>Task type. Applicable values:&nbsp;</p><p>batch_add_open_campaigns</p><p>batch_remove_open_campaigns</p><p>batch_upda
  task_id (string): <p>Task id, used to query task progress when calling v2.ams.get_open_campaign_batch_task_result API</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"task_type": "batch_add_open_campaigns",
		"task_id": "abcd-abcd-abcd"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/ams/add_all_products_to_open_campaign?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"commission_rate\": 1.1,
   \"period_end_time\": 1735660800,
   \"period_start_time\": 1735660800
}")
.asString();
```
