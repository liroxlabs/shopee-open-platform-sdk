# v2.ads.create_gms_product_campaign

method: POST  path: /api/v2/ads/create_gms_product_campaign

## Request Parameters

- start_date (string) REQUIRED
  sample: 30-11-2025
  desc: <p>Start date of Campaign e.g. "30-11-2025". Cannot be earlier than today.<br /></p>
- end_date (string) REQUIRED
  sample: 30-11-2025
  desc: <p>End date of Campaign e.g. "30-11-2025". Do not fill if no end date.&nbsp;<br /></p>
- daily_budget (float) REQUIRED
  sample: 100.12
  desc: <p>Daily budget for Campaign.<br /></p>
- reference_id (string) REQUIRED
  sample: 086a16bf-49e9-4103-b7fe-c0125beb9278
  desc: <p>Input a string</p>
- roas_target (float) REQUIRED
  sample: 10.1
  desc: <p>No input will be GMV Max Auto Bidding (Shop).</p><p>Input 0 for GMV Max Auto Bidding (Shop).</p><p>Input greater than 0 for GMV Max Custom ROAS (Sh

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate warning details if hit warning. Empty if no warning happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  campaign_id (int64): <p>GMS Campaign ID.<br /></p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "-",
	"response": {
		"campaign_id": 12343253
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/ads/create_gms_product_campaign?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"daily_budget\": 100.12,
   \"end_date\": \"30-11-2025\",
   \"start_date\": \"30-11-2025\"
}")
.asString();
```
