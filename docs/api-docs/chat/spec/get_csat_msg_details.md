# v2.sellerchat.get_csat_msg_details

method: POST  path: /api/v2/sellerchat/get_csat_msg_details

## Request Parameters

- page_no (int64) optional
  sample: 0
  desc: Specifies the starting entry of data to return in the current call. Default is 0. if data is more than one page, the offset can be some entry to start…
- page_size (int64) optional
  sample: 0
  desc: Used to specify the maximum number of entries to return in a single "page" of data. Default value is 25, limit is 60.
- csat_result (string) REQUIRED
  sample: Bad
  desc: Rated CSAT Result: Good, Bad, Average
- time_from (int64) optional
  sample: 20250101
  desc: The time_from field is the starting date range which support last 180 days,The maximum date range that may be specified with the time_from and time_to…
- time_to (int64) optional
  sample: 20250103
  desc: The time_to field is the ending date range. The maximum date range that may be specified with the time_from and time_to fields is 15 days. 'time_to' d…

## Response Parameters

- error (string)
   Indicate error type if hit error. Empty if no error happened.
- message (string)
- warning (string)
   Indicate waring details if hit waring. Empty if no waring happened.
- request_id (string)
   The identifier for an API request for error tracking.
- response (object)
   Detail informations you are querying.
  - data (object[])
     Conversations Detail informations you are querying.
    - conversation_id (string)
       Unique ID of the conversation.
    - seller_csat_card_message_id (string)
       Unique ID of the csat message card.
    - message_id_list (int64[])
       20 message_ids before csat card created time in the conversation,contain csat card message_id
  - conversation_total_count (int64)
     Number of conversations whose requests contain the CSAT result
  - has_more (boolean)
     Returned when there is still data that has not been requested. Returning `true` indicates that data has not yet been returned; returning `false` indic…

## Response Sample

```json
// NOTE: doc sample is not strict JSON (official formatting gap);
// the SDK fixture normalizes it to the same shape.
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f347afabd5b65f41bea12b6700:05000263e26a8780:040000057b3376e3",
    "response": {
        "data": [
            "conversation_id": 3438828968978327073,
            "seller_csat_card_message_id": 2373579973510742386,
            "message_id_list": [
                2373468189030170993,
                2373468255264555377,
                2373468257793704305,
                2373468740648337777,
                2373550523379171700,
                2373550528215302513,
                2373579498237378929,
                2373579503138488689,
                2373579552691929457,
                2373579558008226161,
                2373579562464756083,
                2373579562626220401,
                2373579562991042932,
                2373579563393712497,
                2373579623353385329,
                2373579973510742386
            ]
         ],
        "conversation_total_count": 10,
        "has_more": true
    },
}
```
