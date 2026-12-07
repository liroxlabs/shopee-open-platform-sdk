# v2.livestream.start_session

method: POST  path: /api/v2/livestream/start_session

## Request Parameters

- session_id (int64) REQUIRED
  sample: 6236215
  desc: <p>The identifier of livestream session.</p>
- domain_id (int64) REQUIRED
  sample: 1
  desc: <p>The identifier of the stream domain.</p>
- ai_stream (boolean) REQUIRED
  sample: true
  desc: <p>Only available in PH region.<br />To support transparent experiences on Shopee Live,<br />please select this option if AI-generated streamer<br />i

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p><p>&lt;path&gt;&lt;/path&gt;&lt;path&gt;&lt;/path&gt;<
response (object): <p>Detail informations you are querying.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "fd94a60a358bad15e2af65d7c26f1b01",
	"response": {}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/livestream/start_session?access_token=access_token&partner_id=partner_id&sign=sign&timestamp=timestamp&user_id=user_id")
.header("Content-Type","application/json")
.body("{
   \"domain_id\": 1,
   \"session_id\": 6236215
}")
.asString();
```
