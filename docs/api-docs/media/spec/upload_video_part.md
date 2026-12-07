# v2.media.upload_video_part

method: POST  path: /api/v2/media/upload_video_part

## Request Parameters

- video_upload_id (string) REQUIRED
  sample: sg-11110201-6kh48-mepm7a0ttcw3c3
  desc: <p>The unique ID of the upload task, returned by v2.media.init_video_upload.</p>
- part_seq (int32) REQUIRED
  sample: 0
  desc: <p>Sequence number of this part, starting from 0.</p>
- part_content (file) REQUIRED
  desc: <p>The content of this part of file. Part size should be exactly equal to part_size returned in v2.media.init_video_upload, except last part of file.<
- part_md5 (string) REQUIRED
  sample: 995bbc002c3ef797addcb010f64626ea
  desc: <p>MD5 checksum of this part for data integrity validation.</p>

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
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/media/upload_video_part?partner_id=partner_id&sign=sign&timestamp=timestamp")
.field("file", new File("/path/to/file"))  //replace the sample path with your file path
.asString();
```
