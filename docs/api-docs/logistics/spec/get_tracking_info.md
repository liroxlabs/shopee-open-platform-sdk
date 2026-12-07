# v2.logistics.get_tracking_info

method: GET  path: /api/v2/logistics/get_tracking_info

## Request Parameters

- order_sn (string) REQUIRED
  sample: 2409177JCSRTEU
  desc: <p>Shopee's unique identifier for an order.</p>
- package_number (string) REQUIRED
  desc: <p>Shopee's unique identifier for the package under an order. You shouldn't fill the field with empty string when there is a package number.</p>

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  order_sn (string): Shopee's unique identifier for an order.
  package_number (string): Shopee's unique identifier for the package under an order.
  logistics_status (string): <p>The logistics status for the order. Applicable values: See Data Definition- LogisticsStatus.</p>
  tracking_info (object[]): The tracking info of the order.
    update_time (timestamp): <p>The time when the logistics&nbsp;tracking info is updated.</p>
    description (string): <p>The description of the logistics tracking info.</p>
    logistics_status (string): <p>The logistics status for the order. Applicable values: See Data Definition- LogisticsStatus.</p>
    return_code (string): <p>The OTP generated after the parcel enters the RTS (Return to Seller) process. Sellers need to provide this OTP to the
  collection_pin_code (string): <p>[TW Only] The unique 6-digit PIN code for sellers to collect RTS (Return to Seller) parcels at service points. This f
  reversed_tracking_number (string): <p>The tracking number of the reversed logistics.</p><p><br /></p><p>Note: Only apply to the cross-border segment of fai
  reversed_courier_name (string): <p>The courier name of the reversed logistics.</p><p><br /></p><p>Note: Only apply to the cross-border segment of failed
  reversed_tracking_info (object[]): <p>The tracking information of the reversed logistics.</p><p><br /></p><p>Note: Only apply to the cross-border segment o
    update_time (int64): <p>The time when the reversed logistics&nbsp;tracking info is updated.</p>
    description (string): <p>The description of the reversed logistics tracking info.</p>

## Response Sample

```json
{
	"request_id": "e3e3e7f33c4d75f91fb48ecb41aa2a01:010003d71ed9e184:00000066cec6b739",
	"error": "-",
	"message": "-",
	"response": {
		"order_sn": "2409177JCSRTEU",
		"package_number": "-",
		"logistics_status": "LOGISTICS_DELIVERY_FAILED",
		"tracking_info": [
			{
				"update_time": 1726561500,
				"description": "包裹正退回物流中心",
				"logistics_status": "FAILED_DELIVERED",
				"return_code": "1234"
			}
		],
		"collection_pin_code": "562891",
		"reversed_tracking_number": "SG246907296501CU",
		"reversed_courier_name": "SPX Express",
		"reversed_tracking_info": [
			{
				"update_time": 1729842624,
				"description": "当地仓库已备货，包裹准备发运"
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/logistics/get_tracking_info?timestamp=timestamp&sign=sign&shop_id=shop_id&package_number=9000192023232&partner_id=partner_id&order_sn=201214JASXYXY6&access_token=access_token")
.asString();
```
