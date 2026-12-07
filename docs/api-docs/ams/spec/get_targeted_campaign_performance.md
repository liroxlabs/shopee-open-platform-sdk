# v2.ams.get_targeted_campaign_performance

method: GET  path: /api/v2/ams/get_targeted_campaign_performance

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
- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 20
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- campaign_id (int64) REQUIRED
  desc: <p>Campaign ID for query.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  list (object[]): 
    campaign_id (int64): <p>Unique identifier of the targeted campaign.</p>
    affiliates (int64): <p>The number of affiliates ever brought sales for the targeted campaign.</p>
    sales (string): <p>Total sales amount generated from this targeted campaign, in the market's default currency.</p>
    item_sold (int64): <p>Total quantity of the item sold through the targeted campaign.</p>
    est_commission (string): <p>The estimated commission amount payable to affiliates from this targeted campaign.</p>
    campaign_name (string): <p>Campaign name.</p>
  total_count (int64): <p>This is to indicate the whole number of target campaigns.</p>
  has_more (boolean): <p>This is to indicate whether the list is more than one page. If this value is true, you may want to continue to check 
  fetched_date_range (string): <p>Effective query date range. Invalid input ranges will be automatically shifted.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"list": [
			{
				"campaign_id": 25109087,
				"affiliates": 199,
				"sales": "4851",
				"item_sold": 6,
				"est_commission": "56",
				"campaign_name": "sysy"
			}
		],
		"total_count": 589,
		"has_more": true,
		"fetched_date_range": "20250801-20250831"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_targeted_campaign_performance?access_token=access_token&campaign_id=0&end_date=20250831&page_no=1&page_size=20&partner_id=partner_id&period_type=Last30d&shop_id=shop_id&sign=sign&start_date=20250801&timestamp=timestamp")
.asString();
```
