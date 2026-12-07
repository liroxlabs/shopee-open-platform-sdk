# v2.ads.get_product_level_campaign_setting_info

method: GET  path: /api/v2/ads/get_product_level_campaign_setting_info

## Request Parameters

- info_type_list (string) REQUIRED
  sample: 1,2,3,4
  desc: <p>Info type values: 1.Common Info 2.Manual Bidding Info 3.Auto Bidding Info 4.Auto Product Ads Info</p>
- campaign_id_list (string) REQUIRED
  sample: 11111,22222,33333
  desc: <p>list of campaign ids comma separated (max 100 campaign ids)</p>

## Response Parameters

error (string): <p>Error code, empty when no error returned<br /></p>
message (string): <p>error description<br /></p>
warning (string): <p>If some data cannot respond normally, set the warning<br /></p>
request_id (string): <p>request id is unique for each request<br /></p>
response (object): <p>response body<br /></p>
  shop_id (int64): <p>Shopee's unique identifier for a shop.<br /></p>
  region (string): <p>Region the shop belongs to</p>
  campaign_list (object[]): <p>-</p>
    campaign_id (int64): <p>The unique ID per campaign</p>
    common_info (object): <p>common_info body</p>
      ad_type (string): <p>auto, manual<br /></p>
      ad_name (string): <p>the name of each ad</p>
      campaign_status (string): <p>ongoing, scheduled, ended, paused, deleted, closed<br /></p>
      bidding_method (string): <p>auto, manual<br /></p>
      campaign_placement (string): <p>search, discovery, all<br /></p>
      campaign_budget (float): <p>The budget per campaign. Please kindly note that if the campaign budget = 0, it means the budget set for this campaig
      campaign_duration (object): <p>the duration per campaign</p>
        start_time (int64): <p>The start date for each campaign. please kindly note that if this campaign is no end date, please pass today's date a
        end_time (int64): <p>the end date per campaign. please kindly note that if it's no limit, so you don't need pass anything and if it's unli
      item_id_list (int64[]): <p>List of unique identifiers for all products under this campaign. If the campaign is using auto product selection it c
    manual_bidding_info (object): <p>manual bidding info</p>
      enhanced_cpc (boolean): <p>Enhanced CPC functionality&nbsp;</p>
      selected_keywords (object[]): <p>selected keywords</p>
        keyword (string): <p>bid keywords for each campaign with search placement</p>
        status (string): <p>deleted, normal, reserved, blacklist&nbsp;<br /></p>
        match_type (string): <p>exact, broad<br /></p>
        bid_price_per_click (float): <p>the bid price&nbsp;</p>
      discovery_ads_locations (object[]): <p>the location settings&nbsp;</p>
        location (string): <p>daily_discover, you_may_also_like<br /></p>
        status (string): <p>toggle on or toggle off</p>
        bid_price (float): <p>bid price&nbsp;</p>
    auto_bidding_info (object): <p>bidding info</p>
      roas_target (float): <p>the ROAS target for each campaign with auto bidding</p>
    auto_product_ads_info (object[]): <p>selected products info</p>
      product_name (string): <p>the name of product</p>
      status (string): <p>learning, ongoing, paused, ended, unavailable<br /></p>
      item_id (int64): <p>Unique identifier for the product.</p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "6f235f4a343e4feb8a9ed74c439f6663",
	"response": {
		"shop_id": 121212,
		"region": "SG",
		"campaign_list": [
			{
				"campaign_id": 11111,
				"common_info": {
					"ad_type": "auto",
					"ad_name": "name",
					"campaign_status": "ongoing",
					"bidding_method": "auto",
					"campaign_placement": "all",
					"campaign_budget": 12.5,
					"campaign_duration": {
						"start_time": 1234567890,
						"end_time": 0
					},
                                       "item_id_list": [1]
				},
				"manual_bidding_info": {
					"enhanced_cpc": true,
					"selected_keywords": [
						{
							"keyword": "keyword",
							"status": "deleted",
							"match_type": "exact",
							"bid_price_per_click": 10.5
						}
					],
					"discovery_ads_locations": [
						{
							"location": "daily_discover",
							"status": "active",
							"bid_price": 11.5
						}
					]
				},
				"auto_bidding_info": {
					"roas_target": 6.5
				},
				"auto_product_ads_info": [
					{
						"product_name": "name1",
						"status": "learning",
						"item_id": 1
					}
				]
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.uat.shopeemobile.com/api/v2/ads/get_product_level_campaign_setting_info?access_token=access_token&campaign_id_list=11111%2C22222%2C33333&info_type_list=1%2C2%2C3%2C4&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
