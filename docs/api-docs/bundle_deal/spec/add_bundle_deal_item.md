# v2.bundle_deal.add_bundle_deal_item

method: POST  path: /api/v2/bundle_deal/add_bundle_deal_item

## Request Parameters

- bundle_deal_id (int32) REQUIRED
  sample: 1234522
  desc: Shopee's unique identifier for a bundle deal activity.
- item_list (object[]) REQUIRED
  desc: The items added in this bundle deal promotion.
    - item_id (int32) REQUIRED
      sample: 1234221
      desc: Shopee's unique identifier for an item.
    - status (int32) REQUIRED
      sample: 1
      desc: The status of bundle deal item：enable = 1；disable =0

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking
response (object): Detail informations you are querying.
  failed_list (object[]): Indicate error details.
    item_id (int32): Shopee's unique identifier for an item.
    fail_error (string): Indicate error type if one element hit error.
    fail_message (string): Indicate error details if one element hit error.
  success_list (object[]): The list of succeed added items

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "fdsfsdafdasfbgvfdgergd",
    "response": {
        "failed_list": [
            {
                "item_id": 1234,
                "fail_error": "bundle.bundle_deal_no_shipping_channel",
                "fail_message": "This product does not set shipping channel."
            }
        ],
        "success_list": [
            1111,
            2222,
            3333
        ]
    }
}
```
