# v2.media_space.upload_video_part

method: POST  path: /api/v2/media_space/upload_video_part

## Request Parameters

- video_upload_id (string) REQUIRED
  sample: sg_90ce045e-fd92-4f0b-97a4-eda40546cd9f_000000
  desc: The video_upload_id in the response of initiate_video_upload
- part_seq (int64) REQUIRED
  sample: 0
  desc: Sequence of the current part, starts from 0
- content_md5 (string) REQUIRED
  sample: 3bb08579fffbfc13ed9d23cda8bbb46d
  desc: md5 of this part
- part_content (file) REQUIRED
  desc: The content of this part of file.  Part size should be exactly 4MB, except last part of file.

## Response Parameters

message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
warning (string): Warning message.

## Response Sample

```json
{
  "error":""
  "message": "",
  "warning": "",
  "request_id": "0d6aac56a64f46d8b6e8b4cbbf23f2ab"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/media_space/upload_video_part?partner_id=partner_id&sign=sign&timestamp=timestamp")
.field("file", new File("/path/to/file"))  //replace the sample path with your file path
.asString();
```
