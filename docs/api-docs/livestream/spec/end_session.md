# v2.livestream.end_session

method: POST  path: /api/v2/livestream/end_session

## Request Parameters

- session_id (int64) REQUIRED
  sample: 6236215
  desc: <p>The identifier of livestream session.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "2b02779a357abd74e15f4273b61a0f01",
	"response": {}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/livestream/end_session?access_token=access_token&partner_id=partner_id&sign=sign&timestamp=timestamp&user_id=user_id")
.header("Content-Type","application/json")
.body("{
   \"session_id\": 6236215
}")
.asString();
```
