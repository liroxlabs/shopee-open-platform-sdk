# v2.returns.accept_offer

method: POST  path: /api/v2/returns/accept_offer

## Request Parameters

- return_sn (string) REQUIRED
  sample: 211101140608253
  desc: The serial number of return.

## Response Parameters

request_id (string): The identifier for an API request for error tracking
error (string): The error code
message (string): The error description
response (object): 
  return_sn (string): <p>The serial number of return.</p>

## Response Sample

```json
{
	"request_id": "772aff4cd09f4f649e32efa36d4546fd",
	"error": " ",
	"message": " ",
	"response": {
		"return_sn": "211101140608253"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.uat.shopeemobile.com/api/v2/returns/accept_offer?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"return_sn\": \"211101140608253\"
}")
.asString();
```
