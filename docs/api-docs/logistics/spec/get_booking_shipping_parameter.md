# v2.logistics.get_booking_shipping_parameter

method: GET  path: /api/v2/logistics/get_booking_shipping_parameter

## Request Parameters

- booking_sn (string) REQUIRED
  sample: 201214JASXYXY6
  desc: <p>Shopee's unique identifier for a booking.<br /></p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): 
response (object): <p>Detail information you are querying.<br /></p>
  info_needed (object): <p>The parameters required based on each specific booking to Init. Must use the fields included under info_needed to cal
    dropoff (string[]): <p>Could contain 'branch_id', 'sender_real_name' or 'tracking_no'. If it contains 'branch_id', choose one to Init. If it
    pickup (string[]): <p>Could contain 'address_id' and 'pickup_time_id'. Choose one address_id and its corresponding pickup_time_id to Init. 
  pickup (object): <p>Logistics information for pickup mode booking.<br /></p>
    address_list (object[]): <p>List of available pickup address info.<br /></p>
      address_id (int64): <p>The identity of address.<br /></p>
      region (string): <p>The region of specify address.<br /></p>
      state (string): <p>The state of specify address.<br /></p>
      city (string): <p>The city of specify address.<br /></p>
      district (string): <p>The district of specify address.<br /></p>
      town (string): <p>The town of specify address.<br /></p>
      address (string): <p>The address description of specify address.<br /></p>
      zipcode (string): <p>The zipcode of specify address.<br /></p>
      address_flag (string[]): <p>The flag of shop address, applicable values: default_address, pickup_address, return_address, current_address(only fo
      time_slot_list (object[]): <p>List of pickup_time information corresponding to the address_id.<br /></p><p><br /></p><p>Some logistics channels may
        date (timestamp): <p>The date of pickup time. In timestamp.<br /></p>
        time_text (string): <p>The text description of pickup time. Only applicable for certain channels.<br /></p>
        pickup_time_id (string): <p>The identity of pickuptime.<br /></p>
        flags (string[]): <p>This field will have the value&nbsp;<font color="#c24f4a"><b>“recommended”</b></font>&nbsp;for the time slot that Sho
        error (string): <p>return if error getting pickup time, otherwise omitted<br /></p>
        msg (string): <p>return if error getting pickup time, otherwise omitted<br /></p>

## Response Sample

```json
{
	"request_id": "2880a5a28510424eaa3288fd941fae2c",
	"error": "error_auth",
	"message": "Invalid access_token.",
	"response": {
		"info_needed": {
			"dropoff": [],
			"pickup": [
				"address_id",
				"pickup_time_id"
			]
		},
		"pickup": {
			"address_list": [
				{
					"region": "SG",
					"state": "Sarawak",
					"city": "-",
					"district": "-",
					"town": "haha",
					"address": "-",
					"zipcode": "50003",
					"address_flag": [
						"-"
					],
					"time_slot_list": [
						{
							"date": 1718341672250,
							"time_text": "-",
							"pickup_time_id": "-",
							"error": "-",
							"msg": "-"
						}
					]
				}
			]
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://open.admin.uat.shopee.io/api/v2/logistics/get_booking_shipping_parameter?access_token=access_token&booking_sn=201214JASXYXY6&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
