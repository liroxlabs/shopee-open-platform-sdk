# v2.voucher.get_voucher_list

method: GET  path: /api/v2/voucher/get_voucher_list

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: Specifies the page number of data to return in the current call. Default to be 1 and allowed input is from 1 - 5000.
- page_size (int32) REQUIRED
  sample: 100
  desc: Use the 'page_size' filters to control the maximum number of entries to retrieve per page (i.e., per call). Default to be 20 and allowed input is from
- status (string) REQUIRED limits=all/ongoing/upcoming/expired
  sample: all
  desc: The status filter for retrieving voucher list. Available value: upcoming/ongoing/expired/all.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking.
response (object): Detailed informations you are querying.
  more (boolean): This is to indicate whether the comment list is more than one page. If this value is true, you may want to continue to c
  voucher_list (object[]): The list of voucher.
    voucher_id (int64): The unique identifier for a voucher.
    voucher_code (string): Voucher Code
    voucher_name (string): Voucher Name
    voucher_type (int32): The type of the voucher. The available values are: 1: shop voucher, 2: product voucher.
    reward_type (int32): The reward type of the voucher. The available values are: 1: fix_amount voucher, 2: discount_percentage voucher, 3: coin
    usage_quantity (int32): The number of times for this particular voucher could be used.
    current_usage (int32): Up till now, how many times has this particular voucher already been used.
    start_time (timestamp): The timing from when the voucher is valid; so buyer is allowed to claim and to use.
    end_time (timestamp): The timing until when the voucher is still valid. Any time after this end_time, buyer is not allowed to claim or to use.
    is_admin (boolean): If the voucher is created by Shopee or not.
    voucher_purpose (int32): The use case for the voucher. The available values are: 0: normal; 1: welcome, 2: referral; 3: shop_follow; 4:shop_game,
    discount_amount (float): The discount amount set for this particular voucher. Only when it is a fix amount voucher, api will return a value.
    percentage (int32): The discount percentage set for this particular voucher. Only when it is a discount percentage voucher or coins cashback
    cmt_voucher_status (int32): The voucher status in CMT. The available values are: 1:review, 2: approved, 3:reject. Only when this voucher is attendin
    display_start_time (timestamp): The timing of when voucher is displayed on shop pages; so buyer is allowed to claim.

## Response Sample

```json
{
    "response": {
        "more": true,
        "voucher_list": [
            {
                "voucher_id": 395841407827968,
                "voucher_code": "TESTTEST1",
                "voucher_name": "test voucher",
                "voucher_type": 1,
                "reward_type": 1,
                "usage_quantity": 11,
                "current_usage": 0,
                "start_time": 1656647700,
                "end_time": 1659243300,
                "is_admin": false,
                "voucher_purpose": 0,
                "discount_amount": 60,
                "target_voucher": 0,
                "display_start_time": 0
            },
            {
                "voucher_id": 136496996696064,
                "voucher_code": "SFP-136496996696064",
                "voucher_name": "67657",
                "voucher_type": 1,
                "reward_type": 3,
                "usage_quantity": 4,
                "current_usage": 0,
                "start_time": 1626249840,
                "end_time": 1627027500,
                "is_admin": false,
                "voucher_purpose": 3,
                "percentage": 5,
                "target_voucher": 0,
                "display_start_time": 0
            }
        ]
    },
    "request_id": "c926b49d489a143f415e7197adc9686b",
    "error": "",
    "message": ""
}
```

## Request Sample (Java)

```java
{
    "status": "all",
    "page_no": 1,
    "page_size": 100
}
```
