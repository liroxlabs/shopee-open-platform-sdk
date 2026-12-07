# v2.ams.get_affiliate_performance

method: GET  path: /api/v2/ams/get_affiliate_performance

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
- order_type (string) REQUIRED
  sample: ConfirmedOrder
  desc: <p>Order Type. Applicable values:&nbsp;</p><p>PlacedOrder<br />ConfirmedOrder:&nbsp;<br /><br />Note:&nbsp;</p><p>- Placed orders are orders (COD and 
- channel (string) REQUIRED
  sample: AllChannel
  desc: <p>Channel. Applicable values:&nbsp;<br />- AllChannel<br />- SocialMedia<br />- ShopeeVideo<br />- LiveStreaming</p>
- affiliate_id (int64) REQUIRED
  sample: 16142330000
  desc: <p>Affiliate ID for query.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  list (object[]): 
    affiliate_id (int64): <p>Unique identifier assigned to the affiliate. Used as a reference key in the system.</p>
    affiliate_name (string): <p>Display name of the affiliate, typically the Shopee display name.</p>
    affiliate_username (string): <p>Login or Shopee account username associated with the affiliate.</p><p>   </p><p><br /></p>
    sales (string): <p>Total value of the product sold through the affiliate's promotion.</p>
    items_sold (int64): <p>Total number of the product sold through the affiliate's promotion.<br /></p>
    orders (int64): <p>Total number of orders generated through the affiliate's promotion.</p>
    clicks (int64): <p>Total number of clicks on your product links through affiliate marketing during the selected period.</p>
    est_commission (string): <p>Estimated payout through the affiliate's promotion.</p>
    roi (string): <p>Return on Investment, equal to GMV divided by Estimated Commission. It can be used to evaluate the efficiency of the 
    total_buyers (int64): <p>Total number of buyers who have purchased the product through the affiliate's promotion.</p>
    new_buyers (int64): <p>Total number of new buyers who have purchased the product through the affiliate's promotion.</p>
  total_count (int64): <p>Total number of affiliates that match the condition.</p>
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
				"affiliate_id": 11146330000,
				"affiliate_name": "id0807.9",
				"affiliate_username": "interspaceindonesia",
				"sales": "47190",
				"items_sold": 365,
				"orders": 269,
				"clicks": 3372,
				"est_commission": "947253",
				"roi": "46.8",
				"total_buyers": 589,
				"new_buyers": 260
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
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_affiliate_performance?access_token=access_token&affiliate_id=16142330000&channel=AllChannel&end_date=20250831&order_type=ConfirmedOrder&page_no=1&page_size=20&partner_id=partner_id&period_type=Last30d&shop_id=shop_id&sign=sign&start_date=20250801&timestamp=timestamp")
.asString();
```
