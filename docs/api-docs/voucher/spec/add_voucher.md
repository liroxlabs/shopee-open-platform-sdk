# v2.voucher.add_voucher

method: POST  path: /api/v2/voucher/add_voucher

## Request Parameters

- voucher_name (string) REQUIRED
  sample: testamount
  desc: The name of the voucher.
- voucher_code (string) REQUIRED
  sample: test
  desc: The code of the voucher.
- start_time (timestamp) REQUIRED
  sample: 1624719600
  desc: <p>The timing from when the voucher is valid; so buyer is allowed to claim and to use. Field can only be updated if voucher has not started.</p>
- end_time (timestamp) REQUIRED
  sample: 1624978800
  desc: The timing until when the voucher is still valid. Any time after this end_time, buyer is not allowed to claim or to use.
- voucher_type (int32) REQUIRED
  sample: 1
  desc: The type of the voucher. The available values are: 1: shop voucher, 2: product voucher.
- reward_type (int32) REQUIRED
  sample: 1
  desc: The reward type of the voucher. The available values are: 1: fix_amount voucher, 2: discount_percentage voucher, 3: coin_cashback voucher.
- usage_quantity (int32) REQUIRED
  sample: 20000
  desc: The number of times for this particular voucher could be used.
- min_basket_price (float) REQUIRED
  sample: 12.01
  desc: The minimum spend required for using this voucher.
- discount_amount (float) REQUIRED
  sample: 1.55
  desc: The discount amount set for this particular voucher. Only fill in when you are creating a fix amount voucher.
- percentage (int32) REQUIRED
  sample: 22
  desc: The discount percentage set for this particular voucher. Only fill in when you are creating a discount percentage voucher or coins cashback voucher.
- max_price (float) REQUIRED
  sample: 12.0
  desc: <p>The max amount of discount/value a user can enjoy by using this particular voucher. Only fill in when you are creating a discount percentage vouche
- display_channel_list (int32[]) REQUIRED
  sample: [1]
  desc: <p>The FE channel where the voucher will be displayed. The available values are: 1: display_all&nbsp; 3: feed, 4: live streaming,   [] (empty - which 
- item_id_list (int64[]) REQUIRED
  sample: [1223223,1223213]
  desc: The list of items which is applicable for the voucher. Only fill in when you are creating a product type of voucher.
- display_start_time (int32) REQUIRED
  sample: 162078900
  desc: <p>The timing of when voucher is displayed on shop pages; so buyer is allowed to claim.display_start_time must be left empty if the&nbsp;display_chann

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking.
response (object): Detailed informations you are querying.
  voucher_id (int64): The unique identifier for the created voucher.

## Response Sample

```json
{
    "response": {
        "voucher_id": 123
    },
    "request_id": "4e5d881ac1bc11ebba0dacde48001122",
    "error": "",
    "message": ""
}
```
