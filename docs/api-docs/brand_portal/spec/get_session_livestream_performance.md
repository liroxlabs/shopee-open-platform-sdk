# v2.principal.get_session_livestream_performance

method: POST  path: /api/v2/principal/get_session_livestream_performance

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
- session_list (object[]) REQUIRED
  desc: <p>List of livestream session query targets.</p><p><br /></p><p>Limitations:</p><p>- Must contain at least one object.</p><p>- Must contain at most 10
    - shop_id (int64) REQUIRED
      sample: 181050132
      desc: <p>Shop identifier that owns the specified livestream sessions.<br /><br />Limitations:</p><p>- Required for every object in session_list.</p><p>- Mus
    - session_ids (int64[]) REQUIRED
      sample: [1453493,1453494]
      desc: <p>List of livestream session identifiers to be queried under the specified shop.<br /><br />Limitations:</p><p>- Required for every object in session
    - currency (string) REQUIRED
      sample: LOCAL
      desc: <p>Currency used for amount-based metrics for the specified livestream sessions.<br /><br />Limitations:</p><p>- Optional for every object in session_
- page_size (int64) REQUIRED
  sample: 100
  desc: <p>Number of detail records to return in the current response page.</p><p><br /></p><p>Limitations:</p><p>- Only supported when session_list is omitte
- cursor (int64) REQUIRED
  sample: 0
  desc: <p>Zero-based offset of the first detail record to return.</p><p><br /></p><p>Limitations:</p><p>- Only supported when session_list is omitted or an e

## Response Parameters

request_id (string): <p>The identifier for an API request, used for troubleshooting and log tracing.</p>
error (string): <p>Indicate error type if any error happened. Empty string if no error.</p>
message (string): <p>Indicate error details if any error happened. Empty string if no error.</p>
response (object): <p>Business response payload. See Business Response Parameters below.</p>
  summary (object[]): <p>Aggregated summary metrics for the requested date range, representing the overall livestream session performance of t
    currency (string): <p>Currency code used for all amount-based metrics in the summary. Summary values are returned in USD.</p>
    likes (int64): <p>Total number of likes in the selected livestream sessions.</p>
    comments (int64): <p>Total number of comments acquired during the selected livestream sessions.</p>
    buyers (int64): <p>Number of unique buyers who placed orders from the selected livestream sessions.</p>
    orders (int64): <p>Number of placed orders (paid and unpaid) during the selected livestream sessions, including cancelled orders.</p>
    total_views (int64): <p>Total views from the selected livestream sessions.</p>
    unique_viewers (int64): <p>Total unique viewers from the selected livestream sessions.</p>
    total_live_duration (int64): <p>Total duration of the selected livestream sessions.</p>
    average_views_duration (float): <p>Average time viewers watch the selected livestream sessions.</p>
    new_followers (int64): <p>Total followers gained from the selected livestream sessions.</p>
    atc_units (int64): <p>Number of Add To Cart button clicks for all products in the orange bag during the selected livestream sessions.</p>
    units_sold (int64): <p>Number of items sold from placed orders during the selected livestream sessions.</p>
    sales_gross (float): <p>Value of placed orders (paid and unpaid) during the selected livestream sessions, reflecting the sales amount receive
    sales_net (float): <p>Value of placed orders (paid and unpaid) during the selected livestream sessions, reflecting the sales amount receive
    conversion_rate (float): <p>Livestream orders / Livestream views.</p>
  details (object[]): <p>List of livestream session-level detail records that returns performance metrics for each selected session within the
    region (string): <p>Region code of the shop that owns this livestream session.</p>
    currency (string): <p>Currency code used for all amount-based metrics of this livestream session item.</p>
    likes (int64): <p>Total number of likes in this livestream session.</p>
    comments (int64): <p>Total number of comments acquired during this livestream session.</p>
    buyers (int64): <p>Number of unique buyers who placed orders from this livestream session.</p>
    orders (int64): <p>Number of placed orders (paid and unpaid) during this livestream session, including cancelled orders.</p>
    shop_id (int64): <p>Shop identifier that owns this livestream session.</p>
    shop_name (string): <p>Shop name that owns this livestream session.</p>
    session_id (int64): <p>Livestream session identifier.</p>
    session_name (string): <p>Livestream session name.</p>
    total_views (int64): <p>Total views from this livestream session.</p>
    unique_viewers (int64): <p>Total unique viewers from this livestream session.</p>
    total_live_duration (int64): <p>Total duration of this livestream session.</p>
    average_views_duration (float): <p>Average time viewers watch this livestream session.</p>
    new_followers (int64): <p>Total followers gained from this livestream session.</p>
    atc_units (int64): <p>Number of Add To Cart button clicks for all products in the orange bag during this livestream session.</p>
    units_sold (int64): <p>Number of items sold from placed orders during this livestream session.</p>
    sales_gross (float): <p>Value of placed orders (paid and unpaid) during this livestream session, reflecting the sales amount received by sell
    sales_net (float): <p>Value of placed orders (paid and unpaid) during this livestream session, reflecting the sales amount received by sell
    conversion_rate (float): <p>Livestream orders / Livestream views.</p>
  next_cursor (int64): <p>Offset to be used in the next request for fetching the next page of detail records.</p><p>Notes:</p><p>- Returned onl

## Response Sample

```json
{
	"request_id": "bb8d45e5-db10-4de4-8fb6-56d2fb316996",
	"error": "",
	"message": "",
	"response": {
		"summary": [
			{
				"currency": "USD",
				"likes": 11841,
				"comments": 2007,
				"buyers": 448,
				"orders": 508,
				"total_views": 201558,
				"unique_viewers": 141232,
				"total_live_duration": 1025729,
				"average_views_duration": 47.39170301348136,
				"new_followers": 468,
				"atc_units": 4402,
				"units_sold": 523,
				"sales_gross": 120130.36750199998,
				"sales_net": 90505.17313499999,
				"conversion_rate": 0.002520366346163387
			}
		],
		"details": [
			{
				"region": "SG",
				"currency": "LOCAL",
				"likes": 89,
				"comments": 3,
				"buyers": 2,
				"orders": 2,
				"shop_id": 181050132,
				"shop_name": "Huawei Official Store",
				"session_id": 1453493,
				"session_name": "HUAWEI Mid-Month Madness",
				"total_views": 575,
				"unique_viewers": 441,
				"total_live_duration": 7262,
				"average_views_duration": 44.3968253968254,
				"new_followers": 1,
				"atc_units": 14,
				"units_sold": 2,
				"sales_gross": 420,
				"sales_net": 420,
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
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/principal/get_session_livestream_performance?access_token=access_token&partner_id=partner_id&principal_id=principal_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"cursor\": 0,
   \"end_date\": \"2026-01-31\",
   \"granularity\": \"month\",
   \"page_size\": 100,
   \"session_list\": [
      {
         \"currency\": \"LOCAL\",
         \"session_ids\": [
            1453493,
            1453494
         ],
         \"shop_id\": 181050132
      }
   ],
   \"start_date\": \"2026-01-01\",
   \"timezone\": \"GMT+8\"
}")
.asString();
```
