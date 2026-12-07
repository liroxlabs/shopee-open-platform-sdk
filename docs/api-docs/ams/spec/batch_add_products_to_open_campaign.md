# v2.ams.batch_add_products_to_open_campaign

method: POST  path: /api/v2/ams/batch_add_products_to_open_campaign

## Request Parameters

- item_id_list (int64[]) REQUIRED
  sample: [123]
  desc: <p>The list of item_id,&nbsp;max limit: 50</p>
- commission_rate (float) REQUIRED
  sample: 1.1
  desc: <p>Commission Rate, 1.1 means 1.1%, support two decimal places</p>
- period_start_time (timestamp) REQUIRED
  sample: 1735660800
  desc: <p>Period start time, in seconds, if missing, will set 10 minutes later</p>
- period_end_time (timestamp) REQUIRED
  sample: 1735660800
  desc: <p>Period end time, in seconds, if missing, will set&nbsp;32503651199 (2999-12-31 23:59:59) represent of no limit</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  failed_list (object[]): 
    item_id (int64): <p>Item ID</p>
    fail_error (string): <p>Fail Error</p>
    fail_message (string): <p>Fail Message</p>
  success_list (int64[]): <p>Success Item ID List</p>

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
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/ams/batch_add_products_to_open_campaign?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"commission_rate\": 1.1,
   \"item_id_list\": [
      123
   ],
   \"period_end_time\": 1735660800,
   \"period_start_time\": 1735660800
}")
.asString();
```
