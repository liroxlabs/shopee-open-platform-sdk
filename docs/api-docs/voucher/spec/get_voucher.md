# v2.voucher.get_voucher

method: GET  path: /api/v2/voucher/get_voucher

## Request Parameters

- voucher_id (int64) REQUIRED
  sample: 123
  desc: The unique identifier of a voucher used to query the voucher details.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking.
response (object): Detailed informations you are querying.
  voucher_id (int64): The unique identifier of the voucher whose details are returned.
  voucher_code (string): Voucher Code
  voucher_name (string): Voucher Name
  voucher_type (int32): The type of the voucher. The available values are: 1: shop voucher, 2: product voucher.
  reward_type (int32): The reward type of the voucher. The available values are: 1: fix_amount voucher, 2: discount_percentage voucher, 3: coin
  usage_quantity (int32): The number of times for this particular voucher could be used.
  current_usage (int32): Up till now, how many times has this particular voucher already been used.
  start_time (timestamp): The timing from when the voucher is valid; so buyer is allowed to claim and to use.
  end_time (timestamp): The timing until when the voucher is still valid. Any time after this end_time, buyer is not allowed to claim or to use.
  is_admin (boolean): If the voucher is created by Shopee or not.
  voucher_purpose (int32): <p>The use case for the voucher. The available values are: 0: normal; 1: welcome, 2: referral; 3: shop_follow; 4:shop_ga
  display_channel_list (int32[]): The FE channel where the voucher will be displayed. The available values are: 1: display_all, 2: order page, 3: feed, 4:
  min_basket_price (float): The minimum spend required for using this voucher.
  percentage (int32): <p>The discount percentage is set for this particular voucher. Only when it is a discount percentage voucher or coins ca
  max_price (float): The max amount of discount/value a user can enjoy by using this particular voucher. Only when it is a discount percentag
  discount_amount (float): The discount amount set for this particular voucher. Only when it is a fix amount voucher, api will return a value.
  cmt_voucher_status (int32): The voucher status in CMT. The available values are: 1:review, 2: approved, 3:reject. Only when this voucher is attendin
  item_id_list (int64[]): The list of items which is applicable for the voucher. Only return a value when it is a product type of voucher.
  display_start_time (timestamp): The timing of when voucher is displayed on shop pages; so buyer is allowed to claim.
  target_voucher (int32): <p>The field is used to mark new user voucher/ repeat buyer voucher&nbsp;</p><p>1: new user voucher&nbsp;</p><p>2: repea
  usecase (int32): <p>usecase indicates a specific business scenario that the voucher is created and used for, i.e., new buyer voucher, liv

## Response Sample

```json
{
    "response": {
        "voucher_id": 123,
        "voucher_code": "MKTSRWE",
        "voucher_name": "test",
        "voucher_type": 1,
        "reward_type": 1,
        "usage_quantity": 1,
        "current_usage": 0,
        "start_time": 1622198847,
        "end_time": 1622807247,
        "is_admin": false,
        "voucher_purpose": 0,
        "discount_amount": 12,
        "cmt_voucher_status": 1,
        "min_basket_price": 20,
        "display_channel_list": []
        "display_start_time": 162078900
    },
    "request_id": "6737e37ec1b411ebb7fbacde48001122",
    "error": "",
    "message": ""
}
```

## Request Sample (Java)

```java
{
    "voucher_id": 123
}
```
