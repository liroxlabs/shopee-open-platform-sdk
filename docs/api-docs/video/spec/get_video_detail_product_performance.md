# v2.video.get_video_detail_product_performance

method: GET  path: /api/v2/video/get_video_detail_product_performance

## Request Parameters

- page_no (int64) REQUIRED
  desc: <p>The start index of request. Starting from 1.</p>
- page_size (int64) REQUIRED
  desc: <p>The number of item returned by this request. Max is 20.</p>
- post_id (string) REQUIRED
  desc: <p>The unique identifier for post Shopee Video.</p>
- item_id (int64) REQUIRED
  desc: <p>Shopee's unique identifier for an item.</p>
- item_name (string) REQUIRED
  desc: <p>Name of the item.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  list (object[]): <p>The list of item that match the condition.</p>
    shop_id (int64): <p>Shopee's unique identifier for a shop.&nbsp;</p>
    item_id (int64): <p>Shopee's unique identifier for an item.</p>
    item_name (string): <p>Name of the item.</p>
    item_cover_image_url (string): <p>Cover image url of the item.</p>
    item_description (string): <p>Description of the item.</p>
    likes (int64): <p>Like count the post Shopee Video.</p>
    comments (int64): <p>Comment count the post Shopee Video.</p>
    placed_orders (int64): <p>Amount of product orders from the video.</p>
    placed_sales (float): <p>Amount of product sales from the video.</p>
    unique_buyers (int64): <p>Buyers of the product in the video.</p>
    sold_items (int64): <p>Amount of products sold from the video.</p>
    product_clicks (int64): <p>Amount of product clicks from the video.</p>
    product_click_rate (float): <p>Amount of product clicks from the video/Product view from video.</p>
    conversion_rate (float): <p>Amount of products sold from the video/amount of views from the video.</p>
    sales_per_order (float): <p>Amount of product sales from the video/amount of product orders from the video.</p>
    sales_per_buyer (float): <p>Amount of product sales from the video/amount of buyers from the video.</p>
  total_count (int64): <p>The total count of video that match the condition.</p>
  has_more (boolean): <p>This is to indicate whether the video list is more than one page. If this value is true, you may want to continue to 

## Response Sample

```json
{
	"error": "",
	"message": "",
	"response": {
		"total_count": 1,
		"list": [
			{
				"shop_id": "111",
				"item_id": "222",
				"item_cover_image_url": "https://cf.shopee.co.id/file/id-11134207-7rasc-m3buy7g7hhp039",
				"item_name": "Woman clothes",
				"item_description": "test",
				"likes": 1,
				"comments": 2,
				"placed_orders": 0,
				"placed_sales": 0,
				"unique_buyers": 0,
				"conversion_rate": 0,
				"product_clicks": 0,
				"product_click_rate": 0,
				"sold_items": 0,
				"sales_per_order": 0,
				"sales_per_buyer": 0
			}
		],
		"has_more": false
	},
	"request_id": "e443e246-d834-454e-8541-6687dbaa2c27"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/video/get_video_detail_product_performance?access_token=access_token&item_id=0&item_name=-&page_no=0&page_size=0&partner_id=partner_id&post_id=-&sign=sign&timestamp=timestamp&user_id=user_id")
.asString();
```
