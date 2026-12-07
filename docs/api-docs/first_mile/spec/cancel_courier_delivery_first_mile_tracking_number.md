# v2.first_mile.cancel_courier_delivery_first_mile_tracking_number

method: POST  path: /api/v2/first_mile/cancel_courier_delivery_first_mile_tracking_number

## Request Parameters

- binding_id (string) REQUIRED
  sample: DCN247547439397PU

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  binding_id (string): <p>Binding ID</p>
  unbinded_order_list (object[]): 
    order_sn (string): <p>Shopee's unique identifier for an order.</p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.</p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"request_id": "-",
	"response": {
		"binding_id": "-",
		"unbinded_order_list": [
			{
				"order_sn": "-",
				"package_number": "-"
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/first_mile/cancel_courier_delivery_first_mile_tracking_number?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"binding_id\": \"DCN247547439397PU\"
}")
.asString();
```
