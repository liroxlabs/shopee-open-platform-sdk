# v2.logistics.ship_order

method: POST  path: /api/v2/logistics/ship_order

## Request Parameters

- order_sn (string) REQUIRED
  sample: 201212DCXHJUIKJ
  desc: Shopee's unique identifier for an order.
- package_number (string) REQUIRED
  desc: Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there is't a package number.
- pickup (object) REQUIRED
  desc: Required parameter ONLY if get_shipping_parameter returns "pickup" under "info_needed". Developer should still include "pickup" field in the call even
    - address_id (int64) REQUIRED
      desc: The identity of address. Retrieved from v2.logistics.get_shipping_parameter.
    - pickup_time_id (string) REQUIRED
      desc: <p>The pickup time id. Retrieved from v2.logistics.get_shipping_parameter, you can only select one from the time_slot_list.&nbsp;</p><p><br /></p><p>S
    - tracking_number (string) REQUIRED
      desc: Need input this field when "tracking_number" is returned from "info_need". Please note that this tracking number is assigned by third-party shipping c
- dropoff (object) REQUIRED
  desc: Required parameter ONLY if get_shipping_parameter returns "dropoff" under "info_needed". Developer should still include "dropoff" field in the call ev
    - branch_id (int64) REQUIRED
      sample: 0
      desc: The identity of branch.
    - sender_real_name (string) REQUIRED
      desc: The real name of sender.
    - tracking_number (string) REQUIRED
      desc: Need input this field when "tracking_number" is returned from "info_need". Please note that this tracking number is assigned by third-party shipping c
    - slug (string) REQUIRED
      desc: The selected 3PL partner to drop-off parcels with.
- non_integrated (object) REQUIRED
  desc: Optional parameter when get_shipping_parameter returns "non-integrated" under "info_needed".
    - tracking_number (string) REQUIRED
      desc: Optional parameter for non-integrated channel order. The tracking number assigned by the shipping carrier for item shipment.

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
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/ship_order?partner_id=partner_id&sign=sign&access_token=access_token&timestamp=timestamp&shop_id=shop_id")
.header("Content-Type","application/json")
.body("{
   \"order_sn\": \"201212DCXHJUIKJ\",
   \"package_number\": \"\",
   \"pickup\": {
      \"address_id\": 0,
      \"pickup_time_id\": \"\",
      \"tracking_number\": \"\"
   }
}")
.asString();
```
