# v2.first_mile.get_courier_delivery_channel_list

method: GET  path: /api/v2/first_mile/get_courier_delivery_channel_list

## Request Parameters

- region (string) REQUIRED
  sample: CN
  desc: <p>Use this field to specify the region you want to ship parcel. Available value: CN</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  logistics_channel_list (object[]): 
    logistics_product_id (int64): <p>The identity of logistics product ID:&nbsp;</p><p>1010003: kuaidi100 to C</p><p>1010004:&nbsp;kuaidi100 prepaid(MP)</
    logistics_product_name (string): <p>The name of logistics product ID:&nbsp;</p><p>- kuaidi100 to C</p><p>- kuaidi100 prepaid(MP)</p>
    courier_list (object[]): 
      courier_name (string): <p>The name of the courier.<br /></p>
      courier_service_id (string): <p>The identity of the service provided by courier.<br /></p>
      courier_service_name (string): <p>The name of the service provided by courier.<br /></p>
      courier_code (string): <p>The code of the courier.</p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"request_id": "-",
	"response": {
		"logistics_channel_list": [
			{
				"logistics_product_id": 1010003,
				"logistics_product_name": "kuaidi100 to C",
				"courier_list": [
					{
						"courier_name": "德邦快递",
						"courier_service_id": "LCN80001",
						"courier_service_name": "德邦快递",
						"courier_code": "JD"
					}
				]
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/first_mile/get_courier_delivery_channel_list?access_token=access_token&partner_id=partner_id&region=CN&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
