# v2.video.post_video

method: POST  path: /api/v2/video/post_video

## Request Parameters

- video_upload_id_list (string[]) REQUIRED
  sample: ["sg-11110199-6v8gq-mgbni6rb44qz04"]
  desc: <p>ID of uploaded video. Obtain from v2.media.get_video_upload_result. No more than 5.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  success_list (object[]): <p>The list of video post successfully.</p>
    success_video_upload_id (string): <p>The video_upload_id post successfully.</p>
    post_id (string): <p>The unique identifier for post Shopee Video.</p>
  failure_list (object[]): <p>The list of video post failed.</p>
    fail_video_upload_id (string): <p>Failed&nbsp;video_upload_id.</p>
    failed_reason (string): <p>Failed&nbsp;reason of the corresponding video_upload_id.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"response": {
		"success_list": [
			{
				"success_video_upload_id": "sg-11110199-6v9an-mgfwrq9n668d44",
				"post_id": "YwOo_gZqCACXbM0UAAAAAA=="
			}
		],
		"failure_list": []
	},
	"request_id": "75c5e630-830a-430c-a467-d779c4c36a14"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/video/post_video?access_token=access_token&partner_id=partner_id&sign=sign&timestamp=timestamp&user_id=user_id")
.header("Content-Type","application/json")
.body("{
   \"video_upload_id_list\": [
      \"sg-11110199-6v8gq-mgbni6rb44qz04\"
   ]
}")
.asString();
```
