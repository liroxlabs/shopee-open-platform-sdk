# v2.top_picks.delete_top_picks

method: POST  path: /api/v2/top_picks/delete_top_picks

## Request Parameters

- top_picks_id (int32) REQUIRED
  sample: 480
  desc: collection id

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  top_picks_id (int32): collection id

## Response Sample

```json
 {
    "request_id": "646e5204129e5f9a34a3d008d685f2ed",
    "error": "",
    "message": "",
    "response": {
        "top_picks_id": 62
    }
}
```
