# v2.ams.get_shop_performance

method: GET  path: /api/v2/ams/get_shop_performance

## Request Parameters

- period_type (string) REQUIRED
  sample: Last30d
  desc: <p>Period Type. Applicable values: <br />Day<br />Week<br />Month<br />Last7d<br />Last30d<br /><br /></p><p>Note: The start date and end date must al
- start_date (string) REQUIRED
  sample: 20250801
  desc: <p>The start_date must be:</p><p>- Any day in the past three calendar months for "Day" period type</p><p>- Sunday for "Week" period type</p><p>- The 1
- end_date (string) REQUIRED
  sample: 20250831
  desc: <p>The end_date must be:&nbsp;</p><p>- Equal to start_date for "Day" period type</p><p>- Saturday for "Week" period type</p><p>- The last day of a Mon
- order_type (string) REQUIRED
  sample: ConfirmedOrder
  desc: <p>Order Type. Applicable values:&nbsp;</p><p>PlacedOrder<br />ConfirmedOrder:&nbsp;<br /><br />Note:&nbsp;</p><p>- Placed orders are orders (COD and 
- channel (string) REQUIRED
  sample: AllChannel
  desc: <p>Channel. Applicable values:&nbsp;<br />- AllChannel<br />- SocialMedia<br />- ShopeeVideo<br />- LiveStreaming</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  sales (string): <p>Total value of orders generated through affiliate marketing during the selected period.</p>
  gross_item_sold (int64): <p>Total number of items sold through affiliate marketing during the selected period.</p>
  orders (int64): <p>Total number of orders generated through affiliate marketing during the selected period.</p>
  clicks (int64): <p>Total clicks on your product links through affiliate marketing during the selected period.</p>
  est_commission (string): <p>Estimated total payout from your affiliate marketing orders.</p>
  roi (string): <p>Return on Investment, equal to Sales divided by Est. Commission. It can be used to evaluate the efficiency of your in
  total_buyers (int64): <p>Total number of buyers who order from your shop through affiliate marketing.</p>
  new_buyers (int64): <p>Total number of new buyers who order from your shop through affiliate marketing.</p>
  fetched_date_range (string): <p>Effective query date range. Invalid input ranges will be automatically shifted.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"sales": "15000",
		"gross_item_sold": 9684221,
		"orders": 68,
		"clicks": 1564852,
		"est_commission": "2000",
		"roi": "18.8",
		"total_buyers": 894,
		"new_buyers": 260,
		"fetched_date_range": "20250801-20250831"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_shop_performance?access_token=access_token&channel=AllChannel&end_date=20250831&order_type=ConfirmedOrder&partner_id=partner_id&period_type=Last30d&shop_id=shop_id&sign=sign&start_date=20250801&timestamp=timestamp")
.asString();
```
