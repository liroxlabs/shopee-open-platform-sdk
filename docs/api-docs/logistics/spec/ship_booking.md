# v2.logistics.ship_booking

method: POST  path: /api/v2/logistics/ship_booking

## Request Parameters

- booking_sn (string) REQUIRED
  sample: 201214JASXYXY6
  desc: <p>Shopee's unique identifier for a booking.<br /></p>
- pickup (object) REQUIRED
  desc: <p>Required parameter ONLY if get_shipping_parameter returns "pickup" under "info_needed". Developer should still include "pickup" field in the call e
    - address_id (int64) REQUIRED
      desc: <p>The identity of address. Retrieved from v2.logistics.get_booking_shipping_parameter.<br /></p>
    - pickup_time_id (string) REQUIRED
      desc: <p>The pickup time id. Retrieved from v2.logistics.get_shipping_booking_parameter, you can only select one from the time_slot_list.<br /></p><p><br />
- dropoff (object) REQUIRED
  desc: <p>Required parameter ONLY if get_shipping_parameter returns "dropoff" under "info_needed". Developer should still include "dropoff" field in the call

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>

## Response Sample

```json
{
	"request_id": "2880a5a28510424eaa3288fd941fae2c",
	"error": "error_auth",
	"message": "Invalid access_token."
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://open.admin.uat.shopee.io/api/v2/logistics/ship_booking?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"booking_sn\": \"201214JASXYXY6\",
   \"dropoff\": {},
   \"pickup\": {
      \"pickup_time_id\": \"-\"
   }
}")
.asString();
```
