# v2.ads.get_shop_toggle_info

method: GET  path: /api/v2/ads/get_shop_toggle_info

## Request Parameters


## Response Parameters

error (string): <p>Error code, empty when no error returned<br /></p>
message (string): <p>error description<br /></p>
warning (string): <p>If some data cannot respond normally, set the warning<br /></p>
request_id (string): <p>request id is unique for each request<br /></p>
response (object): <p>response body<br /></p>
  data_timestamp (timestamp): <p>Timestamp of data in response<br /></p>
  auto_top_up (boolean): <p>auto_top_up toggle on/off<br /></p>
  campaign_surge (boolean): <p>campaign_surge toggle on/off<br /></p>

## Response Sample

```json
{
	"request_id": "6f235f4a343e4feb8a9ed74c439f6663",
	"response": {
		"data_timestamp": 1689052069,
		"auto_top_up": true,
		"campaign_surge": false
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://open.admin.uat.shopee.io/api/v2/ads/get_shop_toggle_info?access_token=access_token&partner_id=partner_id&shop_id=12312&sign=sign&timestamp=timestamp")
.asString();
```
