# v2.video.get_video_detail_performance

method: GET  path: /api/v2/video/get_video_detail_performance

## Request Parameters

- post_id (string) REQUIRED
  sample: YwOo_gZqCACXbM0UAAAAAA==
  desc: <p>A unique identifier for Shopee videos.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  video_info (object): <p>Video post detail informations you are querying.</p>
    post_id (string): <p>A unique identifier for Shopee videos.</p>
    post_time (timestamp): <p>The time when the video post to Shopee Video.</p>
    video_url (string): <p>Video play url.</p>
    cover_image_url (string): <p>Cover image url of the Shopee Video.</p>
    caption (string): <p>Description of the Shopee Video.</p>
    duration (int64): <p>Video duration time in millisecond.</p>
    related_item_count (int64): <p>Number of products linked with the Shopee Video.</p>
  video_performance (object): <p>Overall performance data of the video you are querying.</p>
    views (int64): <p>Amount of views from the video.</p>
    likes (int64): <p>Total likes from the video.</p>
    comments (int64): <p>Total comments from the video.</p>
    shares (int64): <p>Total shares from the video.</p>
    followers_growth (int64): <p>Amount of new followers from the Video.</p>
    placed_orders (int64): <p>Amount of product orders from the video.</p>
    placed_sales (float): <p>Amount of product sales from the video.</p>
    unique_buyers (int64): <p>Buyers of the products in the video.</p>
    conversion_rate (float): <p>Amount of products sold from the video/amount of views from the video.</p>
    sold_items (int64): <p>Amount of products sold from the video.</p>
    product_clicks (int64): <p>The product click value of orders for item.</p>
    product_click_rate (float): <p>The product click rate value of orders for item.</p>
    sales_per_order (float): <p>Amount of product sales from the video/amount of product orders from the video.</p>
    sales_per_buyer (float): <p>Amount of product sales from the video/amount of buyers from the video.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "2af852cd-7420-4714-b7cd-33317f6fe548",
	"response": {
		"video_info": {
			"post_id": "YwOo_gZqCACXbM0UAAAAAA==",
			"post_time": 1761188662147,
			"video_url": "https://down-bs-id.vod.susercontent.com/c3/50007225/201/A3oxONdWALgpg8thEbEBACc.mp4",
			"cover_image_url": "https://down-sp-id.vod.susercontent.com/c3/50007225/201/A3oyOUXSAFAbg8thIfYBBgAn.jpg",
			"caption": "#tt Tt1",
			"duration": 6866,
			"related_item_count": 1
		},
		"video_performance": {
			"views": 1,
			"likes": 1,
			"comments": 1,
			"shares": 1,
			"followers_growth": 1,
			"placed_orders": 1,
			"placed_sales": 1,
			"unique_buyers": 1,
			"conversion_rate": 1,
			"sold_items": 1,
			"product_clicks": 1,
			"product_click_rate": 2,
			"sales_per_order": 1,
			"sales_per_buyer": 1
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/video/get_video_detail_performance?access_token=access_token&partner_id=partner_id&post_id=YwOo_gZqCACXbM0UAAAAAA%3D%3D&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
