# v2.sellerchat.read_conversation

method: POST  path: /api/v2/sellerchat/read_conversation

## Request Parameters

- conversation_id (int) REQUIRED
  desc: Unique ID of the conversation.&nbsp;You can get from the get_conversation_list api.
- last_read_message_id (string) REQUIRED
  desc: Unique ID of the message, you can get the message_id from "v2.sellerchat.get_message" API. If you upload this field, the message_id you pass will be l…
- business_type (int32) optional
  desc: If this parameter is not passed, the default value is 0 0 is for seller buyer chat 11 is for seller affiliate chat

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
