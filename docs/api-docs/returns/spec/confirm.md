# v2.returns.confirm

method: POST  path: /api/v2/returns/confirm

## Request Parameters

- return_sn (string) REQUIRED
  sample: 200203171852695
  desc: The serial number of return.

## Response Parameters

request_id (string): The identifier for an API request for error tracking
error (string): error code
message (string): error description
response (object): 
  return_sn (string): The identifier for an API request for error tracking

## Response Sample

```json
{
	"request_id": "33e099960cdf420393ca5d5c35016f6d",
	"error": " ",
	"message": " ",
	"response": {
		"return_sn": "200203171852695"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/returns/confirm?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"return_sn\": \"200203171852695\"
}")
.asString();
```
