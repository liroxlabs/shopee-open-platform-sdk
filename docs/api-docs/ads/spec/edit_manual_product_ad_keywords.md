# v2.ads.edit_manual_product_ad_keywords

method: POST  path: /api/v2/ads/edit_manual_product_ad_keywords

## Request Parameters

- reference_id (string) REQUIRED
  sample: asdf-1234-qwerty
  desc: <p>A random string used to prevent duplicate ads. If an ads is created successfully, subsequent request using the same reference id will fail<br /></p
- campaign_id (int64) REQUIRED
  sample: 112233
  desc: <p>The unique identifier for a campaign<br /></p>
- selected_keywords (object[]) REQUIRED
  desc: <p>selected keywords, required for manual bidding mode.</p>
    - edit_action (string) REQUIRED
      sample: add
      desc: <p>The update behaviours such as "add", "delete", "restore", "change_bid_price", "change_match_type"<br /></p>
    - keyword (string) REQUIRED
      sample: apple
      desc: <p>bid keyword for each campaign</p>
    - match_type (string) REQUIRED
      sample: exact
      desc: <p>exact, broad; required if changing match type<br /></p>
    - bid_price_per_click (float) REQUIRED
      sample: 11.20
      desc: <p>the bid price of keyword; required if changing bid price</p>

## Response Parameters

error (string): <p>Error code, empty when no error returned<br /></p>
message (string): <p>error description<br /></p>
warning (string): <p>If some data cannot respond normally, set the warning<br /></p>
request_id (string): <p>request id is unique for each request<br /></p>
response (object[]): <p>response body<br /></p>
  campaign_id (int64): <p>The unique identifier for a campaign<br /></p>
  failed_edits (object[]): <p>failed edits are mentioned here</p>
    keyword (string): <p>keyword that failed to update</p>
    error (string): <p>Error code</p>
    message (string): <p>error description</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"warning": "",
	"request_id": "6f235f4a343e4feb8a9ed74c439f6663",
	"response": [
		{
			"campaign_id": 123,
			"failed_edits": [
				{
					"keyword": "keyword",
					"error": "",
					"message": ""
				}
			]
		}
	]
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.test.shopeemobile.com/api/v2/ads/edit_manual_product_ad_keywords?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"campaign_id\": 112233,
   \"reference_id\": \"asdf-1234-qwerty\",
   \"selected_keywords\": [
      {
         \"bid_price_per_click\": 11.2,
         \"edit_action\": \"add\",
         \"keyword\": \"apple\",
         \"match_type\": \"exact\"
      }
   ]
}")
.asString();
```
