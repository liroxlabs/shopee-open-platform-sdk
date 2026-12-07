# v2.media.complete_video_upload

method: POST  path: /api/v2/media/complete_video_upload

## Request Parameters

- video_upload_id (string) REQUIRED
  sample: sg-11110201-6kh48-mepm7a0ttcw3c3
  desc: <p>The unique ID of the upload task, returned by v2.media.init_video_upload.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate warning message you should take care.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"warning": "",
	"request_id": "e3e3e7f33ee8a35723ec3e694708a301"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/media/complete_video_upload?partner_id=partner_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"video_upload_id\": \"sg-11110201-6kh48-mepm7a0ttcw3c3\"
}")
.asString();
```
