# v2.media_space.cancel_video_upload

method: POST  path: /api/v2/media_space/cancel_video_upload

## Request Parameters

- video_upload_id (string) REQUIRED
  sample: sg_90ce045e-fd92-4f0b-97a4-eda40546cd9f_000000
  desc: The ID of this upload session, returned in init_video_upload.

## Response Parameters

message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
warning (string): Warning message.

## Response Sample

```json
{
  "message": "",
  "error": "",
  "warning": "",
  "request_id": "a30d633fd6b94fe4aa7d3cae15cea586"
}
```
