# v2.ads.edit_manual_product_ads

method: POST  path: /api/v2/ads/edit_manual_product_ads

## Request Parameters

- reference_id (string) REQUIRED
  sample: asdf-1234-qwerty
  desc: <p>A random string used to prevent duplicate ads. If an ads is created successfully, subsequent request using the same reference id will fail<br /></p
- campaign_id (int64) REQUIRED
  sample: 112234
  desc: <p>The unique identifier for a campaign<br /></p>
- edit_action (string) REQUIRED
  sample: start
  desc: <p>Actions supported:&nbsp;<br />"start", "pause", "resume", "stop", "delete", "change_budget", "change_duration", "change_smart_creative", "change_lo
- budget (float) REQUIRED
  sample: 10.50
  desc: <p>The budget set for the Auto Product Ads<br /></p>
- start_date (string) REQUIRED
  sample: 11-11-2023
  desc: <p>the start date per campaign. please kindly note that if you want to set unlimited date, you can just pass today's date as the start date</p>
- end_date (string) REQUIRED
  desc: <p>the end date of each campaign. please kindly note that if you want to set an unlimited campaign, you can keep empty for the end date field</p>
- roas_target (float) REQUIRED
  sample: 1.20
  desc: <p>the ROAS target for each campaign with auto bidding</p>
- discovery_ads_locations (object[]) REQUIRED
  desc: <p>the location settings for manual bidding method</p>
    - location (string) REQUIRED
      sample: daily_discover
      desc: <p>daily_discover, you_may_also_like<br /></p>
    - status (string) REQUIRED
      sample: active
      desc: <p>active / inactive</p>
    - bid_price (float) REQUIRED
      sample: 10.50
      desc: <p>bid price of the location</p>
- enhanced_cpc (boolean) REQUIRED
  sample: true
  desc: <p>Enhanced CPC functionality toggle</p>
- smart_creative_setting (string) REQUIRED
  sample: default
  desc: <p>Whether to use default or set on/off Smart Creative for this ad. Supported Values: "", "default", "on", "off". Empty string treated as default.<br 

## Response Parameters

error (string): <p>Error code, empty when no error returned<br /></p>
message (string): <p>error description<br /></p>
warning (string): <p>If some data cannot respond normally, set the warning<br /></p>
request_id (string): <p>request id is unique for each request<br /></p>
response (object[]): <p>response body<br /></p>
  campaign_id (int64): <p>The unique identifier for a campaign<br /></p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"warning": "",
	"request_id": "6f235f4a343e4feb8a9ed74c439f6663",
	"response": [
		{
			"campaign_id": 123
		}
	]
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.test.shopeemobile.com/api/v2/ads/edit_manual_product_ads?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"budget\": 10.5,
   \"campaign_id\": 112234,
   \"discovery_ads_locations\": [
      {
         \"bid_price\": 10.5,
         \"location\": \"daily_discover\",
         \"status\": \"active\"
      }
   ],
   \"edit_action\": \"start\",
   \"end_date\": \"-\",
   \"enhanced_cpc\": true,
   \"reference_id\": \"asdf-1234-qwerty\",
   \"roas_target\": 1.2,
   \"smart_creative_setting\": \"default\",
   \"start_date\": \"11-11-2023\"
}")
.asString();
```
