# v2.logistics.get_booking_tracking_info

method: GET  path: /api/v2/logistics/get_booking_tracking_info

## Request Parameters

- booking_sn (string) REQUIRED
  sample: 201201E81SYYKE
  desc: <p>Shopee's unique identifier for a booking.<br /></p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): <p>Detail informations you are querying.<br /></p>
  booking_sn (string): <p>Shopee's unique identifier for a booking.<br /></p>
  logistics_status (string): <p>The Shopee logistics status for the booking. Applicable values.<br /></p><p>LOGISTICS_REQUEST_CREATED:booking arrange
  tracking_info (object[]): <p>The tracking info of the booking.<br /></p>
    update_time (timestamp): <p>The time when logistics info has been updated.<br /></p>
    description (string): <p>The description of booking logistics tracking info.logistics_status<br /></p>
    logistics_status (string): <p>The Shopee logistics status for the booking.&nbsp;</p><p>TrackingLogisticsStatus:<br /></p><p>INITIAL</p><p>ORDER_INI

## Response Sample

```json
{
	"request_id": "862fc4d77de74edf9bf045c7650f1988",
	"error": "error_auth",
	"message": "Invalid access_token.",
	"response": {
		"booking_sn": "201214JASXYXY6",
		"logistics_status": "LOGISTICS_REQUEST_CREATED",
		"tracking_info": [
			{
				"update_time": 1587375600,
				"description": "Your parcel is ready to ship from the seller",
				"logistics_status": "PICKED_UP"
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.uat.shopeemobile.com/api/v2/logistics/get_booking_tracking_info?access_token=access_token&booking_sn=201201E81SYYKE&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
