# v2.media_space.complete_video_upload

method: POST  path: /api/v2/media_space/complete_video_upload

## Request Parameters

- video_upload_id (string) REQUIRED
  sample: sg_90ce045e-fd92-4f0b-97a4-eda40546cd9f_000000
  desc: The ID of this upload session, returned in init_video_upload.
- part_seq_list (int64[]) REQUIRED
  sample: [0, 1, 2]
  desc: All uploaded sequence number.
- report_data (object) REQUIRED
    - upload_cost (uint64) REQUIRED
      sample: 11832
      desc: Time used for uploading the video file via upload_video_part api, in milliseconds. For video upload performance tracking purpose.

## Response Parameters

message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of this upload session, used in following video upload request and item creating and/or updating
error (string): Indicate error type if hit error. Empty if no error happened.
warning (string): Warning message.

## Response Sample

```json
{
  "message": "",
  "error": "",
  "warning": "",
  "request_id": "3bb08579fffbfc13ed9d23cda8bbb46d"
}
```
