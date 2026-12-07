# v2.video.get_overview_performance

method: GET  path: /api/v2/video/get_overview_performance

## Request Parameters

- period_type (string) REQUIRED
  sample: Month
  desc: <p>Period Type. Applicable values:</p><p>Day<br />Week<br />Month<br /></p><p>Last7d</p><p>Last15d</p><p>Last30d</p><p><br /></p><p>Note: The end date
- end_date (string) REQUIRED
  sample: 2025-09-30
  desc: <p>The end_date format should be "YYYY-MM-DD".</p><p>- For Day, Last7d, Last15d, and Last30d, the end_date must before current day.</p><p>- For Week, 

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  key_metric (object): 
    placed_sales (float): <p>The placed value of orders from all videos in the period selected.</p>
    confirmed_sales (float): <p>The confirmed value of orders from all videos in the period selected.</p>
    placed_orders (int64): <p>The number of placed orders from all videos in the period selected.&nbsp;</p>
    confirmed_orders (int64): <p>The number of confirmed orders from all videos in the period selected.</p>
    placed_item_sold (int64): <p>Number of item sold from placed orders in the video.</p>
    confirmed_item_sold (int64): <p>Number of item sold from confirmed orders in the video.</p>
    total_viewers (int64): <p>Number of viewers of the video.</p>
    effective_views (int64): <p>Number of views for the video that lasted for more than 3 seconds.</p>
    avg_view_duration (int64): <p>Total watch duration per video.</p>
  conversion (object): 
    placed_buyers (int64): <p>Number of unique buyers who placed order from the video.</p>
    confirmed_buyers (int64): <p>Number of unique buyers who confirmed order from the video.</p>
    total_atc (int64): <p>Number of "Add To Cart" button clicked for all products in the orange bag during video viewing.</p>
    ctr (float): <p>Number of products clicks divided by Number of video views.</p>
    placed_co_rate (float): <p>Number of placed product orders from the video divided by Number of product clicks from the video.</p>
    confirmed_co_rate (float): <p>Number of confirmed product orders from the video divided by Number of product clicks from the video.</p>
    placed_abs (float): <p>Total placed sales divided by Total placed orders.</p>
    confirmed_abs (float): <p>Total confirmed sales divided by Total confirmed orders.</p>
    placed_gpm (float): <p>The placed Sales generated for every 1,000 views.</p>
    confirmed_gpm (float): <p>The confirmed Sales generated for every 1,000 views.</p>
    video_with_products (int64): <p>Videos with at least one product in the orange bag.</p>
    placed_revenue_generating_videos (int64): <p>Videos that generates placed revenues.</p>
    confirmed_revenue_generating_videos (int64): <p>Videos that generates confirmed revenues.</p>
  engagement (object): 
    total_views (int64): <p>Number of views from all videos</p>
    total_likes (int64): <p>Number of likes from all videos</p>
    total_shares (int64): <p>Number of shares from all videos</p>
    total_comments (int64): <p>Number of comments from all videos</p>
    video_new_followers (int64): <p>Number of new followers from all videos</p>
  fetched_date_range (string): <p>Data offline computation time.</p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"request_id": "2af852cd-7420-4714-b7cd-33317f6fe548",
	"response": {
		"key_metric": {
			"placed_sales": 1,
			"confirmed_sales": 1,
			"placed_orders": 2,
			"confirmed_orders": 2,
			"placed_item_sold": 3,
			"confirmed_item_sold": 3,
			"total_viewers": 4,
			"effective_views": 4,
			"avg_view_duration": 5
		},
		"conversion": {
			"placed_buyers": 2,
			"confirmed_buyers": 2,
			"total_atc": 2,
			"ctr": 3,
			"placed_co_rate": 1,
			"confirmed_co_rate": 1,
			"placed_abs": 1,
			"confirmed_abs": 2,
			"placed_gpm": 3,
			"confirmed_gpm": 4,
			"video_with_products": 2,
			"placed_revenue_generating_videos": 1,
			"confirmed_revenue_generating_videos": 1
		},
		"engagement": {
			"total_views": 1,
			"total_likes": 1,
			"total_shares": 1,
			"total_comments": 1,
			"video_new_followers": 1
		},
		"fetched_date_range": "2025-02-28"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/video/get_overview_performance?access_token=access_token&end_date=2025-09-30&partner_id=partner_id&period_type=Month&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
