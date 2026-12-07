# v2.ams.batch_get_products_suggested_rate

method: GET  path: /api/v2/ams/batch_get_products_suggested_rate

## Request Parameters

- item_id_list (string) REQUIRED
  sample: 1,12,123
  desc: <p>The list of item_id, different item id should be split by comma and at most 20 items</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  rates (object[]): 
    item_id (int64): <p>Item ID</p>
    min_rate (float): <p>Minimum suggested commission rate, 1.1 means 1.1%, support two decimal places</p>
    max_rate (float): <p>Maximum suggested commission rate,&nbsp;1.2 means 1.2%, support two decimal places</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"rates": [
			{
				"item_id": 123,
				"min_rate": 1.1,
				"max_rate": 1.2
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/batch_get_products_suggested_rate?access_token=access_token&item_id_list=1%2C12%2C123&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
