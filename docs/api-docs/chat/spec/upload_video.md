# v2.sellerchat.upload_video

method: POST  path: /api/v2/sellerchat/upload_video

## Request Parameters

- file (file) REQUIRED
  desc: The video file. No more than 30M Max 180s and min 1s for sending video message

## Response Parameters

- error (string)
   Indicate error type if hit error. Empty if no error happened.
- message (string)
   Indicate error details if hit error. Empty if no error happened.
- request_id (string)
   The identifier for an API request for error tracking.&lt;path&gt;&lt;/path&gt;&lt;path&gt;&lt;/path&gt;
- response (object)
  - vid (string)
     The unique ID for a uploaded video

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"response": {
		"vid": "-"
	}
}
```
