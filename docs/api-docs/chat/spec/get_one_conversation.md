# v2.sellerchat.get_one_conversation

method: POST  path: /api/v2/sellerchat/get_one_conversation

## Request Parameters

- conversation_id (int64) REQUIRED
  desc: Unique ID of the conversation.&nbsp;You can get from the get_conversation_list api.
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
   Result content.
  - conversation_id (string)
     Unique ID of the conversation.&nbsp;You can get from the get_conversation_list api.
  - to_id (int)
     The user id for the message recipient in the conversation.
  - to_name (string)
     The user name for the message recipient in the conversation.
  - to_avatar (string)
     The avatar for the message recipient in the conversation
  - shop_id (int)
     The shop id for the message belongs to.
  - unread_count (int)
     The unread count number for this conversation.
  - pinned (boolean)
     To indicate if the conversation is a pinned conversation or not.
  - mute (boolean)
     To indicate if the conversation is a mute conversation or not.
  - last_read_message_id (string)
     The last message id read by the seller.
  - latest_message_id (string)
     The last message id of this conversation.
  - latest_message_type (string)
     The message type of the last message of the conversation.
  - latest_message_content (object)
     The last message content of this conversation.
    - text (string)
       The last message text of this conversation.
  - latest_message_from_id (int)
     The user id of the sender of the last message.
  - last_message_timestamp (int)
     The creation time of the last message.
  - last_message_option (int)
     This response data is for some special developers only.
  - max_general_option_hide_time (string)
     This response data is for some special developers only.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "46734cfb546fa7615311704bb05b8620",
    "response": {
        "conversation_id": "310858248266896841",
        "last_message_option": 0,
        "last_message_timestamp": 1668071463120639000,
        "last_read_message_id": "2181170212812276081",
        "latest_message_content": {
            "text": "Terima kasih atas pesanan Kakak. Kami akan segera mengirimkan paket Kakak ya. Silakan periksa informasi pesanan, jika produk atau alamat yang diisi salah, Kakak bisa hubungi kami ya"
        },
        "latest_message_from_id": 72377326,
        "latest_message_id": "2181170212812276081",
        "latest_message_type": "text",
        "max_general_option_hide_time": "9223372036854775",
        "mute": false,
        "pinned": false,
        "shop_id": 72375863,
        "to_avatar": "https://cf.shopee.co.id/file/b49a03f405b5a4d56bf11943d078bbf1",
        "to_id": 124966345,
        "to_name": "jsgage",
        "unread_count": 0
    }
}
```
