# v2.shop.set_shop_holiday_mode

method: POST  path: /api/v2/shop/set_shop_holiday_mode

## Request Parameters

- holiday_mode_on (boolean) REQUIRED
  sample: true
  desc: <p>Indicate whether to enable holiday mode for the shop. true means turn ON, false means turn OFF.</p>
- holiday_mode_type (int32) REQUIRED
  sample: 1
  desc: <p>Holiday type:<br />0 - Full holiday，buyers cannot place new orders. The behavior remains consistent with the current Holiday Mode.</p><p>1 - Partia
- holiday_mode_start_time (timestamp) REQUIRED
  sample: 1770883200
  desc: <p>Holiday start time should be whole hour and could be parsed as "2026:01:16 15:00:00"</p>
- holiday_mode_end_time (timestamp) REQUIRED
  sample: 1773305999
  desc: <p>Holiday end time plus one second should be whole hour, which means the input timestamp must be able to be parsed as "2025:01:20 17:59:59"</p><p><br
- holiday_mode_description (string) REQUIRED
  sample: "Spring Festival"
  desc: <p>Description of the holiday</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  debug_msg (string): <p>Debug message.</p>

## Response Sample

```json
{
	"error": "error_shop_not_exists",
	"message": "Invalid partner_id or shopid.",
	"request_id": "6745b892295d750abf83a29430510400",
	"response": {
		"debug_msg": "\"\""
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/shop/set_shop_holiday_mode?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"holiday_mode_description\": \"\\"Spring Festival\\"\",
   \"holiday_mode_end_time\": 1773305999,
   \"holiday_mode_on\": true,
   \"holiday_mode_start_time\": 1770883200,
   \"holiday_mode_type\": 1
}")
.asString();
```
