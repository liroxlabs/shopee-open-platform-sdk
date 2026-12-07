# v2.logistics.update_shipping_order

method: POST  path: /api/v2/logistics/update_shipping_order

## Request Parameters

- order_sn (string) REQUIRED
  sample: 201214JASXYXY6
  desc: Shopee's unique identifier for an order.
- package_number (string) REQUIRED
  desc: Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there is't a package number.
- pickup (object) REQUIRED
  desc: Required parameter ONLY if GetParameterForInit returns "pickup" or if GetLogisticsInfo returns "pickup" under "info_needed" for the same order. Develo
    - address_id (int64) REQUIRED
      sample: 126194
      desc: The identity of address. Retrieved from get_shipping_parameter.
    - pickup_time_id (string) REQUIRED
      sample: 439291
      desc: The pickup time id. Retrieved from get_shipping_parameter.

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "3dad66f43b8447d282ae6da36626c6b7"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/update_shipping_order?partner_id=partner_id&sign=sign&access_token=access_token&timestamp=timestamp&shop_id=shop_id")
.header("Content-Type","application/json")
.body("{
   \"order_sn\": \"201214JASXYXY6\",
   \"package_number\": \"-\",
   \"pickup\": {
      \"address_id\": 126194,
      \"pickup_time_id\": \"439291\"
   }
}")
.asString();
```
