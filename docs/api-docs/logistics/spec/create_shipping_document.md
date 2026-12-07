# v2.logistics.create_shipping_document

method: POST  path: /api/v2/logistics/create_shipping_document

## Request Parameters

- order_list (object[]) REQUIRED
  desc: The list of order you want to create shipping document. limit [1, 50]
    - order_sn (string) REQUIRED
      sample: 201118BCKPJQQ8
      desc: Shopee's unique identifier for an order.
    - package_number (string) REQUIRED
      sample: 2485710696837122445
      desc: Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there is not a package number.
    - tracking_number (string) REQUIRED
      sample: SPXID02742637123B
      desc: The tracking number of order. Required except for the channel allow print before arrange shipment.
    - shipping_document_type (string) REQUIRED
      sample: NORMAL_AIR_WAYBILL
      desc: <p>The type of shipping document. Available values: NORMAL_AIR_WAYBILL, THERMAL_AIR_WAYBILL, NORMAL_JOB_AIR_WAYBILL, THERMAL_JOB_AIR_WAYBILL,&nbsp;THE

## Response Parameters

request_id (string): The identifier of the API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (object[]): Indicate warning message you should take care.
  order_sn (string): Shopee's unique identifier for an order.
  package_number (string): Shopee's unique identifier for the package under an order.
response (object): Detail informations you are querying.
  result_list (object[]): The list of the result data.
    order_sn (string): Shopee's unique identifier for an order.
    package_number (string): Shopee's unique identifier for the package under an order.
    fail_error (string): Indicate error type if one element hit error.
    fail_message (string): Indicate error details if one element hit error.

## Response Sample

```json
{
    "error":"",
    "message":"",
    "response":{
        "result_list":[
            {
                "order_sn":"22112899JG5XGU"
            }
        ]
    },
    "warning":null,
    "request_id":"80e9644be9c077bec9f89a762e2ea120"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://open.admin.shopee.io/api/v2/logistics/create_shipping_document?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"order_list\": [
      {
         \"order_sn\": \"201118BCKPJQQ8\",
         \"package_number\": \"2485710696837122445\",
         \"shipping_document_type\": \"NORMAL_AIR_WAYBILL\",
         \"tracking_number\": \"SPXID02742637123B\"
      }
   ]
}")
.asString();
```
