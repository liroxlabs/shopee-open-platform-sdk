# v2.ams.get_optimization_suggestion_product

method: GET  path: /api/v2/ams/get_optimization_suggestion_product

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 20
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- rcmd_reason_filter (string) REQUIRED
  sample: product_opportunities
  desc: <p>Recommended types. Applicable values:&nbsp;</p><p>product_opportunities</p><p>optimize_increase_commission_rate</p><p>optimize_extend_promotion_per

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  item_list (object[]): 
    item_id (int64): <p>Item ID</p>
    item_name (string): <p>Item Name</p>
    rcmd_reason (string[]): <p>Recommend reason. Applicable values:&nbsp;</p><p>severe_shortage</p><p>high_popularity<br />optimize_commission_rate<
    campaign_id (int64): <p>Campaign ID</p>
    commission_rate (float): <p>Commission Rate, 1.11 means 1.11%, support two decimal places</p>
    period_start_time (timestamp): <p>Period Start Time</p>
    period_end_time (timestamp): <p>Period End Time, if get 32503651199 (2999-12-31 23:59:59), it means no limit</p>
    affiliate_count (int64): <p>The total number of affiliates who have ever shared the product&nbsp;in the last 90 days</p>
    item_sold (int64): <p>If the requested rcmd_reason_filter is product_opportunition, it is represented as item sales. Other scenarios are th
    campaign_status (string): <p>Campaign Status:</p><p>Upcoming</p><p>Ongoing</p><p>Terminating</p>
    l2_category_order_count (int64): <p>The total number of AMS orders for the product's L2 category in the last 30 days, only available when requested rcmd_
    suggest_min_rate (float): <p>Minimum suggested commission rate,&nbsp;1.1 means 1.1%, support two decimal places</p>
    suggest_max_rate (float): <p>Maximum suggested commission rate,&nbsp;1.2 means 1.2%, support two decimal places</p>
    prefill_rate (float): <p>Prefill rate,&nbsp;1.1 means 1.1%, support two decimal places</p>
    prefill_subsidy_rate (float): <p>Prefill subsidy rate, platform commission rate calculated based on seller commission,&nbsp;1.2 means 1.2%, support tw
    display_price (string): <p>Display price</p>
    has_subsidy_data (boolean): <p>Has subsidy rate</p>
  total (int32): <p>Total number of items that match the condition</p>
  has_more (boolean): <p>This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to c

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"item_list": [
			{
				"item_id": 123,
				"item_name": "test",
				"rcmd_reason": [
					"severe_shortage",
					"high_popularity"
				],
				"campaign_id": 123,
				"commission_rate": 1.1,
				"period_start_time": 1735660800,
				"period_end_time": 1735660800,
				"affiliate_count": 123,
				"item_sold": 123,
				"campaign_status": "Ongoing",
				"l2_category_order_count": 123,
				"suggest_min_rate": 1.1,
				"suggest_max_rate": 1.2,
				"prefill_rate": 1.1,
				"prefill_subsidy_rate": 1.2,
				"display_price": "1.23",
				"has_subsidy_data": true
			}
		],
		"total": 1000,
		"has_more": true
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_optimization_suggestion_product?access_token=access_token&page_no=1&page_size=20&partner_id=partner_id&rcmd_reason_filter=product_opportunities&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
