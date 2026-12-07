# v2.first_mile.bind_courier_delivery_first_mile_tracking_number

method: POST  path: /api/v2/first_mile/bind_courier_delivery_first_mile_tracking_number

## Request Parameters

- shipment_method (string) REQUIRED
  sample: courier_delivery
  desc: <p>The shipment method for generate and bind orders. Available value:&nbsp;courier_delivery.<br /></p>
- binding_id (string) REQUIRED
  sample: DCN247547439397PU
  desc: <p>If using courier_delivery as the shipment method, the "binding_id" field should pass the value generated from&nbsp;v2.first_mile.generate_and_bind_
- order_list (object[]) REQUIRED
  desc: <p>The list of order_sn. You can specify up to 50 order_sns in this call.&nbsp;One fm_tn maximum number of total bind orders is 10000.<br /></p>
    - order_sn (string) REQUIRED
      sample: 2410106R7DE3BX
      desc: <p>Shopee's unique identifier for an order.<br /></p>
    - package_number (string) REQUIRED
      desc: <p>Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there isn't a package number.<br /></

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  binding_id (string): <p>Binding ID<br /></p>
  success_list (object[]): 
    order_sn (string): <p>Shopee's unique identifier for an order.<br /></p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.<br /></p>
  fail_list (object[]): 
    order_sn (string): <p>Shopee's unique identifier for an order.<br /></p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.<br /></p>
    fail_error (string): <p>Indicate error type if one element hit error.<br /></p>
    fail_message (string): <p>Indicate error details if one element hit error.<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "317a860d24f7d1b81a941ef69e6f4300:040000adff1a0067:0300023c865b00dd",
    "response": {
        "binding_id": "DCN247547439397PU",
        "success_list": [
            {
                "order_sn": "2410106R7DE3BX",
                "package_number": "OFG182232177201507"
            }
        ],
        "fail_list": [
            {
                "order_sn": "2004239MRBBFPJ",
                "package_number": "",
                "fail_error": "firstmile.invalid_order_status",
                "fail_message": "The status of order(order_sn: 2004239MRBBFPJ) is invalid."
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/first_mile/bind_courier_delivery_first_mile_tracking_number?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"binding_id\": \"DCN249601021852HU\",
   \"order_list\": [
      {
         \"order_sn\": \"2410106R7DE3BX\",
         \"package_number\": \"-\"
      },
      {
         \"order_sn\": \"2004239MRBBFPJ\",
         \"package_number\": \"-\"
      }
   ],
   \"shipment_method\": \"courier_delivery\"
}")
.asString();
```
