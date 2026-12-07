# v2.ads.get_product_level_campaign_id_list

method: GET  path: /api/v2/ads/get_product_level_campaign_id_list

## Request Parameters

- ad_type (string) REQUIRED
  sample: all
  desc: <p>Any of ["","all","auto","manual"]</p>
- offset (int64) REQUIRED
  sample: 0
  desc: <p>offset</p>
- limit (int64) REQUIRED
  sample: 5000
  desc: <p>limit</p>

## Response Parameters

error (string): <p>Error code, empty when no error returned<br /></p>
message (string): <p>error description<br /></p>
warning (string): <p>If some data cannot respond normally, set the warning<br /></p>
request_id (string): <p>request id is unique for each request<br /></p>
response (object): <p>response body<br /></p>
  shop_id (int64): <p>Shopee's unique identifier for a shop.<br /></p>
  region (string): <p>Region the shop belongs to</p>
  has_next_page (boolean): <p>there are more campaigns on next page</p>
  campaign_list (object[]): <p>the list of campaigns</p>
    ad_type (string): <p>auto/manual</p>
    campaign_id (int64): <p>the unique id per campaign</p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "6f235f4a343e4feb8a9ed74c439f6663",
	"response": {
                "shop_id": 1234,
		"region": "SG",
		"has_next_page": true,
		"campaign_list": [
			{
				"ad_type": "auto",
                                "campaign_id": 1234
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.uat.shopeemobile.com/api/v2/ads/get_product_level_campaign_id_list?access_token=access_token&ad_type=all&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
