# v2.ams.get_campaign_key_metrics_performance

method: GET  path: /api/v2/ams/get_campaign_key_metrics_performance

## Request Parameters

- period_type (string) REQUIRED
  sample: Last30d
  desc: <p>Period Type. Applicable values:<br />Day<br />Week<br />Month<br />Last7d<br />Last30d<br /><br /></p><p>Note: The start date and end date must ali
- start_date (string) REQUIRED
  sample: 20250801
  desc: <p>The start_date must be:</p><p>- Any day in the past three calendar months for "Day" period type</p><p>- Sunday for "Week" period type</p><p>- The 1
- end_date (string) REQUIRED
  sample: 20250831
  desc: <p>The end_date must be:&nbsp;</p><p>- Equal to start_date for "Day" period type</p><p>- Saturday for "Week" period type</p><p>- The last day of a Mon

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  open_campaign_key_metircs (object): <p>Performance data of Open Campaign.</p>
    affiliates (int64): <p>Total number of affiliates who drove orders from Open Campaigns.</p>
    items_sold (int64): <p>Total number of items sold from Open Campaigns.</p>
    sales (string): <p>Total value of orders from Open Campaigns.</p>
    est_commission (string): <p>Total estimated commission for orders placed from Open Campaigns.</p>
  targeted_campaign_key_metircs (object): <p>Performance data of Target Campaign.</p>
    affiliates (int64): <p>Total number of affiliates who drove orders from Targeted Campaigns.</p>
    items_sold (int64): <p>Total number of items sold from Targeted Campaigns.</p>
    sales (string): <p>Total value of orders from Targeted Campaigns.</p>
    est_commission (string): <p>Total estimated commission for orders placed from Targeted Campaigns.</p>
  fetched_date_range (string): <p>Effective query date range. Invalid input ranges will be automatically shifted.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"open_campaign_key_metircs": {
			"affiliates": 34,
			"items_sold": 44,
			"sales": "3233454",
			"est_commission": "5675675"
		},
		"targeted_campaign_key_metircs": {
			"affiliates": 34,
			"items_sold": 56,
			"sales": "6767",
			"est_commission": "46775"
		},
		"fetched_date_range": "20250801-20250831"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_campaign_key_metrics_performance?access_token=access_token&end_date=20250831&partner_id=partner_id&period_type=Last30d&shop_id=shop_id&sign=sign&start_date=20250801&timestamp=timestamp")
.asString();
```
