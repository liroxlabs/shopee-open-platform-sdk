# v2.global_product.set_sync_field

method: POST  path: /api/v2/global_product/set_sync_field

## Request Parameters

- shop_sync_list (object[]) REQUIRED
  desc: Length limit is [1,50].
    - shop_id (int) REQUIRED
      sample: 1003698
      desc: Id of shop.
    - shop_region (string) REQUIRED
      sample: TW
      desc: TW TH MY BR IN SG VN
    - name_and_description (boolean) REQUIRED
      desc: sync name and description
    - media_information (boolean) REQUIRED
      desc: sync media information
    - tier_variation_name_and_option (boolean) REQUIRED
      desc: sync tier variation
    - price (boolean) REQUIRED
      desc: sync price
    - days_to_ship (boolean) REQUIRED
      desc: sync days to ship info

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning  message.
request_id (string): The identifier for an API request for error tracking.

## Response Sample

```json
{
"error": "",
"message": "",
"warning": "",
"request_id": "aaaaaaa",
}
```
