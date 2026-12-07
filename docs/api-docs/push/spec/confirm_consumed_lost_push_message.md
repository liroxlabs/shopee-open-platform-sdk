# v2.push.confirm_consumed_lost_push_message

method: POST  path: /api/v2/push/confirm_consumed_lost_push_message

## Request Parameters

- last_message_id (int) REQUIRED
  sample: 176610
  desc: <p>The last_message_id returned by v2.push.get_lost_push_message.<br /></p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "668ea92da2a19f7d2e72bf98bd530c41"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://open.admin.shopee.io/api/v2/push/confirm_consumed_lost_push_message?partner_id=partner_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"last_message_id\": 176610
}")
.asString();
```
