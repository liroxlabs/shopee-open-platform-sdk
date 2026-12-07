# v2.push.get_app_push_config

method: GET  path: /api/v2/push/get_app_push_config

## Request Parameters


## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): <p>Detail informations you are querying.<br /></p>
  callback_url (string): <p>The callback url of push mechanism. It is the address where the Shopee will send the push message to. If you don't se
  live_push_status (string): <p>live push status:Normal,Warning,Suspended<br /></p>
  suspended_time (timestamp): <p>The live push suspended time caused by low successful rate of push mechanism.Only when live push status is suspended,
  blocked_shop_id (int[]): <p>Use this filed to indicate that Shopee won't send any push message created by this shop.<br /></p>
  push_config_on_list (int[]): <p>Use this field to indicate which push config turn on, and you can receive the push message.</p><p>1=Shop authorizatio
  push_config_off_list (int[]): <p>Use this field to indicate which push config turn on, and you can receive the push message.</p><p>1=Shop authorizatio

## Response Sample

```json
{
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"error": "",
	"message": "",
	"response": {
		"callback_url": "https://open.shopee.com/",
		"live_push_status": "suspended",
		"suspended_time": 1577416181,
		"blocked_shop_id": [
			10010,
			20020,
			30030
		],
		"push_config_on_list": [
			1,
			2,
			3
		],
		"push_config_off_list": [
			4,
			5,
			6,
			7,
			8,
			9,
			10,
			11,
			12,
			13
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.uat.shopeemobile.com/api/v2/push/get_app_push_config?partner_id=partner_id&sign=sign&timestamp=timestamp")
.asString();
```
