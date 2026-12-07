# v2.product.set_item_tenure_info

method: POST  path: /api/v2/product/set_item_tenure_info

## Request Parameters

- item_id (int64) REQUIRED
  sample: 123456789
  desc: <p>ID of item which need change tenure.</p>
- tenure_key (int32) REQUIRED
  sample: 3
  desc: <p>Indicate whether change item sspl tenure, if not pass this field, will not update item sspl tenure.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  item_id (int64): <p>Return success update item_id.</p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "7b9da0c6926642199c33ee9dd3a266f5",
	"response": {
		"item_id": 123456789
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/product/set_item_tenure_info?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"item_id\": 123456789,
   \"opt_out\": true,
   \"tenure_key\": 1
}")
.asString();
```
