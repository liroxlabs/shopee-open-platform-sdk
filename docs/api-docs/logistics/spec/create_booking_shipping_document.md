# v2.logistics.create_booking_shipping_document

method: POST  path: /api/v2/logistics/create_booking_shipping_document

## Request Parameters

- booking_list (object[]) REQUIRED
  desc: <p>The list of bookings you want to get. limit [1,50]<br /></p>
    - booking_sn (string) REQUIRED
      sample: 201201E81SYYKE
      desc: <p>Shopee's unique identifier for a booking.<br /></p>
    - tracking_number (string) REQUIRED
      sample: SPXID02742637123B
      desc: <p>The tracking number of booking. Required except for the channel allow print before arrange shipment.<br /></p>
    - shipping_document_type (string) REQUIRED
      sample: NORMAL_AIR_WAYBILL
      desc: <p>The type of shipping document. Available values: NORMAL_AIR_WAYBILL,THERMAL_AIR_WAYBILL,NORMAL_JOB_AIR_WAYBILL,THERMAL_JOB_AIR_WAYBILL<br /></p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
warning (object[]): <p>Indicate warning message you should take care.<br /></p>
  booking_sn (string): <p>Shopee's unique identifier for a booking.<br /></p>
response (object): <p>Detail informations you are querying.<br /></p>
  result_list (object[]): <p>The list of the result data.<br /></p>
    booking_sn (string): <p>Shopee's unique identifier for a booking.<br /></p>
    fail_error (string): <p>Indicate error type if one element hit error.<br /></p>
    fail_message (string): <p>Indicate error details if one element hit error.<br /></p>

## Response Sample

```json
{
	"request_id": "a8e1b94f51d64540bf5762abe7783073",
	"error": "common.error_auth",
	"message": "Invalid access_token.",
	"warning": [
		{
			"booking_sn": "201201E81SYYKE"
		}
	],
	"response": {
		"result_list": [
			{
				"booking_sn": "201201E81SYYKE",
				"fail_error": "logistics.booking_not_exist",
				"fail_message": "The booking_sn 201201V81SYYDG you provided is not exist. "
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://open.admin.uat.shopee.io/api/v2/logistics/create_booking_shipping_document?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"booking_list\": [
      {
         \"booking_sn\": \"201201E81SYYKE\",
         \"shipping_document_type\": \"NORMAL_AIR_WAYBILL\",
         \"tracking_number\": \"SPXID02742637123B\"
      }
   ]
}")
.asString();
```
