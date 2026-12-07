# v2.video.get_video_detail

method: GET  path: /api/v2/video/get_video_detail

## Request Parameters

- video_upload_id (string) REQUIRED
  sample: sg-11110199-6v99e-mgezdwct5eyya0
  desc: <p>You can only select one from video_upload_id and post_id:&nbsp;</p><p>- If you want to get detail information of video with draft status, please pa
- post_id (string) REQUIRED
  sample: YwOo_gZqCACXbM0UAAAAAA==
  desc: <p>You can only select one from video_upload_id and post_id:&nbsp;</p><p>- If you want to get detail information of video with draft status, please pa

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  video_upload_id (string): <p>ID of uploaded video.</p>
  post_id (string): <p>The unique identifier for post Shopee Video. Only have value when the video status is 300 (POSTED).</p>
  post_time (timestamp): <p>The time when the video post to Shopee Video. Only have value when the video status is 300 (POSTED).</p>
  video_url (string): <p>Video play url.</p>
  status (int32): <p>Video current status. Applicable values:</p><p>200: DRAFT<br />300: POSTED</p><p>400: DELETED</p><p>500: SCHEDULED<br
  cover_image_url (string): <p>Cover image url of the Shopee Video.</p>
  caption (string): <p>Description of the Shopee Video.</p>
  duration (int32): <p>Video duration time in millisecond.</p>
  views (int64): <p>View count of post Shopee Video. Only have value when the video status is 300 (POSTED).</p>
  likes (int64): <p>Like count of post Shopee Video. Only have value when the video status is 300 (POSTED).</p>
  comments (int64): <p>Comment count the post Shopee Video.&nbsp;Only have value when the video status is 300 (POSTED).</p>
  has_performance (boolean): <p>Whether there is video metric data.</p>
  item_list (object[]): <p>List of products linked with the Shopee Video.</p>
    shop_id (int64): <p>Shopee's unique identifier for a shop of the item.</p>
    item_id (int64): <p>Shopee's unique identifier for an item.</p>
    item_name (string): <p>Name of the item.</p>
    custom_item_name (string): <p>Name of the item displayed on Shopee Video (max 255 characters).</p>
    item_cover_image_url (string): <p>Cover image url of the item.</p>
    min_price (float): <p>Min price of the item.</p>
    max_price (float): <p>Max price of the item.</p>
    stock (int64): <p>Stock of the item.</p>
  allow_info (object): <p>Whether allow stitch and duet.</p>
    allow_stitch (boolean): <p>Whether allow stitch.</p>
    allow_duet (boolean): <p>Whether allow duet.</p>
  scheduled_info (object): <p>When&nbsp;scheduled_post is true, scheduled_post_time must not empty.</p><p>When&nbsp;scheduled_post is false, schedu
    scheduled_post (boolean): <p>Whether post it to Shopee Video at scheduled time.</p>
    scheduled_post_time (timestamp): <p>Scheduled post time, millisecond timestamp.</p>
  update_time (timestamp): <p>The lasted update time the video.</p>
aigc_label (boolean): <p>Whether the video contains AI-generated or AI-assisted content, such as visuals, voice, avatars, or scripts. Returns 

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"request_id": "2af852cd-7420-4714-b7cd-33317f6fe548",
	"response": {
		"video_upload_id": "id-11110201-6ko2m-mczrffx878mba3",
		"post_id": "YwOo_gZqCACXbM0UAAAAAA==",
		"post_time": 1761188662147,
		"video_url": "https://down-bs-id.vod.susercontent.com/c3/50007225/201/A3oxONdWALgpg8thEbEBACc.mp4",
		"status": 300,
		"cover_image_url": "https://down-sp-id.vod.susercontent.com/c3/50007225/201/A3oyOUXSAFAbg8thIfYBBgAn.jpg",
		"caption": "#tt Tt1",
		"duration": 6866,
		"views": 1,
		"likes": 1,
		"comments": 1,
		"has_performance": false,
		"item_list": [
			{
				"shop_id": 0,
				"item_id": 34002,
				"item_name": "seller discount",
				"custom_item_name": "-",
				"item_cover_image_url": "-",
				"min_price": 100000,
				"max_price": 100000,
				"stock": 10
			}
		],
		"allow_info": {
			"allow_stitch": true,
			"allow_duet": true
		},
		"scheduled_info": {
			"scheduled_post": true,
			"scheduled_post_time": 1761734929450
		},
		"update_time": 1761188662147
	},
	"aigc_label": true
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/video/get_video_detail?access_token=access_token&partner_id=partner_id&post_id=YwOo_gZqCACXbM0UAAAAAA%3D%3D&sign=sign&timestamp=timestamp&user_id=user_id&video_upload_id=sg-11110199-6v99e-mgezdwct5eyya0")
.asString();
```
