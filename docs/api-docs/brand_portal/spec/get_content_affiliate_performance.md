# v2.principal.get_content_affiliate_performance

method: POST  path: /api/v2/principal/get_content_affiliate_performance

## Request Parameters

- start_date (string) REQUIRED
  sample: 2026-01-01
  desc: <p>Start date of the requested period in YYYY-MM-DD format.<br /><br />Limitations:</p><p>- Must use the YYYY-MM-DD format.</p><p>- Must be a valid ca
- end_date (string) REQUIRED
  sample: 2026-01-01
  desc: <p>End date of the requested period in YYYY-MM-DD format.<br /><br />Limitations:<br /><br />- Must use the YYYY-MM-DD format.<br /><br />- Must be a 
- timezone (string) REQUIRED
  sample: GMT+8
  desc: <p>Timezone used for date boundary calculation, selectable date validation, and timestamp conversion.<br /><br />Limitations:</p><p>- Enum values: [\"
- granularity (string) REQUIRED
  sample: day
  desc: <p>Aggregation granularity that determines the validation rules for the requested date range and the reporting period.</p><p><br /></p><p>Limitations:
- content_list (object[]) REQUIRED
  desc: <p>List of shops and content IDs to be queried.</p><p><br /></p><p>Limitations:</p><p>- If omitted or set to [], the API returns all eligible content 
    - shop_id (int64) REQUIRED
      sample: 181050132
      desc: <p>Shop identifier of the target shop to be queried.</p><p>Limitations:</p><p>- Required for every shop object in content_list.</p><p>- Must belong to
    - content_ids (int64[]) REQUIRED
      sample: [1388859,1388860]
      desc: <p>List of content IDs under the specified shop_id to be queried.</p><p><br /></p><p>Limitations:</p><p>- Required for every shop object in content_li
    - currency (string) REQUIRED
      sample: LOCAL
      desc: <p>Currency used for amount-based metrics for the specified content items.<br /><br />Limitations:</p><p>- Optional for every object in content_list.<
- page_size (int64) REQUIRED
  sample: 100
  desc: <p>Number of detail records to return in the current response page.</p><p><br /></p><p>Limitations:</p><p>- Only supported when content_list is omitte
- cursor (int64) REQUIRED
  sample: 0
  desc: <p>Zero-based offset of the first detail record to return.</p><p><br /></p><p>Limitations:</p><p>- Only supported when content_list is omitted or an e

## Response Parameters

request_id (string): <p>The identifier for an API request, used for troubleshooting and log tracing.</p>
error (string): <p>Indicate error type if any error happened. Empty string if no error.</p>
message (string): <p>Indicate error details if any error happened. Empty string if no error.</p>
response (object): <p>Business response payload. See Business Response Parameters below.</p>
  summary (object[]): <p>Aggregated summary metrics for the requested date range, representing the overall affiliate performance of the select
    currency (string): <p>Currency code used for all amount-based metrics in the summary.</p>
    views (int64): <p>Total content views generated during the selected period.</p>
    likes (int64): <p>Total content likes generated during the selected period.</p>
    comments (int64): <p>Total content comments generated during the selected period.</p>
    sales_placed (float): <p>Total value of placed orders generated through affiliate marketing during the selected period. Placed orders are orde
    sales_confirmed (float): <p>Total value of confirmed orders generated through affiliate marketing during the selected period. Confirmed orders ar
    units_sold_placed (int64): <p>Total number of items sold in placed orders generated through affiliate marketing during the selected period.</p>
    units_sold_confirmed (int64): <p>Total number of items sold in confirmed orders generated through affiliate marketing during the selected period.</p>
    orders_placed (int64): <p>Total number of placed orders generated through affiliate marketing during the selected period. Placed orders are ord
    orders_confirmed (int64): <p>Total number of confirmed orders generated through affiliate marketing during the selected period. Confirmed orders a
  details (object[]): <p>List of content-level detail records that returns affiliate performance metrics for each selected content item within
    region (string): <p>Region code of the shop that owns this content item.</p>
    currency (string): <p>Currency code used for all amount-based metrics of this content item.</p>
    shop_id (int64): <p>Shop identifier that owns this content item.</p>
    shop_name (string): <p>Shop name that owns this content item.</p>
    content_id (int64): <p>Affiliate content identifier.</p>
    content_name (string): <p>Affiliate content name.</p>
    views (int64): <p>Total content views generated during the selected period for this content item.</p>
    likes (int64): <p>Total content likes generated during the selected period for this content item.</p>
    comments (int64): <p>Total content comments generated during the selected period for this content item.</p>
    sales_placed (float): <p>Total value of placed orders generated through affiliate marketing during the selected period for this content item. 
    sales_confirmed (float): <p>Total value of confirmed orders generated through affiliate marketing during the selected period for this content ite
    units_sold_placed (int64): <p>Total number of items sold in placed orders generated through affiliate marketing during the selected period for this
    units_sold_confirmed (int64): <p>Total number of items sold in confirmed orders generated through affiliate marketing during the selected period for t
    orders_placed (int64): <p>Total number of placed orders generated through affiliate marketing during the selected period for this content item.
    orders_confirmed (int64): <p>Total number of confirmed orders generated through affiliate marketing during the selected period for this content it
  next_cursor (int64): <p>Offset to be used in the next request for fetching the next page of detail records.</p><p>Notes:</p><p>- Returned onl

## Response Sample

```json
{
	"request_id": "f40a50aa-a1fe-466a-b1b4-0a145590db52",
	"error": "",
	"message": "",
	"response": {
		"summary": [
			{
				"currency": "LOCAL",
				"views": 57843,
				"likes": 10278,
				"comments": 459,
				"sales_placed": 6792.25,
				"sales_confirmed": 6792.25,
				"units_sold_placed": 24,
				"units_sold_confirmed": 24,
				"orders_placed": 26,
				"orders_confirmed": 24
			}
		],
		"details": [
			{
				"region": "SG",
				"currency": "LOCAL",
				"shop_id": 181050132,
				"shop_name": "Huawei Official Store",
				"content_id": 1388859,
				"content_name": "Huawei Brand Day sale!",
				"views": 57843,
				"likes": 10278,
				"comments": 459,
				"sales_placed": 6792.25,
				"sales_confirmed": 6792.25,
				"units_sold_placed": 24,
				"units_sold_confirmed": 24,
				"orders_placed": 26,
				"orders_confirmed": 24
			}
		],
		"next_cursor": 100
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/principal/get_content_affiliate_performance?access_token=access_token&partner_id=partner_id&principal_id=principal_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"content_list\": [
      {
         \"content_ids\": [
            1388859,
            1388860
         ],
         \"currency\": \"LOCAL\",
         \"shop_id\": 181050132
      }
   ],
   \"cursor\": 0,
   \"end_date\": \"2026-01-01\",
   \"granularity\": \"day\",
   \"page_size\": 100,
   \"start_date\": \"2026-01-01\",
   \"timezone\": \"GMT+8\"
}")
.asString();
```
