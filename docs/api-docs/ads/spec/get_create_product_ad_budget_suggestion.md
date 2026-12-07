# v2.ads.get_create_product_ad_budget_suggestion

method: GET  path: /api/v2/ads/get_create_product_ad_budget_suggestion

## Request Parameters

- reference_id (string) REQUIRED
  sample: asdf-1234-qwerty
  desc: <p>A random string used to prevent duplicate ads. If an ads is created successfully, subsequent request using the same reference id will fail<br /></p
- product_selection (string) REQUIRED
  sample: auto
  desc: <p>auto,manual - for Auto product ads or Manual Product Ads</p>
- campaign_placement (string) REQUIRED
  sample: all
  desc: <p>search, discovery, all<br /></p>
- bidding_method (string) REQUIRED
  sample: manual
  desc: <p>Bidding Method of product ad: auto, manual</p>
- enhanced_cpc (string) REQUIRED
  sample: true
  desc: <p>Enhanced CPC functionality toggle. Values supported "true"/"false". Mandatory for product_selection=manual, bidding_method=manual</p>
- discovery_ads_location_names (string) REQUIRED
  sample: daily_discover,you_may_also_like
  desc: <p>List of comma separated location values from: daily_discover, you_may_also_like.<br /></p><p>Mandatory for product_selection=manual, product_placem
- roas_target (float) REQUIRED
  sample: 1.2
  desc: <p>the ROAS target for each campaign with auto bidding. If 0, GMV Max / ROI feature is not enabled</p>
- item_id (int64) REQUIRED
  sample: 112233
  desc: <p>Product ID. Mandatory for product_selection=manual</p>

## Response Parameters

error (string): <p>Error code, empty when no error returned<br /></p>
message (string): <p>error description<br /></p>
warning (string): <p>If some data cannot respond normally, set the warning<br /></p>
request_id (string): <p>request id is unique for each request<br /></p>
response (object): <p>response body<br /></p>
  budget (object): <p>Budget data</p>
    recommended_budget (float): <p>Recommended Suggested Budget</p>
    min_budget (float): <p>Minimun&nbsp;Suggested Budget</p>
    max_budget (float): <p>Maximum&nbsp;Suggested Budget</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"warning": "",
	"request_id": "6f235f4a343e4feb8a9ed74c439f6663",
	"response": {
		"budget": {
			"recommended_budget": 20.5,
			"min_budget": 15.2,
			"max_budget": 30.1
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.test.shopeemobile.com/api/v2/ads/get_create_product_ad_budget_suggestion?access_token=access_token&bidding_method=manual&campaign_placement=all&discovery_ads_location_names=daily_discover%2Cyou_may_also_like&enhanced_cpc=true&item_id=112233&partner_id=partner_id&product_selection=auto&reference_id=asdf-1234-qwerty&roas_target=1.2&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
