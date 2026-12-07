# v2.ams.get_auto_add_new_product_toggle_status

method: GET  path: /api/v2/ams/get_auto_add_new_product_toggle_status

## Request Parameters


## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  is_open (boolean): <p>If auto-add new product is currently enabled</p>
  commission_rate (float): <p>Commission Rate, 1.11 means 1.11%, support two decimal places</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"is_open": true,
		"commission_rate": 1.11
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_auto_add_new_product_toggle_status?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
