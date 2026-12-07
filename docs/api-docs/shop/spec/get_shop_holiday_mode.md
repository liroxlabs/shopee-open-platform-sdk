# v2.shop.get_shop_holiday_mode

method: GET  path: /api/v2/shop/get_shop_holiday_mode

## Request Parameters


## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  holiday_mode_on (boolean): <p>Indicate whether the shop has enabled holiday mode. true means ON, false means OFF.</p>
  holiday_mode_mtime (timestamp): <p>The last time the holiday mode was modifies.</p>
  holiday_mode_type (int32): <p>Indicate whether the holiday mode is partial&nbsp;holiday or full holiday.</p><p>1: Partial Holiday: seller can still
  holiday_mode_start_time (timestamp): <p>Holiday start time timestamp.</p>
  holiday_mode_end_time (timestamp): <p>Holiday end time timestamp.</p>
  holiday_mode_description (string): <p>Description of the holiday</p>
  debug_msg (string): <p>Debug message.</p>

## Response Sample

```json
{
	"error": "error_shop_not_exists",
	"message": "Invalid partner_id or shopid.",
	"request_id": "6745b892295d750abf83a29430510400",
	"response": {
		"holiday_mode_on": true,
		"holiday_mode_mtime": 1763435974,
		"holiday_mode_type": 1,
		"holiday_mode_start_time": 1770883200,
		"holiday_mode_end_time": 1773305999,
		"holiday_mode_description": "\"Spring Festival\"",
		"debug_msg": "\"\""
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/shop/get_shop_holiday_mode?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
