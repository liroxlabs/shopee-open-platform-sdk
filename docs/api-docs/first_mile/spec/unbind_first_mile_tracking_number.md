# v2.first_mile.unbind_first_mile_tracking_number

method: POST  path: /api/v2/first_mile/unbind_first_mile_tracking_number

## Request Parameters

- first_mile_tracking_number (string) REQUIRED
  sample: CNF918114805245200519
  desc: The identifier for an API request for error tracking.
- order_list (object[]) REQUIRED
  desc: <p>The list of order info you want to unbind from the given first mile tracking number.</p><p>You can specify up to 50 orders in this call.<br /></p>
    - order_sn (string) REQUIRED
      sample: 20042025DAD68U
      desc: Shopee's unique identifier for an order.
    - package_number (string) REQUIRED
      sample: 2332058284081153446
      desc: Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there is't a package number.

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (object[]): Indicate warning message you should take care.
  order_sn (string): Shopee's unique identifier for an order.
  package_number (string): Shopee's unique identifier for the package under an order.
response (object): Detail informations you are querying.
  first_mile_tracking_number (string): The first mile tracking number.
  order_list (object[]): The binding result list of each order.
    order_sn (string): Shopee's unique identifier for an order.
    package_number (string): Shopee's unique identifier for the package under an order.
    fail_error (string): Indicate error type if one element hit error.
    fail_message (string): Indicate error details if one element hit error.

## Response Sample

```json
{
    "request_id": "XaGzWciZTDGoPrbfptSparmIwYkUycPb",
    "error": "firstmile.batch_api_all_failed",
    "message": "All failed, please check result_list for detail",
    "response": {
        "first_mile_tracking_number": "CNF918114805245200519",
        "order_list": [
            {
                "order_sn": "2004239MRBBFPJ",
                "fail_message": "The status of order(order_sn: 2004239MRBBFPJ) is invalid.",
                "fail_error": "firstmile.invalid_order_status"
            },
            {
                "order_sn": "20042025DAD68U",
                "package_number": "2332058284081153446",
                "fail_message": "Inner error, please try later. [4]",
                "fail_error": "error_network"
            }
        ]
    },
    "warning": [
        {
            "order_sn": "2004239MRBBFPJ"
        },
        {
            "order_sn": "20042025DAD68U",
            "package_number": "2332058284081153446"
        }
    ]
}
```
