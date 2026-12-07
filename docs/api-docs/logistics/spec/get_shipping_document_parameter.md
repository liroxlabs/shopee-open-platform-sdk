# v2.logistics.get_shipping_document_parameter

method: POST  path: /api/v2/logistics/get_shipping_document_parameter

## Request Parameters

- order_list (object[]) REQUIRED
  desc: The list of orders you want to get. limit [1,50]
    - order_sn (string) REQUIRED
      sample: 201201E81SYYKE
      desc: Shopee's unique identifier for an order.
    - package_number (string) REQUIRED
      sample: 60489687088750
      desc: Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there is't a package number.

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (object[]): Indicate warning message you should take care.
  order_sn (string): Shopee's unique identifier for an order.
  package_number (string): Shopee's unique identifier for the package under an order.
response (object): Detail informations you are querying.
  result_list (object[]): The list of the result data.
    order_sn (string): Shopee's unique identifier for an order.
    package_number (string): Shopee's unique identifier for the package under an order.
    suggest_shipping_document_type (string): The shipping document type Shopee suggests. If you don't select any shipping document type, Shopee will use this as defa
    selectable_shipping_document_type (string[]): The shipping document type you can select of this order.
    fail_error (string): Indicate error type if one element hit error.
    fail_message (string): Indicate error details if one element hit error.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "response": {
        "result_list": [
            {
                "order_sn": "201201E81SYYKE",
                "package_number": "60489687088750",
                "suggest_shipping_document_type": "THERMAL_AIR_WAYBILL",
                "selectable_shipping_document_type": [
                    "THERMAL_AIR_WAYBILL"
                ]
            },
            {
                "order_sn": "201201V81SYYDG",
                "fail_error": "logistics.order_not_exist",
                "fail_message": "The order_sn 201201V81SYYDG you provided is not exist. Please check"
            }
        ]
    },
    "warning": [
        {
            "order_sn": "201201V81SYYDG"
        }
    ],
    "request_id": "8412939d0fbd48c9a548fba4b710a7f6"
}
```
