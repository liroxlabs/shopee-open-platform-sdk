# v2.sellerchat.send_message

method: POST  path: /api/v2/sellerchat/send_message

## Request Parameters

- to_id (int) REQUIRED
  desc: The user id for the recipient of this message.
- message_type (string) REQUIRED
  desc: Can be "text", "sticker", "image", "item", "order","voucher", "video".
- content (object) REQUIRED
  desc: The specific message request content.
- conversation_id (int64) optional
  desc: if&nbsp;business_type is not 0. this field is required. the specific conversation needed to request
- business_type (int32) optional
  desc: If this parameter is not passed, the default value is 0 0 is for seller buyer chat 11 is for seller affiliate chat
- source_content (object) optional
  desc: must pass when send conversation‘s first message.

## Response Parameters

- error (string)
   Indicate error type if hit error. Empty if no error happened.
- message (string)
   Indicate error details if hit error. Empty if no error happened.
- request_id (string)
   The identifier for an API request for error tracking.
- response (object)
   result content
  - content (object)
     Message content that has been sent out.
    - text (string)
       If sending text type message, it will show the request text content.
  - region (string)
     The shop region.
  - to_id (int)
     The user id of the recipient of this message.
  - created_timestamp (int)
     Timestamp that indicates the date and time that the message was sent.
  - conversation_id (string)
     Unique ID of the conversation.
  - message_type (string)
     The type of message.
  - message_id (string)
     Unique ID of the message.
  - message_option (int)
     meaningless

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "de00f169-e0bb-46ea-9939-62ed8fad4b64",
    "response": {
        "message_id": "2065633925008539788",
        "to_id": 9018093,
        "message_type": "text",
        "content": {
            "text": "你好"
        },
        "conversation_id": 38732414516304685,
        "created_timestamp": 1615260187,
        "message_option": 6464
    }
}
```
