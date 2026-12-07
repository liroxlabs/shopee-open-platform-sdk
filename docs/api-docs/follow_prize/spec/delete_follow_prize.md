# v2.follow_prize.delete_follow_prize

method: POST  path: /api/v2/follow_prize/delete_follow_prize

## Request Parameters

- campaign_id (int32) REQUIRED
  sample: 24255
  desc: <p>The unique identifier for the created follow prize.<br /></p>

## Response Parameters

response (object): <p>Detailed informations you are querying.<br /></p>
  campagin_id (int32): <p>The unique identifier for the created follow prize.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier of the API request for error tracking.<br /></p>

## Response Sample

```json
{
    "response": {
        "campaign_id": 24255
    },
    "request_id": "513b227757f23c09d0b28c8c472f7478",
    "error": "",
    "message": ""
}
```
