# v2.media.init_video_upload

method: POST  path: /api/v2/media/init_video_upload

## Request Parameters

- business (int32) REQUIRED
  sample: 3
  desc: <p>Defines the business type of the uploaded image. Supported values:&nbsp;</p><p>3 = Video</p>
- scene (int32) REQUIRED
  sample: 1
  desc: <p>Defines the purpose of the uploaded image under the specified business type.&nbsp;Supported values:&nbsp;</p><p>- If business = 3 (Video): 1 = Shop
- file_name (string) REQUIRED
  sample: test_video_name.mp4
  desc: <p>Original video file name.</p>
- file_size (int64) REQUIRED
  sample: 26214400
  desc: <p>Total video file size in bytes.&nbsp;Rules and restrictions by business and scene:&nbsp;</p><p>- If business = 3 (Video) and scene = 1 (Shopee Vide
- duration (int32) REQUIRED
  sample: 105
  desc: <p>Video duration in seconds.&nbsp;Rules and restrictions by business and scene:</p><p>- If business = 3 (Video) and scene = 1 (Shopee Video): <b>1s~1

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate warning message you should take care.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  video_upload_id (string): <p>Unique upload session ID.</p>
  part_size (int64): <p>The size of each part. When uploading video chunks, the video must be split according to this part size for each uplo

## Response Sample

```json
{
	"error": "",
	"message": "",
	"warning": "",
	"request_id": "e3e3e7f33ee88a7454c64e7a0b546e01",
	"response": {
		"video_upload_id": "sg-11110201-6kh48-mepm7a0ttcw3c3",
		"part_size": 10485760
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/media/init_video_upload?partner_id=partner_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"business\": 3,
   \"duration\": 105,
   \"file_name\": \"test_video_name.mp4\",
   \"file_size\": 26214400,
   \"scene\": 1
}")
.asString();
```
