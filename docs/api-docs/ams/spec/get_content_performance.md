# v2.ams.get_content_performance

method: GET  path: /api/v2/ams/get_content_performance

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
  sample: ShopeeVideo
  desc: <p>Channel. Applicable values:&nbsp;<br />- ShopeeVideo<br />- LiveStreaming</p>
- affiliate_id (int64) REQUIRED
  sample: 11146330000
  desc: <p>Search for the contents published by affiliates with the affiliate id entered.</p>
- item_id (int64) REQUIRED
  sample: 14016184405
  desc: <p>Search for the contents with the searched product included (precise search).</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  list (object[]): 
    content_id (string): <p>Unique identifier of the content where the product is placed.</p>
    content_title (string): <p>Title or name of the content (e.g., video, livestream) associated with the product.</p>
    post_time (int64): <p>Livestream:&nbsp; The livestream start time.</p><p>Video: The video post time.</p>
    affiliate_name (string): <p>Display name of the affiliate who posted the content, typically the Shopee name.</p>
    affiliate_username (string): <p>Login or Shopee account username associated with the affiliate.</p>
    products (int64): <p>Number of products associated with the content.</p>
    views (int32): <p>The total viewed pv of the content of this shop within the selected time range</p>
    likes (int32): <p>The total number of likes for the content of this shop within the selected time range</p>
    comments (int32): <p>The total number of comments for the content of this shop within the selected time range</p>
    sales (string): <p>The total sales of the content associated with the shop orders within the selected time range</p>
    orders (int64): <p>The total number of orders associated with the shop for the content in the selected time range</p>
    items_sold (int64): <p>The total number of items sold associated with the shop for the content in the selected time range</p>
    channel (string): <p>Channel. Applicable values:&nbsp;<br />- ShopeeVideo<br />- LiveStreaming</p>
  total_count (int64): <p>This is to indicate the whole number of items.</p>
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
				"content_id": "2056471137109586",
				"content_title": "Have been buying from this brand since 2 years ago and still loving it",
				"post_time": 1753376400,
				"affiliate_name": "id0807.9",
				"affiliate_username": "interspaceindonesia",
				"products": 11,
				"views": 114812,
				"likes": 93,
				"comments": 45,
				"sales": "78445100",
				"orders": 78952,
				"items_sold": 27,
				"channel": "ShopeeVideo"
			}
		],
		"total_count": 789,
		"has_more": true,
		"fetched_date_range": "20250801-20250831"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_content_performance?access_token=access_token&affiliate_id=11146330000&channel=ShopeeVideo&end_date=20250831&item_id=14016184405&order_type=ConfirmedOrder&page_no=1&page_size=20&partner_id=partner_id&period_type=Last30d&shop_id=shop_id&sign=sign&start_date=20250801&timestamp=timestamp")
.asString();
```
