# v2.logistics.set_pause_status

method: POST  path: /api/v2/logistics/set_pause_status

## Request Parameters

- is_paused (boolean) REQUIRED
  desc: <p>The target pause status that seller wants to update to. Applicable values:&nbsp;<br /></p><p>- true: Trigger pause. All relevant channels will be p

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  is_paused (boolean): <p>Indicate the current pause status of logistics channels under the shop. Applicable values:&nbsp;</p><p>- true: All re
  pause_end_time (timestamp): <p>Time at which the relevant paused channels will automatically resume, returned only when is_paused = true, indicating
  remaining_pause_quota (int64): <p>The remaining pause quota of the shop on the current day, in seconds, returned only when is_paused = false.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "c955f5939580785debf7aaec62ec8d07",
	"response": {
		"is_paused": true,
		"pause_end_time": 1773401096,
		"remaining_pause_quota": 0
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/set_pause_status?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"is_paused\": true
}")
.asString();
```
