# v2.video.get_video_performance_list

method: GET  path: /api/v2/video/get_video_performance_list

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>The start index of request. Starting from 1.</p>
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>The number of video returned by this request. Max is 20.</p>
- period_type (string) REQUIRED
  sample: Last7d
  desc: <p>Period Type. Applicable values:</p><p>Day<br />Week<br />Month<br /></p><p>Last7d</p><p>Last15d</p><p>Last30d</p><p><br /></p><p>Note: The end date
- end_date (string) REQUIRED
  sample: 2025-10-30
  desc: <p>The end_date format should be "YYYY-MM-DD".</p><p>- For Day, Last7d, Last15d, and Last30d, the end_date must before current day.</p><p>- For Week, 
- caption (string) REQUIRED
  desc: <p>Description of the Shopee Video.</p>
- order_by (string) REQUIRED
  sample: Likes
  desc: <p>Use this field to specify which field to use to sort the returned list. Available values:</p><p>Views</p><p>Likes</p><p>Comments</p><p>AvgViewsDura
- sort (string) REQUIRED
  sample: desc
  desc: <p>Use this field to specify whether the returned list is sorted in ascending or descending order_by.&nbsp;Available values:</p><p>asc</p><p>desc</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  total_count (int32): <p>The total count of video that match the condition.</p>
  has_more (boolean): <p>This is to indicate whether the video list is more than one page. If this value is true, you may want to continue to 
  list (object[]): <p>The list of video that match the condition.</p>
    video_upload_id (string): <p>ID of uploaded video.</p>
    post_id (string): <p>The unique identifier for post Shopee Video.&nbsp;Only have value when the video status is 300 (POSTED).</p>
    post_time (timestamp): <p>The time when the video post to Shopee Video.&nbsp;Only have value when the video status is 300 (POSTED).</p>
    video_url (string): <p>Video play url.</p>
    status (int64): <p>Video current status. Applicable values:</p><p>300: POSTED</p><p>400: DELETED</p>
    cover_image_url (string): <p>Cover image url of the Shopee Video.</p>
    caption (string): <p>Description of the Shopee Video.</p>
    duration (string): <p>Video duration time in millisecond.</p>
    views (int64): <p>View count of post Shopee Video.&nbsp;Only have value when the video status is 300 (POSTED).</p>
    likes (int64): <p>Like count the post Shopee Video.&nbsp;Only have value when the video status is 300 (POSTED).</p>
    comments (int64): <p>Comment count the post Shopee Video.&nbsp;Only have value when the video status is 300 (POSTED).</p>
    shares (int64): <p>Share count the post Shopee Video.&nbsp;Only have value when the video status is 300 (POSTED).</p>
    avg_views_duration (int64): <p>Total watch duration per video.</p>
    completion_rate (float): <p>Video completion rate.</p>
    placed_orders (int64): <p>The number of placed orders for the video.</p>
    confirmed_orders (int64): <p>The number of confirmed orders for the video.</p>
    placed_sales (float): <p>The placed value of orders for the video.</p>
    confirmed_sales (float): <p>The confirmed value of orders for the video.</p>
    placed_item_sold (int64): <p>Number of item sold from placed orders in the video.</p>
    confirmed_item_sold (int64): <p>Number of item sold from confirmed orders in the video.</p>
    fetched_date_range (string): <p>Data Date Range.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "2af852cd-7420-4714-b7cd-33317f6fe548",
	"response": {
		"total_count": 1,
		"has_more": false,
		"list": [
			{
				"video_upload_id": "id-11110201-6ko2m-mczrffx878mba3",
				"post_id": "YwOo_gZqCACXbM0UAAAAAA==",
				"post_time": 1761188662147,
				"video_url": "https://down-bs-id.vod.susercontent.com/c3/50007225/201/A3oxONdWALgpg8thEbEBACc.mp4",
				"status": 300,
				"cover_image_url": "https://down-sp-id.vod.susercontent.com/c3/50007225/201/A3oyOUXSAFAbg8thIfYBBgAn.jpg",
				"caption": "#tt Tt1",
				"duration": "6866",
				"views": 1,
				"likes": 1,
				"comments": 1,
				"shares": 1,
				"avg_views_duration": 1,
				"completion_rate": 1,
				"placed_orders": 1,
				"confirmed_orders": 1,
				"placed_sales": 1.2,
				"confirmed_sales": 1,
				"placed_item_sold": 1,
				"confirmed_item_sold": 1,
				"fetched_date_range": "2025-10-30"
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/video/get_video_performance_list?access_token=access_token&caption=-&end_date=2025-10-30&order_by=Likes&page_no=1&page_size=10&partner_id=partner_id&period_type=Last7d&sign=sign&sort=desc&timestamp=timestamp&user_id=user_id")
.asString();
```
