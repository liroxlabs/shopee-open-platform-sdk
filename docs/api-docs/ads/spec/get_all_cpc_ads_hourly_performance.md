# v2.ads.get_all_cpc_ads_hourly_performance

method: GET  path: /api/v2/ads/get_all_cpc_ads_hourly_performance

## Request Parameters

- performance_date (string) REQUIRED
  sample: 17-03-2021
  desc: <p>This is the parameter of the single date on which requester wants to check the hourly performance. Date in DD-MM-YYYY format.<br /></p>

## Response Parameters

error (string): <p>Error code, empty when no error returned<br /></p>
message (string): <p>error description<br /></p>
warning (string): <p>If some data cannot respond normally, set the warning<br /></p>
request_id (string): <p>request id is unique for each request<br /></p>
response (object[]): <p>response body<br /></p>
  hour (int32): <p>This is the parameter to indicate each hour the performance record belongs to.<br /></p>
  date (string): <p>This is the parameter to indicate which date the performance record belongs to.<br /></p>
  impression (int32): <p>Number of times buyers see ads<br /></p>
  clicks (int32): <p>Total number of clicks on the Ad<br /></p>
  ctr (float): <p>Ctr, click-through rate measures how often shoppers who see an ad end up clicking it. CTR = Clicks / Impressions<br /
  direct_order (int32): <p>Buyer place an order within 7 days after clicking on the ads (item gets purchased from the clicked ads).<br /></p><p>
  broad_order (int32): <p>Buyer place an order within 7 days after clicking on the ads; (the item gets purchased as long as there are other ite
  direct_conversions (float): <p>Ad orders / total number of clicks on the Ad. (item gets purchased from the clicked ads.)<br /></p><p><u>Please kindl
  broad_conversions (float): <p>Ad orders / total number of clicks on the Ad. (the item gets purchased as long as there are other items from the same
  direct_item_sold (int32): <p>item sold within 7 days after clicking on the ads. (item gets purchased from the clicked ads.)<br /></p>
  broad_item_sold (int32): <p>item sold within 7 days after clicking on the ads.(the item gets purchased as long as there are other items from the 
  direct_gmv (float): <p>Total sales generated from Ad over a certain time frame Typically 7 days. (item gets purchased from the clicked ads.)
  broad_gmv (float): <p>Total sales generated from Ad over a certain time frame (the item gets purchased as long as there are other items fro
  expense (float): <p>Ad Expenditure<br /></p>
  cost_per_conversion (float): <p>(Cost Per Conversion) Ad's average cost per sales conversion<br /></p>
  direct_roas (float): <p>Ad GMV/Ad Expenditure. (item gets purchased from the clicked ads.)<br /></p>
  broad_roas (float): <p>Ad GMV/Ad Expenditure. (the item gets purchased as long as there are other items from the same shops got click.)<br /

## Response Sample

```json
{
	"request_id": "6f235f4a343e4feb8a9ed74c439f6663",
	"response": [
		{
			"hour": 13,
			"date": "17-03-2021",
			"impression": 123456,
			"clicks": 123456,
			"ctr": 1.23,
			"direct_order": 123456,
			"broad_order": 123456,
			"direct_conversions": 1.23,
			"broad_conversions": 1.23,
			"direct_item_sold": 123,
			"broad_item_sold": 123,
			"direct_gmv": 1.23,
			"broad_gmv": 1.23,
			"expense": 1.23,
			"cost_per_conversion": 1.23,
			"direct_roas": 1.23,
			"broad_roas": 1.23
		}
	]
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://open.admin.uat.shopee.io/api/v2/ads/get_all_cpc_ads_hourly_performance?access_token=access_token&partner_id=partner_id&performance_date=17-03-2021&shop_id=12312&sign=sign&timestamp=timestamp")
.asString();
```
