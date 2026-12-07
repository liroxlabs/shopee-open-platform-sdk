# v2.ams.update_auto_add_new_product_setting

method: POST  path: /api/v2/ams/update_auto_add_new_product_setting

## Request Parameters

- open (boolean) REQUIRED
  sample: true
  desc: <p>Enable or disable auto-add new product, if true is passed, it means enabled, if false is passed, it means disabled</p>
- commission_rate (float) REQUIRED
  sample: 1.1
  desc: <p>Commission rate, 1.1 means 1.1%, support two decimal places</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/ams/update_auto_add_new_product_setting?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"commission_rate\": 1.1,
   \"open\": true
}")
.asString();
```
