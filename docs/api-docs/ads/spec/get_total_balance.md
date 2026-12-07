# v2.ads.get_total_balance

method: GET  path: /api/v2/ads/get_total_balance

## Request Parameters


## Response Parameters

error (string): <p>Error code, empty when no error returned<br /></p>
message (string): <p>error description<br /></p>
warning (string): <p>If some data cannot respond normally, set the warning<br /></p>
request_id (string): <p>request id is unique for each request<br /></p>
response (object): <p>response body<br /></p>
  data_timestamp (timestamp): <p>This is param to indicate the time of the snapshot of total balance<br /></p>
  total_balance (float): <p>This is seller's ads credit balance, including paid credits and free credits.<br /></p>

## Response Sample

```json
{
	"request_id": "6f235f4a343e4feb8a9ed74c439f6663",
	"error": "",
	"response": {
		"data_timestamp": 1689052069,
		"total_balance": 123.55
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://open.admin.uat.shopee.io/api/v2/ads/get_total_balance?access_token=access_token&partner_id=partner_id&shop_id=12312&sign=sign&timestamp=timestamp")
.asString();
```
