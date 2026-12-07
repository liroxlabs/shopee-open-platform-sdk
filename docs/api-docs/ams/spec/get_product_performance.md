# v2.ams.get_product_performance

method: GET  path: /api/v2/ams/get_product_performance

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
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. If data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 20
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- order_type (string) REQUIRED
  sample: ConfirmedOrder
  desc: <p>Order Type. Applicable values:&nbsp;</p><p>PlacedOrder<br />ConfirmedOrder:&nbsp;<br /><br />Note:&nbsp;</p><p>- Placed orders are orders (COD and 
- channel (string) REQUIRED
  sample: AllChannel
  desc: <p>Channel. Applicable values:&nbsp;<br />- AllChannel<br />- SocialMedia<br />- ShopeeVideo<br />- LiveStreaming</p>
- item_id (int64) REQUIRED
  sample: 123
  desc: <p>Item ID for query.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  list (object[]): 
    item_id (int64): <p>Item ID.</p>
    item_name (string): <p>Item Name.</p>
    sales (string): <p>Total value of the product sold through affiliate marketing.</p>
    items_sold (int64): <p>Total number of the product sold through affiliate marketing.</p>
    orders (int64): <p>Total number of orders including the product generated through affiliate marketing.</p>
    clicks (int64): <p>Total number of clicks on your product links through affiliate marketing during the selected period.</p>
    est_commission (string): <p>Estimated payout of the product sold through affiliate marketing.</p>
    roi (string): <p>Return on Investment, equal to GMV divided by Estimated Commission. It can be used to evaluate the efficiency of your
    total_buyers (int64): <p>Total number of buyers who have purchased the product through affiliate marketing.</p>
    new_buyers (int64): <p>Total number of new buyers who have purchased the product through affiliate marketing.</p>
  total_count (int64): <p>Total number of items that match the condition.</p>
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
				"item_id": 14016184405,
				"item_name": "SKIN1004 Madagascar Centella Tone Brightening Capsule Ampoule 100ml",
				"sales": "150000",
				"items_sold": 4895,
				"orders": 575,
				"clicks": 78542,
				"est_commission": "5898",
				"roi": "18.8",
				"total_buyers": 589,
				"new_buyers": 260
			}
		],
		"total_count": 589,
		"has_more": false,
		"fetched_date_range": "20250801-20250831"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_product_performance?access_token=access_token&channel=AllChannel&end_date=20250831&item_id=123&order_type=ConfirmedOrder&page_no=1&page_size=20&partner_id=partner_id&period_type=Last30d&shop_id=shop_id&sign=sign&start_date=20250801&timestamp=timestamp")
.asString();
```
