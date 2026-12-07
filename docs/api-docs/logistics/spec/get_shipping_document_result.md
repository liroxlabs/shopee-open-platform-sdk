# v2.logistics.get_shipping_document_result

method: POST  path: /api/v2/logistics/get_shipping_document_result

## Request Parameters

- order_list (object[]) REQUIRED
  desc: The list of orders, limit [1,50]
    - order_sn (string) REQUIRED
      sample: 201118BCKPJQQ8
      desc: Shopee's unique identifier for an order.
    - package_number (string) REQUIRED
      sample: 2485710696837122445
      desc: Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there is't a package number.
    - shipping_document_type (string) REQUIRED
      sample: NORMAL_AIR_WAYBILL
      desc: <p>The type of shipping document. Available values: NORMAL_AIR_WAYBILL, THERMAL_AIR_WAYBILL, NORMAL_JOB_AIR_WAYBILL, THERMAL_JOB_AIR_WAYBILL, THERMAL_

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (object[]): Indicate warning message you should take care.
  order_sn (string): Shopee's unique identifier for an order.
  package_number (string): Shopee's unique identifier for the package under an order.
response (object): Detail informations you are querying.
  result_list (object[]): The result data list of the API response.
    order_sn (string): Shopee's unique identifier for an order.
    package_number (string): Shopee's unique identifier for the package under an order.
    status (string): The status of the shipping document task you querying with order_sn. Available values: READY， FAILED， PROCESSING
    fail_error (string): Indicate error type if one element hit error.
    fail_message (string): Indicate error details if one element hit error.

## Response Sample

```json
{
  "message": "",
  "warning": [
    {
      "order_sn": "210129H577K4AM",
      "package_number": "2537712267513857625"
    }
  ],
  "request_id": "2028925e9f1440a3b8f9c3f8f21dee8d",
  "response": {
    "result_list": [
      {
        "status": "READY",
        "order_sn": "210129H5A7WVSE",
        "package_number": "2537708677189632625"
      },
      {
        "status": "READY",
        "order_sn": "210129H5A7WVSE",
        "package_number": "2537708677189633625"
      },
      {
        "fail_message": "The package can not print now, please create shipping document first.Detail: order_sn",
        "order_sn": "210129H577K4AM",
        "fail_error": "logistics.shipping_document_should_print_first",
        "package_number": "2537712267513857625"
      }
    ]
  },
  "error": ""
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/get_shipping_document_result?sign=sign&access_token=access_token&timestamp=timestamp&shop_id=shop_id&partner_id=partner_id")
.header("Content-Type","application/json")
.body("{
   \"order_list\": [
      {
         \"order_sn\": \"201118BCKPJQQ8\",
         \"package_number\": \"2485710696837122445\",
         \"shipping_document_type\": \"NORMAL_AIR_WAYBILL\"
      }
   ]
}")
.asString();
```
