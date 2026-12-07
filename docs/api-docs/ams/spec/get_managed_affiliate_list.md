# v2.ams.get_managed_affiliate_list

method: GET  path: /api/v2/ams/get_managed_affiliate_list

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>The start index of request.</p><p>The max managed affiliates of affiliate is 2000. Zero count will returned if offset &gt; 2000 or offset &gt; real
- page_size (int32) REQUIRED
  sample: 20
  desc: <p>The number of affiliate returned by this request, Max is 100, default is 20.</p><p>The max managed affiliates of affiliate is 2000.&nbsp;</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  total_count (int32): <p>The total count of affiliates that managed by this seller.</p>
  affiliate_list (object[]): <p>Affiliate list managed by seller.</p><p>Not all return fields will have values.</p>
    affiliate_id (int64): <p>The unique key for the current affiliate.</p>
    affiliate_name (string): <p>The name of the current commission.</p>
    user_name (string): <p>The shopee user name or affiliate name for this affiliate</p>
    portrait_url (string): <p>The portrait url of affiliate.</p>
    popular_social_media (object): <p>The popular social media of this affiliate.</p>
      platform (string): <p>The platform of this social media account.&nbsp;</p>
      follower_count (int64): <p>The follower count of this account.</p>
    social_medias (object[]): <p>Social media account list of this affiliate.</p>
      platform (string): <p>The platform of this social media account.&nbsp;</p>
      follower_count (int64): <p>The follower count of this account.</p>
      social_media_user_name (string): <p>Social media name of this account.</p>
    total_click (int64): <p>Number of clicks in the last 30 days.</p>
    order_range (int64[]): <p>Range number of the orders in the last 30 days.</p>
    gmv_range (int64[]): <p>Range number of the gmv in the last 30 days.</p>
    is_orange_tick_kol (boolean): <p>Golden tick means affiliates create high quality contents with good sales conversion in Shopee Live or Shopee Video.<
    is_good_fulfillment (boolean): <p>Good sample fulfillment means that affiliates demonstrate better in free sample fulfillment compared to the majority 
    promote_category_ids (int64[]): <p>Top three promote category ids for this affiliate</p>
    top_popular_contents (object[]): <p>Top popular contents of this affiliate.</p>
      platform (string): <p>The platform of this affiliate's content. eg. shopee video/shopee live</p>
      comment_count (int64): <p>The comment count of this affiliate's content.</p>
      like_count (int64): <p>The like count of this affiliate's content.</p>
      view_count (int64): <p>The view count of this affiliate's content.</p>
      cover_url (string): <p>The cover link of this affiliate's content.</p>
      media_url (string): <p>The media link of this affiliate's content.</p>
    top_selling_products (object[]): <p>Top selling items of the affiliate.</p>
      item_id (int64): <p>The item id of this item.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"total_count": 1000,
		"affiliate_list": [
			{
				"affiliate_id": 12345678,
				"affiliate_name": "affiliate a",
				"user_name": "ss",
				"portrait_url": "-",
				"popular_social_media": {
					"platform": "meta",
					"follower_count": 1000
				},
				"social_medias": [
					{
						"platform": "shopee live",
						"follower_count": 1000,
						"social_media_user_name": "aads"
					}
				],
				"total_click": 10000,
				"order_range": [
					200,
					400
				],
				"gmv_range": [
					1000000000000,
					5000000000000
				],
				"is_orange_tick_kol": true,
				"is_good_fulfillment": true,
				"promote_category_ids": [
					100013,
					100644,
					100010
				],
				"top_popular_contents": [
					{
						"platform": "shopee live",
						"comment_count": 100,
						"like_count": 300,
						"view_count": 1000,
						"cover_url": "-",
						"media_url": "-"
					}
				],
				"top_selling_products": [
					{
						"item_id": 12345678
					}
				]
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_managed_affiliate_list?access_token=access_token&page_no=1&page_size=20&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
