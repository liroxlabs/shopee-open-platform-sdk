# v2.voucher.update_voucher

method: POST  path: /api/v2/voucher/update_voucher

## Request Parameters

- voucher_id (int64) REQUIRED
  sample: 123
  desc: The unique identifier of the voucher which is going to be updated.
- voucher_name (string) REQUIRED
  sample: test
  desc: The name of the voucher
- start_time (timestamp) REQUIRED
  sample: 1624327200
  desc: <p>The timing from when the voucher is valid; so buyer is allowed to claim and to use. Field can only be updated if voucher has not started.</p>
- end_time (timestamp) REQUIRED
  sample: 1632448798
  desc: The timing until when the voucher is still valid. Any time after this end_time, buyer is not allowed to claim or to use.
- usage_quantity (int32) REQUIRED
  sample: 11
  desc: The number of times for this particular voucher could be used.
- min_basket_price (float) REQUIRED
  sample: 1.0
  desc: The minimum spend required for using this voucher.
- discount_amount (float) REQUIRED
  sample: 1.0
  desc: The discount amount set for this particular voucher. Only fill in when you are updating a fix amount voucher.
- percentage (int32) REQUIRED
  sample: 11
  desc: The discount percentage set for this particular voucher. Only fill in when you are updating a discount percentage voucher or coins cashback voucher.
- max_price (float) REQUIRED
  sample: 1.0
  desc: The max amount of discount/value a user can enjoy by using this particular voucher. Only fill in when you are updating a discount percentage voucher o
- display_channel_list (int32[]) REQUIRED
  sample: [3,4]
  desc: The FE channel where the voucher will be displayed. The available values are: 1: display_all, 2: order page, 3: feed, 4: live streaming,   [] (empty -
- item_id_list (int64[]) REQUIRED
  sample: [121331,12332323]
  desc: The list of items which is applicable for the voucher. Only fill in when you are updating a product type of voucher.
- display_start_time (int64) REQUIRED
  sample: 162078900
  desc: The timing of when voucher is displayed on shop pages; so buyer is allowed to claim.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking.
response (object): Detailed informations you are querying.
  voucher_id (int64): The unique identifier of the voucher which is being updated.

## Response Sample

```json
{
    "response": {
        "voucher_id": 123
    },
    "request_id": "7d23ab68bf7b11eba385acde48001122",
    "error": "",
    "message": ""
}
```
