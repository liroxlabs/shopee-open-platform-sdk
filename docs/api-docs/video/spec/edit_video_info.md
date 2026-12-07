# v2.video.edit_video_info

method: POST  path: /api/v2/video/edit_video_info

## Request Parameters

- video_upload_list (object[]) REQUIRED
  desc: <p>Video information collection, no more than 5.</p>
    - video_upload_id (string) REQUIRED
      sample: sg-11110199-6v99e-mgezdwct5eyya0
      desc: <p>ID of uploaded video. Obtain from v2.media.get_video_upload_result.</p>
    - caption (string) REQUIRED
      sample: this is a test video
      desc: <p>Description of the Shopee Video.</p>
    - cover_image_url (string) REQUIRED
      sample: https://down-sg.img.susercontent.com/sg-11110199-6v99e-mgezdwct5eyya0_pack_v1_1000001_1
      desc: <p>Selected cover image url of the Shopee Video. Obtain from v2.video.get_cover_list.</p>
    - item_info (object[]) REQUIRED
      desc: <p>List of products to be linked with the Shopee Video, no more than 6.</p>
        - item_id (int64) REQUIRED
          sample: 2
          desc: <p>Shopee's unique identifier for an item.</p>
        - custom_item_name (string) REQUIRED
          sample: item display name
          desc: <p>Product display name in Shopee Video.</p>
    - allow_info (object) REQUIRED
      desc: <p>Whether allow stitch and duet.</p>
        - allow_duet (boolean) REQUIRED
          sample: true
          desc: <p>Whether allow duet.</p>
        - allow_stitch (boolean) REQUIRED
          sample: true
          desc: <p>Whether allow stitch.</p>
    - scheduled_info (object) REQUIRED
      desc: <p>When&nbsp;scheduled_post is true, scheduled_post_time must not empty.</p><p>When&nbsp;scheduled_post is false, scheduled_post_time must empty.</p>
        - scheduled_post (boolean) REQUIRED
          sample: true
          desc: <p>Whether post it to Shopee Video at scheduled time.</p>
        - scheduled_post_time (timestamp) REQUIRED
          sample: 1761734929450
          desc: <p>Scheduled post time, millisecond timestamp. When&nbsp;scheduled_post is true, scheduled_post_time must not empty.</p>
- aigc_label (boolean) REQUIRED
  sample: true
  desc: <p>Indicates whether the video contains AI-generated or AI-assisted content, such as visuals, voice, avatars, or scripts. Set to true if it does; othe

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  success_list (string[]): <p>The list of video_upload_id edit successfully.</p>
  failure_list (object[]): <p>The list of video_upload_id edit failed.</p>
    fail_video_upload_id (string): <p>Failed&nbsp;video_upload_id.</p>
    failed_reason (string): <p>Failed&nbsp;reason of the corresponding video_upload_id.</p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"request_id": "07af0e73-f806-4b09-af22-d28a72eae63a",
	"response": {
		"success_list": [
			"sg-11110199-6v99e-mgezdwct5eyya0"
		],
		"failure_list": [
			{
				"fail_video_upload_id": "sg-11110199-6v99e-mgezdwct5eyya0",
				"failed_reason": "can not edit video info,please retry"
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/video/edit_video_info?access_token=access_token&partner_id=partner_id&sign=sign&timestamp=timestamp&user_id=user_id")
.header("Content-Type","application/json")
.body("{
   \"aigc_label\": true,
   \"video_upload_list\": [
      {
         \"allow_info\": {
            \"allow_duet\": true,
            \"allow_stitch\": true
         },
         \"caption\": \"this is a test video\",
         \"cover_image_url\": \"https://down-sg.img.susercontent.com/sg-11110199-6v99e-mgezdwct5eyya0_pack_v1_1000001_1\",
         \"item_info\": [
            {
               \"custom_item_name\": \"item display name\",
               \"item_id\": 2
            }
         ],
         \"scheduled_info\": {
            \"scheduled_post\": true,
            \"scheduled_post_time\": 1761734929450
         },
         \"video_upload_id\": \"sg-11110199-6v99e-mgezdwct5eyya0\"
      }
   ]
}")
.asString();
```
