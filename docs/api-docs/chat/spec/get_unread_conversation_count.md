# v2.sellerchat.get_unread_conversation_count

method: POST  path: /api/v2/sellerchat/get_unread_conversation_count

## Request Parameters

- business_type (int32) optional
  desc: If this parameter is not passed, the default value is 0 0 is for seller buyer chat 11 is for seller affiliate chat

## Response Parameters

- error (string)
   Indicate error type if hit error. Empty if no error happened.
- message (string)
   error description
- request_id (string)
   The identifier for an API request for error tracking.
- response (object)
   result content
  - total_unread_count (int)
     the unread count number for the request shop

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "7e2559b4-b9d8-4783-8bd4-3c49e1163ccd",
    "response": {
        "total_unread_count": 2
    }
}
```
