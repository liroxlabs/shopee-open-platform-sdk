# v2.sellerchat.get_conversation_list

method: POST  path: /api/v2/sellerchat/get_conversation_list

## Request Parameters

- direction (string) REQUIRED
  desc: Can be "older" , "latest". Taking the time of next_timestamp_nano as the starting point, "older" is to return the data before next_timestamp_nano, "la…
- type (string) REQUIRED
  desc: Can be "all", "pinned", "unread". "all" will return all conversations. "pinned" will only return the pinned conversations. "unread" will only return t…
- next_timestamp_nano (int) optional
  desc: It should be timestamp. If you don't upload this field, it will be an infinite great number. If want to get the all conversations of you shop, you can…
- page_size (int) optional
  desc: Used to specify the maximum number of entries to return in a single "page" of data. Default value is 25, limit is 60.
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
  - page_result (object)
     Page result.
    - page_size (int)
       Used to specify the maximum number of entries to return in a single "page" of data.
    - next_cursor (object)
       If more is true, you should pass the next_cursor in the next request as cursor. The value of next_cursor will be empty string when more is false.
      - next_message_time_nano (string)
         Can be used for the request when getting next page conversations.
      - conversation_id (string)
         Unique ID of the conversation.
    - more (boolean)
       Indicate whether the order list is more than one page. If this value is true, you may want to continue to check next page to retrieve orders.
  - conversations (object[])
     Conversation detail.
    - conversation_id (string)
       Unique ID of the conversation.
    - to_id (int)
       The user id for the message recipient in the conversation.
    - to_name (string)
       The user name for the message recipient in the conversation.
    - to_avatar (string)
       The avatar for the message recipient in the conversation.
    - shop_id (int)
       The shop id for the message belongs to.
    - unread_count (int)
       The unread count number for the conversation.
    - pinned (boolean)
       Indicate if the conversation is a pinned conversation.
    - mute (boolean)
       Indicate if the conversation is a mute conversation.
    - last_read_message_id (string)
       The last message id read by the seller.
    - latest_message_id (string)
       The last message id of this conversation.
    - latest_message_type (string)
       The message type of the last message of the conversation.
    - latest_message_content (object)
       The message type of last message. Message type please check&nbsp; https://open.shopee.com/faq/65.
      - text (string)
         Returned when message type=text or faq_question or faq_liveagent or unknown or selected_option or image_with_text or faq_category_choice or faq_bot_re…
      - user_id (int64)
         Returned when message type=faq_question or unrated_order_reminder or faq or faq_feedback_prompt or new_faq or faq_category_choice or faq_question_list…
      - shop_id (int)
         Returned when message type=offer or item or order&nbsp; or faq_feedback or item_list or shop_category or voucher or shopping_cart or unrated_order_rem…
      - faq_id (int)
         Returned when message type=faq or faq_feedback_prompt or new_faq or faq_category_choice or faq_question_list or or faq_type_choice or faq_category_lis…
      - opening (string)
         Returned when message type=faq or new_faq.&nbsp;Chat assistant's greeting content.
      - categories (object[])
         The field name is&nbsp;categories which is the same as field below faq type.Returned when message type=new_faq or faq_category_list.For each FAQ type,…
        - title (string)
           The title of a faq category.
        - category_id (int)
           The Category Id of a faq category.
      - other_faq_types (object[])
         Returned when message type=new_faq. Other faq types like order or product or general faqs.
        - faq_type_choice_translation (object[])
           Faq translation detail.
          - lang (string)
             Translate language.
          - text (string)
             The title of other faq types like&nbsp;General Related Questions or&nbsp;Product Related Questions or&nbsp;Order Related Questions translated to other…
        - faq_type_id (int)
           FAQ_TYPE_GENERAL = 1 FAQ_TYPE_ORDER = 2 FAQ_TYPE_PRODUCT = 3.There are currently three types of FAQs that can be set: general (general), order (order)…
      - intents (object[])
         Returned when message type=new_faq.&nbsp;The list of intents returned by Chatbot is displayed in the FAQ card. After the user clicks, the correspondin…
        - intent_id (int)
           Unique ID of the intent.
        - text (string)
           The text detail.
        - pass_through_data (string)
           Used for chatbot to do statistics, only need to pass through.
      - category_id (int)
         Returned when message type=faq_category_choice.For each FAQ type, the user can add up to three types of FAQ questions, which can be understood as a co…
      - questions (object[])
        - user_id (int64)
        - shop_id (int)
        - faq_id (int)
           Mark a type of FAQ. For each type of FAQ, users can add up to three types of FAQ questions, which can be understood as a collection of related questio…
        - question_id (int)
           Mark a FAQ question.For each type of FAQ question, the user can add up to three FAQ questions, and when the user clicks, the preset FAQ answer can be …
        - text (string)
           Content of FAQ Question
      - fixed_title (object[])
         Returned when message type=faq_question_list or&nbsp;faq_category_list.
        - lang (string)
           Language
        - text (string)
           Translated text
      - faq_type_id (int)
         Returned when message type=faq_type_choice.FAQ_TYPE_GENERAL = 1 FAQ_TYPE_ORDER = 2 FAQ_TYPE_PRODUCT = 3.There are currently three types of FAQs that c…
      - faq_type_choice_translation (object[])
         Returned when message type= faq_type_choice.
        - lang (string)
        - text (string)
      - interaction_type (int)
         Returned when message type=faq_bot_request_text or&nbsp;faq_bot_request_order or faq_bot_response.chatbot faq related.1001: message api request, 1002:…
      - bot_data (string)
         Returned when message type=faq_bot_request_text or&nbsp;faq_bot_request_order or faq_bot_response.chatbot faq related fields
      - bot_order_info (object)
         Returned when message type=faq_bot_request_order.chatbot faq related fields
        - shop_id (int)
           Shopee's unique identifier for a shop.
        - order_id (int)
           Shopee internal id of the order.
        - checkout_id (int)
           Shopee internal id of the checkout.
        - order_sn (string)
           Shopee's unique identifier for an order.
        - total_price (int)
           Order total amount.
        - currency (string)
           Price currency.
        - order_status (string)
           Order status.
        - item_image (string[])
           The item image url.
        - list_type (int)
           The status of the order. OrderListType_PAID= 1 OrderListType_UNPAID = 2 OrderListType_COMPLETED = 3 OrderListType_CANCELLED = 4 OrderListType_SHIPPED&…
        - has_request_refund (boolean)
           Order whether request refund or not
        - buyer_pay_amount (int)
           Buyer paid amount.
        - seller_estimated_escrow (int)
           Seller estimated escrow amount.
      - pass_through_data (string)
         Returned when message type=faq_question or faq_feedback or faq_liveagent or faq_feedback_prompt or faq_liveagent_prompt or faq_category_choice or faq_…
      - preview_text (string)
         Returned when message type=faq_bot_response. For message preview.
      - categories_for_old_faq (object[])
         Returned when message type= faq_type_choice.
        - title (string)
           FAQ title.
        - questions (object[])
           Mark a FAQ question.For each type of FAQ question, the user can add up to three FAQ questions, and when the user clicks, the preset FAQ answer can be …
          - question_id (int)
             The unique id for each faq quetion.
          - text (string)
             Content of FAQ Question.
      - feedback_sent (boolean)
         Returned when message type=faq_feedback_prompt.
      - options (object[])
         Returned when message type=option_pack.A set of questions for buyers to choose and trigger corresponding answers.
        - text (string)
           Chabot option.
        - request_live_agent (boolean)
           Whether to chat with live agent or not.
        - payload (string)
           For remark.
        - variant (int)
           Variant 0,1,2. 1 is red, other are grey.
      - title (string)
         Returned when message type=option_pack or image_with_text.
      - request_live_agent (boolean)
         Returned when message type=selected_option. selected_option is a type of&nbsp;a question selected by the user Whether to trigger manual.
      - payload (string)
         Returned when message type=selected_option.
    - latest_message_from_id (int)
       The user id of the sender of the last message.
    - last_message_timestamp (int)
       The creation time of the last message.
    - last_message_option (int)
       meaningless.
    - max_general_option_hide_time (string)
       meaningless.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "167c9737-c36a-4701-869d-8930157de2af",
    "response": {
        "page_result": {
            "page_size": 5,
            "next_cursor": {
                "next_message_time_nano": "1612792485343461649",
                "conversation_id": "0"
            },
            "more": true
        },
        "conversations": [
            {
                "conversation_id": "38732689394223980",
                "to_id": 9030508,
                "to_name": "tsx_buyer1003",
                "to_avatar": "",
                "shop_id": 1238762,
                "unread_count": 0,
                "pinned": false,
                "mute": false,
                "last_read_message_id": "2064780411604648076",
                "latest_message_id": "2064780411604648076",
                "latest_message_type": "text",
                "latest_message_content": {
                    "text": "你好"
                },
                "latest_message_from_id": 9030508,
                "last_message_timestamp": 1614853200441470571,
                "last_message_option": 16512,
                "max_general_option_hide_time": "9223372036854775"
            },
            {
                "conversation_id": "38732690586147679",
                "to_id": 1200954207,
                "to_name": "testsgymt.sg",
                "to_avatar": "",
                "shop_id": 1238762,
                "unread_count": 0,
                "pinned": false,
                "mute": false,
                "last_read_message_id": "2063269119293227148",
                "latest_message_id": "2063269119293227148",
                "latest_message_type": "product",
                "latest_message_content": null,
                "latest_message_from_id": 1200954207,
                "last_message_timestamp": 1614132560106927110,
                "last_message_option": 0,
                "max_general_option_hide_time": "9223372036854775"
            },
            {
                "conversation_id": "2234662903192365",
                "to_id": 520298,
                "to_name": "wnnsgseller1",
                "to_avatar": "https://cf.shopee.sg/file/0375cad334948af20f1840e1b89d3180",
                "shop_id": 1238762,
                "unread_count": 0,
                "pinned": false,
                "mute": false,
                "last_read_message_id": "2062815381336178828",
                "latest_message_id": "2062815381336178828",
                "latest_message_type": "text",
                "latest_message_content": {
                    "text": "dd"
                },
                "latest_message_from_id": 9018157,
                "last_message_timestamp": 1613916200989929976,
                "last_message_option": 0,
                "max_general_option_hide_time": "9223372036854775"
            },
            {
                "conversation_id": "38732690586055680",
                "to_id": 1200862208,
                "to_name": "ymtsg01",
                "to_avatar": "",
                "shop_id": 1238762,
                "unread_count": 0,
                "pinned": false,
                "mute": false,
                "last_read_message_id": "2060581150381916300",
                "latest_message_id": "2060581150381916300",
                "latest_message_type": "video",
                "latest_message_content": null,
                "latest_message_from_id": 1200862208,
                "last_message_timestamp": 1612850836649659784,
                "last_message_option": 0,
                "max_general_option_hide_time": "9223372036854775"
            },
            {
                "conversation_id": "38732689394223977",
                "to_id": 9030505,
                "to_name": "tsx_buyer1000",
                "to_avatar": "https://cf.shopee.sg/file/0375cad334948af20f1840e1b89d3180",
                "shop_id": 1238762,
                "unread_count": 8,
                "pinned": false,
                "mute": false,
                "last_read_message_id": "2052121489177706636",
                "latest_message_id": "2060458778819657868",
                "latest_message_type": "text",
                "latest_message_content": {
                    "text": "11"
                },
                "latest_message_from_id": 9030505,
                "last_message_timestamp": 1612792485343461649,
                "last_message_option": 0,
                "max_general_option_hide_time": "9223372036854775"
            }
        ]
    }
}
```
