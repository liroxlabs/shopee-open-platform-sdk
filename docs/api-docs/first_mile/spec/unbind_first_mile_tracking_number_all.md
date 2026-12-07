# v2.first_mile.unbind_first_mile_tracking_number_all

method: POST  path: /api/v2/first_mile/unbind_first_mile_tracking_number_all

## Request Parameters

- order_list (object[]) REQUIRED
  desc: <p>The list of order info you want to unbind from the first mile tracking number or binding ID.&nbsp;You can specify up to 50 order_sns in this call.<
    - order_sn (string) REQUIRED
      sample: 2410215AMTPJ2N
      desc: <p>Shopee's unique identifier for an order.<br /></p>
    - package_number (string) REQUIRED
      sample: OFG183183235200317
      desc: <p>Shopee's unique identifier for the package under an order. You should fill the field with empty string when there isn't a package number.<br /></p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  success_list (object[]): 
    order_sn (string): <p>Shopee's unique identifier for an order.<br /></p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.<br /></p>
    binding_id (string): <p>Binding ID</p>
    first_mile_tracking_number (string): <p>The generated first-mile tracking number, value might be blank.</p>
  fail_list (object[]): 
    order_sn (string): <p>Shopee's unique identifier for an order.</p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.</p>
    fail_error (string): <p>Indicate error type if one element hit error.</p>
    fail_message (string): <p>Indicate error details if one element hit error.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "317a860d25217b426a2a2a47620f8100:0400002d79713fe6:0300025bf1aabf2a",
    "response": {
        "success_list": [
            {
                "order_sn": "2410215AMTPJ2N",
                "package_number": "OFG183183235200317",
                "binding_id": "DCN240065737910MU",
                "first_mile_tracking_number": ""
            }
        ],
        "fail_list": [
            {
                "order_sn": "241023AX7W8DMY",
                "package_number": "OFG173184901200180",
                "fail_error": "firstmile.order_not_exist",
                "fail_message": "Order is not exist."
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/first_mile/unbind_first_mile_tracking_number_all?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"order_list\": [
      {
         \"order_sn\": \"2410215AMTPJ2N\",
         \"package_number\": \"OFG183183235200317\"
      },
      {
         \"order_sn\": \"241023AX7W8DMY\",
         \"package_number\": \"OFG173184901200180\"
      }
   ]
}")
.asString();
```
