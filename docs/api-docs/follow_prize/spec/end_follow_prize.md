# v2.follow_prize.end_follow_prize

method: POST  path: /api/v2/follow_prize/end_follow_prize

## Request Parameters

- campaign_id (int32) REQUIRED
  sample: 123344
  desc: <p>The unique identifier for the created follow prize.<br /></p>

## Response Parameters

response (object): <p>Detailed informations you are querying.<br /></p>
  campaign_id (int32): <p>The unique identifier for the created follow prize.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier of the API request for error tracking.<br /></p>

## Response Sample

```json
{
    "response":{
        "campaign_id":324343
    },
    "request_id": "27c3b0bfd1a00cea8f0b24c33a474f5a",
    "error":"",
    "message":""
}
```
