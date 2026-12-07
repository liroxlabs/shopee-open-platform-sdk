# v2.sellerchat.send_autoreply_message

method: POST  path: /api/v2/sellerchat/send_autoreply_message

## Request Parameters

- to_id (int) REQUIRED
  desc: The user id for the recipient of this message.
- content (object) REQUIRED
  desc: The specific message request content.
- business_type (int32) optional
  desc: If this parameter is not passed, the default value is 0 0 is for seller buyer chat 11 is for seller affiliate chat
- conversation_id (int64) optional
  desc: if&nbsp;business_type is not 0. this field is required. the specific conversation needed to request

## Response Parameters

- error (string)
   Indicate error type if hit error. Empty if no error happened.
- message (string)
   Indicate error details if hit error. Empty if no error happened.
- request_id (string)
   The identifier for an API request for error tracking.
- response (object)
   result content
  - message_id (string)
  - to_id (int64)
     The user id of the recipient of this message
  - message_type (string)
     the type of message
  - content (object)
     message content that has been sent out
    - text (string)
       raw string of text message sent
  - conversation_id (int)
     unique conversation indicator
  - created_timestamp (int)
     Timestamp that indicates the date and time that the message was sent
  - message_option (int)
     meaningless
  - source_content (object)
    - order_sn (string)

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "37bd89a9ff78b262fe24f0f5850521ec",
    "response": {
        "message_id": "4174936137354281225",
        "to_id": 100747943,
        "message_type": "text",
        "content": {
            "text": "Hello, thank you for reaching out! We'll reply to your inquiry as soon as possible."
        },
        "conversation_id": 430805642459040423,
        "created_timestamp": 1645425060,
        "message_option": 129,
        "source_content": {}
    }
}
```
