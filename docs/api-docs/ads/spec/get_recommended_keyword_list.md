# v2.ads.get_recommended_keyword_list

method: GET  path: /api/v2/ads/get_recommended_keyword_list

## Request Parameters

- item_id (int32) REQUIRED
  sample: 1111
  desc: <p>Shopee's unique identifier for an item.<br /></p>
- input_keyword (string) REQUIRED
  sample: keyword
  desc: <p>The keyword seller typed in the manually add keyword window.<br /></p>

## Response Parameters

error (string): <p>Error code, empty when no error returned<br /></p>
message (string): <p>error description<br /></p>
warning (string): <p>If some data cannot respond normally, set the warning<br /></p>
request_id (string): <p>request id is unique for each request<br /></p>
response (object): <p>response body<br /></p>
  item_id (int32): <p>Shopee's unique identifier for an item.<br /></p>
  input_keyword (string): <p>The keyword seller typed in the manually add keyword window.<br /></p>
  suggested_keywords (object[]): <p>Suggested keywords recommended from product.<br /></p>
    keyword (string): <p>Keyword value</p><p>(Only return the highly recommended keywords, will be sightly different from Seller Center)</p>
    quality_score (int32): <p>This is a measure of how attractive your ad is and its relevance to the keyword. The higher the quality score, the hi
    search_volume (int32): <p>The number of times the keyword has been searched on Shopee in the last 30 days. The larger the search volume, the mo
    suggested_bid (float): <p>This is bid price suggested by Shopee algorithm for the keyword in local currency.<br /></p>

## Response Sample

```json
{
	"request_id": "6f235f4a343e4feb8a9ed74c439f6663",
	"response": {
		"item_id": 1111,
		"input_keyword": "keyword",
		"suggested_keywords": [
			{
				"keyword": "keyword",
				"quality_score": 8,
				"search_volume": 1234,
				"suggested_bid": 12.34
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://open.admin.uat.shopee.io/api/v2/ads/get_keyword_rcmd_keyword?access_token=access_token&input_keyword=keyword&item_id=1111&partner_id=partner_id&shop_id=12312&sign=sign&timestamp=timestamp")
.asString();
```
