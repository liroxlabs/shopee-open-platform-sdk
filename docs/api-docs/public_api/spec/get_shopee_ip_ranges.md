# v2.public.get_shopee_ip_ranges

method: GET  path: /api/v2/public/get_shopee_ip_ranges

## Request Parameters


## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
ip_list (string[]): <p>IP address ranges of Shopee</p>

## Response Sample

```json
{
	"request_id": "a3a4277823b1019960cc92cfd972c506",
	"error": "-",
	"message": "-",
	"ip_list": [
		"1.1.1.1/24",
		"2.2.2.212/24"
	]
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/public/get_shopee_ip_ranges?partner_id=partner_id&sign=sign&timestamp=timestamp")
.asString();
```
