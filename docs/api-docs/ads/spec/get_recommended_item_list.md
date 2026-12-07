# v2.ads.get_recommended_item_list

method: GET  path: /api/v2/ads/get_recommended_item_list

## Request Parameters


## Response Parameters

error (string): <p>Error code, empty when no error returned<br /></p>
message (string): <p>error description<br /></p>
warning (string): <p>If some data cannot respond normally, set the warning<br /></p>
request_id (string): <p>request id is unique for each request<br /></p>
response (object[]): <p>response body<br /></p>
  item_id (int32): <p>Recommended SKU's item id<br /></p>
  item_status_list (string[]): <p>This is param to indicate the status of items, so sellers can know whether an item is eligible for ads or not.<br /><
  sku_tag_list (string[]): <p>The&nbsp;corresponding tag (or tags) that belong to item_id, sequences follow as best selling&gt;best ROI&gt;top sear
  ongoing_ad_type_list (string[]): <p>Current status of the ad on this item. For example- no ongoing promotion, search ads, discovery ads, boost ads<br /><

## Response Sample

```json
{
	"request_id": "6f235f4a343e4feb8a9ed74c439f6663",
	"response": [
		{
			"item_id": 1234,
			"item_status_list": [
				"blocked"
			],
			"sku_tag_list": [
				"best selling"
			],
			"ongoing_ad_type_list": [
				"search ads",
				"discovery ads"
			]
		}
	]
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://open.admin.uat.shopee.io/api/v2/ads/get_rcmd_item_list?access_token=access_token&partner_id=partner_id&shop_id=12312&sign=sign&timestamp=timestamp")
.asString();
```
