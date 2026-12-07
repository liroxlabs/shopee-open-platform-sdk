# v2.ams.query_affiliate_list

method: GET  path: /api/v2/ams/query_affiliate_list

## Request Parameters

- query_type (int32) REQUIRED
  sample: 1
  desc: <p>Query type:&nbsp;</p><p>1: query affiliate information by id list</p><p>2: query affiliate id by name(fuzzy matching), only return affiliate id and
- affiliate_id_list (string) REQUIRED
  sample: 1,2,3
  desc: <p>Query affiliate information by affiliate id list.</p><p>Max count of affiliate id is 200. Will return first 200 affiliates' information if length &
- name (string) REQUIRED
  sample: ddd
  desc: <p>Query affiliate information by name use fuzzy matching.</p><p>Will return first 200 affiliates' information is match number &gt; 200.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  total_count (int32): <p>The total count of affiliates by this query.</p><p>Max is 200.</p>
  affiliate_list (object): <p>Affiliate list by this query.</p><p>Not all return fields will have values.</p>
    affiliate_id (int64): <p>The unique key for the current affiliate.</p>
    affiliate_name (string): <p>The name of the affiliate.</p>
    user_name (string): <p>The shopee user name or affiliate name for this affiliate.</p>
    portrait_url (string): <p>The url of affiliate's portrait</p>
    popular_social_media (object[]): <p>The popular social media of this affiliate.</p>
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
    promote_category_ids (int64[]): <p>Three promote category ids for this affiliate</p>
    top_popular_contents (object[]): <p>Top popular contents of this affiliate.&nbsp;</p>
      platform (string): <p>The platform of this affiliate's content.</p>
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
		"total_count": 200,
		"affiliate_list": {
			"affiliate_id": 12345678,
			"affiliate_name": "affiliate a",
			"user_name": "ss",
			"portrait_url": "-",
			"popular_social_media": [
				{
					"platform": "meta",
					"follower_count": 0
				}
			],
			"social_medias": [
				{
					"platform": "shopee live",
					"follower_count": 1000,
					"social_media_user_name": "dafffd"
				}
			],
			"total_click": 10000,
			"order_range": [
				200,
				400
			],
			"gmv_range": [
				100000000,
				500000000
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
					"cover_url": "https://123456",
					"media_url": "-"
				}
			],
			"top_selling_products": [
				{
					"item_id": 12345678
				}
			]
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/query_affiliate_list?access_token=access_token&affiliate_id_list=1%2C2%2C3&name=ddd&partner_id=partner_id&query_type=1&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
