# v2.principal.get_principal_video_performance

method: POST  path: /api/v2/principal/get_principal_video_performance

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
- region_list (object[]) REQUIRED
  desc: <p>Optional list of principal regions to be queried.</p><p><br /></p><p>Limitations:</p><p>- When omitted or empty, the API queries all regions belong
    - region (string) REQUIRED
      sample: MY
      desc: <p>Region code to be queried.<br /><br />Limitations:</p><p>- Required for every region object in region_list.</p><p>- Must be a valid region code sup
    - currency (string) REQUIRED
      sample: USD
      desc: <p>Currency used for amount-based metrics for the region.<br /><br />Limitations:</p><p>- Optional for every region object in region_list.</p><p>- Sup

## Response Parameters

request_id (string): <p>The identifier for an API request, used for troubleshooting and log tracing.</p>
error (string): <p>Indicate error type if any error happened. Empty string if no error.</p>
message (string): <p>Indicate error details if any error happened. Empty string if no error.</p>
response (object): <p>Business response payload. See Business Response Parameters below.</p>
  summary (object[]): <p>Aggregated summary metrics for the requested date range, representing the overall video performance of the selected p
    currency (string): <p>Currency code used for all amount-based metrics in the summary. Summary values are returned in USD.</p>
    orders (int64): <p>Number of placed orders (paid and unpaid) during your Video, including cancelled orders.</p>
    likes (int64): <p>Number of Like clicks from all videos.</p>
    comments (int64): <p>Number of comments generated from all videos.</p>
    share (int64): <p>Number of shares created from all videos.</p>
    sales (float): <p>Value of placed orders (paid and unpaid) from all videos in the period, reflecting the sales amount received by selle
    units_sold (int64): <p>Number of items sold from placed orders during your Video.</p>
    effective_views (int64): <p>Number of views from the video that lasted for more than 3 seconds.</p>
    unique_viewers (int64): <p>Number of video viewers in the selected period. Note: This data is unavailable when you select by month, by quarter, 
    total_video_duration (float): <p>Total duration of your videos in minutes. This field is returned only in summary.</p>
    atc_units (int64): <p>Number of Add To Cart button clicks for all products in the orange bag during your Video.</p>
    average_video_duration (float): <p>Average duration of your videos in minutes.</p>
    average_views_duration (float): <p>Average viewing duration per video in minutes.</p>
    total_unique_buyers (int64): <p>Number of unique buyers who placed order from your Video. Note: This data is unavailable when you select by month, by
    conversion_rate (float): <p>Video orders / effective video views.</p>
  details (object[]): <p>List of region-level detail records that returns video performance metrics for each selected region within the reques
    region (string): <p>Region code of this detail item.</p>
    currency (string): <p>Currency code used for all amount-based metrics of this region item.</p>
    orders (int64): <p>Number of placed orders (paid and unpaid) during your Video, including cancelled orders.</p>
    likes (int64): <p>Number of Like clicks from all videos.</p>
    comments (int64): <p>Number of comments generated from all videos.</p>
    share (int64): <p>Number of shares created from all videos.</p>
    sales (float): <p>Value of placed orders (paid and unpaid) from all videos in the period, reflecting the sales amount received by selle
    units_sold (int64): <p>Number of items sold from placed orders during your Video.</p>
    effective_views (int64): <p>Number of views from the video that lasted for more than 3 seconds.</p>
    unique_viewers (int64): <p>Number of video viewers in the selected period. Note: This data is unavailable when you select by month, by quarter, 
    atc_units (int64): <p>Number of Add To Cart button clicks for all products in the orange bag during your Video.</p>
    average_video_duration (float): <p>Average duration of your videos in minutes.</p>
    average_views_duration (float): <p>Average viewing duration per video in minutes.</p>
    total_unique_buyers (int64): <p>Number of unique buyers who placed order from your Video. Note: This data is unavailable when you select by month, by
    conversion_rate (float): <p>Video orders / effective video views.</p>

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
				"orders": 5,
				"likes": 2,
				"comments": 0,
				"share": 3,
				"sales": 853.395968,
				"units_sold": 5,
				"effective_views": 651,
				"unique_viewers": 771,
				"total_video_duration": 0.1,
				"atc_units": 31,
				"average_video_duration": 0.1,
				"average_views_duration": 2.1,
				"total_unique_buyers": 4,
				"conversion_rate": 0.0020601565718994645
			}
		],
		"details": [
			{
				"region": "SG",
				"currency": "LOCAL",
				"orders": 5,
				"likes": 2,
				"comments": 0,
				"share": 3,
				"sales": 1090,
				"units_sold": 5,
				"effective_views": 651,
				"unique_viewers": 771,
				"atc_units": 31,
				"average_video_duration": 0.1,
				"average_views_duration": 2.63,
				"total_unique_buyers": 4,
				"conversion_rate": 0.0020601565718994645
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/principal/get_principal_video_performance?access_token=access_token&partner_id=partner_id&principal_id=principal_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"end_date\": \"2026-01-31\",
   \"granularity\": \"month\",
   \"region_list\": [
      {
         \"currency\": \"USD\",
         \"region\": \"MY\"
      }
   ],
   \"start_date\": \"2026-01-01\",
   \"timezone\": \"GMT+8\"
}")
.asString();
```
