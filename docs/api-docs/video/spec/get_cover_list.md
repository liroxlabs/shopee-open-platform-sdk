# v2.video.get_cover_list

method: GET  path: /api/v2/video/get_cover_list

## Request Parameters

- video_upload_id (string) REQUIRED
  desc: <p>ID of uploaded video. Obtain from v2.media.get_video_upload_result.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  image_url_list (string[]): <p>List of image url for each frame of the uploaded video, you can select one as the video cover when calling v2.video.e

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "2af852cd-7420-4714-b7cd-33317f6fe548",
	"response": {
		"image_url_list": [
			"https://down-sg.img.susercontent.com/sg-11110199-6v99e-mgezdwct5eyya0_pack_v1_1000001_1"
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/video/get_cover_list?access_token=access_token&partner_id=partner_id&sign=sign&timestamp=timestamp&user_id=user_id&video_upload_id=-")
.asString();
```
