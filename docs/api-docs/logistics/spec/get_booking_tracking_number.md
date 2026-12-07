# v2.logistics.get_booking_tracking_number

method: GET  path: /api/v2/logistics/get_booking_tracking_number

## Request Parameters

- booking_sn (string) REQUIRED
  sample: 201201E81SYYKE	
  desc: <p>Shopee's unique identifier for a booking.<br /></p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
tracking_number (string): <p>The tracking number of this booking.<br /></p>

## Response Sample

```json
{
	"request_id": "a8e1b94f51d64540bf5762abe7783073",
	"error": "common.error_auth",
	"message": "Invalid access_token.",
	"tracking_number": "MY200448706479IT"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://open.admin.uat.shopee.io/api/v2/logistics/get_booking_tracking_number?access_token=access_token&booking_sn=201201E81SYYKE%09&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
