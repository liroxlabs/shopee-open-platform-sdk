# v2.sellerchat.unpin_conversation

method: POST  path: /api/v2/sellerchat/unpin_conversation

## Request Parameters

- conversation_id (int) REQUIRED
  desc: Unique ID of the conversation.&nbsp;You can get from the get_conversation_list api.

## Response Parameters

- error (string)
   Indicate error type if hit error. Empty if no error happened.
- message (string)
   Indicate error details if hit error. Empty if no error happened.
- request_id (string)
   The identifier for an API request for error tracking.
- response (object)
   result content

## Response Sample

```json
{
    "error":"",
    "message": "",
    "request_id":"85450489784f7f8d699658fa1a79e7d7",
    "response":{

    }
}
```
