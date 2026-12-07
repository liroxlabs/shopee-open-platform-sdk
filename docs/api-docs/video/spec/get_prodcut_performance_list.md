# v2.video.get_prodcut_performance_list

method: GET  path: /api/v2/video/get_prodcut_performance_list

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>The start index of request. Starting from 1.</p>
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>The number of item returned by this request. Max is 20.</p>
- period_type (string) REQUIRED
  sample: Last7d
  desc: <p>Period Type. Applicable values:</p><p>Day<br />Week<br />Month<br /></p><p>Last7d</p><p>Last15d</p><p>Last30d</p><p><br /></p><p>Note: The end date
- end_date (string) REQUIRED
  sample: 2025-10-30
  desc: <p>The end_date format should be "YYYY-MM-DD".</p><p>- For Day, Last7d, Last15d, and Last30d, the end_date must before current day.</p><p>- For Week, 
- order_by (string) REQUIRED
  sample: PlacedOrders
  desc: <p>Use this field to specify which field to use to sort the returned list. Available values:</p><p>PlacedOrders</p><p>PlacedSales</p><p>PlacedUniqueBu
- sort (string) REQUIRED
  sample: desc
  desc: <p>Use this field to specify whether the returned list is sorted in ascending or descending order_by.&nbsp;Available values:</p><p>asc</p><p>desc</p>
- item_id (int64) REQUIRED
  sample: 1
  desc: <p>Shopee's unique identifier for an item.</p>
- item_name (string) REQUIRED
  sample: test item name
  desc: <p>Search by product name.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  total_count (int32): <p>The total count of product that match the condition.</p>
  has_more (boolean): <p>This is to indicate whether the video list is more than one page. If this value is true, you may want to continue to 
  list (object[]): <p>The list of product that match the condition.</p>
    shop_id (int64): <p>Shopee's unique identifier for a shop.</p>
    item_id (int64): <p>Shopee's unique identifier for an item.</p>
    item_name (string): <p>Name of the item.</p>
    item_cover_image_url (string): <p>Cover image url of the item.</p>
    item_description (string): <p>Description of the item.</p>
    placed_orders (int64): <p>The number of placed orders for the item.</p>
    confirmed_orders (int64): <p>The number of confirmed orders for the item.</p>
    placed_sales (float): <p>The placed value of orders for the item.</p>
    confirmed_sales (float): <p>The confirmed value of orders for the item.</p>
    placed_unique_buyers (int64): <p>Number of unique buyers who placed order for the item.</p>
    confirmed_unique_buyers (int64): <p>Number of unique buyers who confirmed order for the item.</p>
    fetched_date_range (string): <p>Data Date Range.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "2af852cd-7420-4714-b7cd-33317f6fe548",
	"response": {
		"total_count": 0,
		"has_more": true,
		"list": [
			{
				"shop_id": 1,
				"item_id": 1,
				"item_name": "test item name",
				"item_cover_image_url": "-",
				"item_description": "desc",
				"placed_orders": 1,
				"confirmed_orders": 1,
				"placed_sales": 1,
				"confirmed_sales": 1,
				"placed_unique_buyers": 1,
				"confirmed_unique_buyers": 1,
				"fetched_date_range": "2025-10-30"
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/video/get_prodcut_performance_list?access_token=access_token&end_date=2025-10-30&item_id=1&item_name=test+item+name&order_by=PlacedOrders&page_no=1&page_size=10&partner_id=partner_id&period_type=Last7d&sign=sign&sort=desc&timestamp=timestamp&user_id=user_id")
.asString();
```
