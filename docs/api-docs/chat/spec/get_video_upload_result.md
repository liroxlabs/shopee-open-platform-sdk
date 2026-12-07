# v2.sellerchat.get_video_upload_result

method: POST  path: /api/v2/sellerchat/get_video_upload_result

## Request Parameters

- vid (string) REQUIRED
  desc: the vid return in&nbsp; v2.sellerchat.upload_video API

## Response Parameters

- response (object)
  - status (string)
     VideoUploadStatusStrReported = "reported" VideoUploadStatusStrSuccessful = "successful" VideoUploadStatusStrFailed = "failed"
  - size (int32)
  - height (int32)
  - width (int32)
  - thumbnail (string)
  - video (string)
  - duration (int32)
     millisecond
- error (string)
   Indicate error type if hit error. Empty if no error happened.
- message (string)
   Indicate error details if hit error. Empty if no error happened.

## Response Sample

```json
// NOTE: no official response sample; fixture is constructed from the parameter tree.

```
