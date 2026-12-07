# v2.media.get_video_upload_result

method: GET  path: /api/v2/media/get_video_upload_result

## Request Parameters

- video_upload_id (string) REQUIRED
  sample: sg-11110201-6kh48-mepm7a0ttcw3c3
  desc: <p>The unique ID of the upload task, returned by v2.media.init_video_upload.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate warning message you should take care.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  status (string): <p>Current status of the upload task. Possible values:<br /></p><p>- INITIATED: Upload task has been created (via init_v
  reason (string): <p>Detailed fail or cancel reason, will be returned if status is FAILED or CANCELLED.</p>
  update_time (timestamp): <p>The time of video status updates.</p>
  video_info (object): <p>Transcoded video info, will be returned if status is SUCCEEDED.</p>
    video_url (string): <p>Video playback url.</p>
    video_thumbnail_url (string): <p>Video thumbnail image url.</p>
    thumbnail_width (int32): <p>Video thumbnail image width.</p>
    thumbnail_height (int32): <p>Video thumbnail image width.</p>
    duration (int32): <p>Video duration in seconds.</p>
    resolution (string): <p>Video resolution, e.g., "1280x1280".</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"warning": "",
	"request_id": "e3e3e7f33ee88a7454c64e7a0b546e01",
	"response": {
		"status": "SUCCEEDED",
		"reason": "",
                "update_time": 1758018336,
		"video_info": {
			"video_url": "http://play-src.vod.shopee.com/api/v4/11110201/mms/sg-11110201-6kh48-mepm7a0ttcw3c3.",
			"video_thumbnail_url": "http://img.sp.mms.shopee.sg/sg-11110201-6kh48-mepm7a0ttcw3c3_cover",
			"thumbnail_width": 1920,
			"thumbnail_height": 1080,
			"duration": 105,
			"resolution": "960x540"
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/media/get_video_upload_result?partner_id=partner_id&sign=sign&timestamp=timestamp&video_upload_id=sg-11110201-6kh48-mepm7a0ttcw3c3")
.asString();
```
