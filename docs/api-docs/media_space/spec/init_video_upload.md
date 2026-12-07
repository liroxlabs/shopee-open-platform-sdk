# v2.media_space.init_video_upload

method: POST  path: /api/v2/media_space/init_video_upload

## Request Parameters

- file_md5 (string) REQUIRED
  sample: 2abf0b6e5ff90ff24437a0808f171a93
  desc: md5 of video file
- file_size (int64) REQUIRED
  sample: 1261876
  desc: size of video file, in bytes, maximum is 30MB

## Response Parameters

message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking
response (object): 
  video_upload_id (string): The identifier of this upload session, used in following video upload request and item creating and/or updating
error (string): Indicate error type if hit error. Empty if no error happened.

## Response Sample

```json
{
  "error":""
  "message": "",
  "request_id": "2f047a807e0e482188c5dac9b69bf90e",
  "response": {
    "video_upload_id": "sg_90ce045e-fd92-4f0b-97a4-eda40546cd9f_000000"
  }
}
```
