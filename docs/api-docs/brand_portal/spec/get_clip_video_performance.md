# v2.principal.get_clip_video_performance

method: POST  path: /api/v2/principal/get_clip_video_performance

## Request Parameters

- start_date (string) REQUIRED
  sample: 2026-01-01
  desc: <p>Start date of the requested period in YYYY-MM-DD format.<br /><br />Limitations:</p><p>- Must use the YYYY-MM-DD format.</p><p>- Must be a valid ca
- end_date (string) REQUIRED
  sample: 2026-01-31
  desc: <p>End date of the requested period in YYYY-MM-DD format.<br /><br />Limitations:<br /><br />- Must use the YYYY-MM-DD format.<br /><br />- Must be a 
- timezone (string) REQUIRED
  sample: GMT+8
  desc: <p>Timezone used for date boundary calculation, selectable date validation, and timestamp conversion.<br /><br />Limitations:</p><p>- Enum values: [\"
- granularity (string) REQUIRED
  sample: month
  desc: <p>Aggregation granularity that determines the validation rules for the requested date range and the reporting period.</p><p><br /></p><p>Limitations:
- video_list (object[]) REQUIRED
  desc: <p>List of video clip query targets.</p><p><br /></p><p>Limitations:</p><p>- Must contain at least one object.</p><p>- Must contain at most 100 object
    - shop_id (int64) REQUIRED
      sample: 181050132
      desc: <p>Shop identifier that owns the specified videos.<br /><br />Limitations:</p><p>- Required for every object in video_list.</p><p>- Must belong to the
    - video_ids (int64[]) REQUIRED
      sample: [1453493,1453494]
      desc: <p>List of video identifiers to be queried under the specified shop.<br /><br />Limitations:</p><p>- Required for every object in video_list.</p><p>- 
    - currency (string) REQUIRED
      sample: LOCAL
      desc: <p>Currency used for amount-based metrics for the specified videos.<br /><br />Limitations:</p><p>- Optional for every object in video_list.</p><p>- S
- page_size (int64) REQUIRED
  sample: 100
  desc: <p>Number of detail records to return in the current response page.</p><p><br /></p><p>Limitations:</p><p>- Only supported when video_list is omitted 
- cursor (int64) REQUIRED
  sample: 100
  desc: <p>Zero-based offset of the first detail record to return.</p><p><br /></p><p>Limitations:</p><p>- Only supported when video_list is omitted or an emp

## Response Parameters

request_id (string): <p>The identifier for an API request, used for troubleshooting and log tracing.</p>
error (string): <p>Indicate error type if any error happened. Empty string if no error.</p>
message (string): <p>Indicate error details if any error happened. Empty string if no error.</p>
response (object): <p>Business response payload. See Business Response Parameters below.</p>
  summary (object[]): <p>Aggregated summary metrics for the requested date range, representing the overall performance of the selected videos.
    currency (string): <p>Currency code used for all amount-based metrics in the summary.</p>
    total_views (int64): <p>Total views from the selected videos.</p>
    unique_viewers (int64): <p>Number of video viewers in the selected period. Note: This data is unavailable when you select by month, by quarter, 
    video_duration (float): <p>Video duration in minutes.</p>
    average_views_duration (float): <p>Average viewing duration per video in minutes.</p>
    likes (int64): <p>Number of Like clicks from the selected videos.</p>
    comments (int64): <p>Number of comments generated from the selected videos.</p>
    share (int64): <p>Number of shares created from the selected videos.</p>
    total_unique_buyers (int64): <p>Number of unique buyers who placed order from the selected videos. Note: This data is unavailable when you select by 
    atc_units (int64): <p>Number of Add To Cart button clicks for all products in the orange bag during the selected videos.</p>
    units_sold (int64): <p>Number of items sold from placed orders during the selected videos.</p>
    orders (int64): <p>Number of placed orders (paid and unpaid) during the selected videos, including cancelled orders.</p>
    sales (float): <p>Value of placed orders (paid and unpaid) from the selected videos in the period, reflecting the sales amount received
    conversion_rate (float): <p>Video orders / total video views.</p>
  details (object[]): <p>List of video-level detail records that returns performance metrics for each selected video within the requested date
    region (string): <p>Region code of the shop that owns this video.</p>
    currency (string): <p>Currency code used for all amount-based metrics of this video item.</p>
    shop_id (int64): <p>Shop identifier that owns this video.</p>
    shop_name (string): <p>Shop name that owns this video.</p>
    video_id (int64): <p>Video identifier.</p>
    video_name (string): <p>Video name.</p>
    total_views (int64): <p>Total views from this video.</p>
    unique_viewers (int64): <p>Number of video viewers in the selected period. Note: This data is unavailable when you select by month, by quarter, 
    video_duration (float): <p>Video duration in minutes.</p>
    average_views_duration (float): <p>Average viewing duration per video in minutes.</p>
    likes (int64): <p>Number of Like clicks from this video.</p>
    comments (int64): <p>Number of comments generated from this video.</p>
    share (int64): <p>Number of shares created from this video.</p>
    total_unique_buyers (int64): <p>Number of unique buyers who placed order from this video. Note: This data is unavailable when you select by month, by
    atc_units (int64): <p>Number of Add To Cart button clicks for all products in the orange bag during this video.</p>
    units_sold (int64): <p>Number of items sold from placed orders during this video.</p>
    orders (int64): <p>Number of placed orders (paid and unpaid) during this video, including cancelled orders.</p>
    sales (float): <p>Value of placed orders (paid and unpaid) from this video in the period, reflecting the sales amount received by selle
    conversion_rate (float): <p>Video orders / total video views.</p>
  next_cursor (int64): <p>Offset to be used in the next request for fetching the next page of detail records.</p><p><br /></p><p>Notes:</p><p>-

## Response Sample

```json
{
	"request_id": "0b9847f8-9091-44ea-9eb1-59f3ce3bdf83",
	"error": "",
	"message": "",
	"response": {
		"summary": [
			{
				"currency": "USD",
				"total_views": 575,
				"unique_viewers": 441,
				"video_duration": 2.5,
				"average_views_duration": 44.3968253968254,
				"likes": 89,
				"comments": 3,
				"share": 2,
				"total_unique_buyers": 2,
				"atc_units": 14,
				"units_sold": 2,
				"orders": 2,
				"sales": 420,
				"conversion_rate": 0.0034782608695652175
			}
		],
		"details": [
			{
				"region": "SG",
				"currency": "LOCAL",
				"shop_id": 181050132,
				"shop_name": "Huawei Official Store",
				"video_id": 1453493,
				"video_name": "HUAWEI Mid-Month Madness",
				"total_views": 575,
				"unique_viewers": 441,
				"video_duration": 2.5,
				"average_views_duration": 44.3968253968254,
				"likes": 89,
				"comments": 3,
				"share": 2,
				"total_unique_buyers": 2,
				"atc_units": 14,
				"units_sold": 2,
				"orders": 2,
				"sales": 420,
				"conversion_rate": 0.0034782608695652175
			}
		],
		"next_cursor": 100
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/principal/get_clip_video_performance?access_token=access_token&partner_id=partner_id&principal_id=principal_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"cursor\": 100,
   \"end_date\": \"2026-01-31\",
   \"granularity\": \"month\",
   \"page_size\": 100,
   \"start_date\": \"2026-01-01\",
   \"timezone\": \"GMT+8\",
   \"video_list\": [
      {
         \"currency\": \"LOCAL\",
         \"shop_id\": 181050132,
         \"video_ids\": [
            1453493,
            1453494
         ]
      }
   ]
}")
.asString();
```
