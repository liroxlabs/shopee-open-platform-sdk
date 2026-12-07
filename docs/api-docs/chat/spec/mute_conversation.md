# v2.sellerchat.mute_conversation

method: POST  path: /api/v2/sellerchat/mute_conversation

## Request Parameters

- conversation_id (int) REQUIRED
  sample: 430748678307350387
  desc: Unique ID of the conversation.&nbsp;You can get from the get_conversation_list api.

## Response Parameters

- error (string)
   Indicate error type if hit error. Empty if no error happened.
- message (string)
   Indicate error details if hit error. Empty if no error happened.
- request_id (string)
   The identifier for an API request for error tracking.
- response (object)
   Result content.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "cbeffee284ffb828585462daf489b220",
    "response": {}
}
```
