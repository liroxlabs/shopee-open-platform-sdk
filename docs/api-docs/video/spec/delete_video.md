# v2.video.delete_video

method: POST  path: /api/v2/video/delete_video

## Request Parameters

- video_upload_id_list (string[]) REQUIRED
  sample: ["sg-11110199-6v8gq-mgbni6rb44qz04"]
  desc: <p>You can only select one from video_upload_id_list and post_id_list:&nbsp;</p><p>- If you want to delete video with draft status, please pass&nbsp;v
- post_id_list (string[]) REQUIRED
  sample: ["YwOo_gZqCACXbM0UAAAAAA=="]
  desc: <p>You can only select one from video_upload_id_list and post_id_list:&nbsp;</p><p>- If you want to delete video with draft status, please pass&nbsp;v

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  success_list (object[]): <p>The list of video delete successfully.</p>
    success_video_upload_id (string): <p>The video_upload_id delete successfully.</p>
    success_post_id (string): <p>The post_id delete successfully.</p>
  failure_list (object[]): <p>The list of video delete deleted.</p>
    fail_video_upload_id (string): <p>Failed video_upload_id.</p>
    fail_post_id (string): <p>Failed post_id.</p>
    failed_reason (string): <p>Failed&nbsp;reason of the corresponding video_upload_id or post_id.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"response": {
		"success_list": [
			{
				"success_video_upload_id": "sg-11110199-6v8gq-mgbni6rb44qz04",
				"success_post_id": null
			}
		],
		"failure_list": []
	},
	"request_id": "63d15f2f-018d-4581-9b25-b67aff42c688"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/video/delete_video?access_token=access_token&partner_id=partner_id&sign=sign&timestamp=timestamp&user_id=user_id")
.header("Content-Type","application/json")
.body("{
   \"post_id_list\": [
      \"YwOo_gZqCACXbM0UAAAAAA==\"
   ],
   \"video_upload_id_list\": [
      \"sg-11110199-6v8gq-mgbni6rb44qz04\"
   ]
}")
.asString();
```
