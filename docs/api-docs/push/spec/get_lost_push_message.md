# v2.push.get_lost_push_message

method: GET  path: /api/v2/push/get_lost_push_message

## Request Parameters


## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  push_message_list (object[]): <p>Returns the earliest 100 lost push messages that were lost within 3 days of the current time and not confirmed to hav
    shop_id (int): <p>Shopee's unique identifier for a shop.&nbsp;</p><p>If it's a partner level push (such as code: 1, 2, 12), shop_id wil
    code (int): <p>Shopee's unique identifier for a push notification.<br /></p>
    timestamp (timestamp): <p>Timestamp that indicates the message was lost.<br /></p>
    data (string): <p>Main Push message data.<br /></p>
  has_next_page (boolean): <p>This is to indicate whether the lost push message to be consumed is more than 100. If this value is true, you may nee
  last_message_id (int): <p>Specifies the end entry of data returned in the current call.<br /></p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "1f34a2c99335ffe85744d98e07fe7d41",
	"response": {
		"push_message_list": [
			{
				"shop_id": 727720655,
				"code": 3,
				"timestamp": 1660123127,
				"data": "{\"data\":{\"items\":[],\"ordersn\":\"220810QSK8S7BX\",\"status\":\"PROCESSED\",\"completed_scenario\":\"\",\"update_time\":1660123127},\"shop_id\":727720655,\"code\":3,\"timestamp\":1660123127}"
			}
		],
		"has_next_page": false,
		"last_message_id": 176610
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://open.admin.shopee.io/api/v2/push/get_lost_push_message?partner_id=partner_id&sign=sign&timestamp=timestamp")
.asString();
```
