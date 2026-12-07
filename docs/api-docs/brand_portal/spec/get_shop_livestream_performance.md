# v2.principal.get_shop_livestream_performance

method: POST  path: /api/v2/principal/get_shop_livestream_performance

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
- shop_list (object[]) REQUIRED
  desc: <p>List of shops to be queried. This field is optional. If omitted or passed as an empty array, the API will return data for all shops under the speci
    - shop_id (int64) REQUIRED
      sample: 181050132
      desc: <p>Shop identifier of the target shop to be queried.<br /><br />Limitations:<br />- Required for every shop object when shop_list is provided as a non
    - currency (string) REQUIRED
      sample: USD
      desc: <p>Currency used for amount-based metrics for the shop.<br /><br />Limitations:</p><p>- Optional for every shop object in shop_list.</p><p>- Supported

## Response Parameters

request_id (string): <p>The identifier for an API request, used for troubleshooting and log tracing.</p>
error (string): <p>Indicate error type if any error happened. Empty string if no error.</p>
message (string): <p>Indicate error details if any error happened. Empty string if no error.</p>
response (object): <p>Business response payload. See Business Response Parameters below.</p>
  summary (object[]): <p>Aggregated summary metrics for the requested date range, representing the overall livestream performance of the reque
    currency (string): <p>Currency code used for all amount-based metrics in the summary. Summary values are returned in USD.</p>
    orders (int64): <p>Number of placed orders (paid and unpaid) during your Livestream, including cancelled orders.</p>
    buyers (int64): <p>Number of unique buyers who placed order from your Livestream.</p>
    likes (int64): <p>Total number of likes in your Livestream.</p>
    comments (int64): <p>Total number of comments acquired during your Livestream.</p>
    sales_gross (float): <p>Value of placed orders (paid and unpaid) during your Livestream, reflecting the sales amount received by sellers afte
    units_sold (int64): <p>Number of items sold from placed orders during your Livestream.</p>
    total_views (int64): <p>Total views from your Livestream.</p>
    total_live_duration (int64): <p>Total duration of your Livestream.</p>
    unique_viewers (int64): <p>Total unique viewers from your Livestream.</p>
    atc_units (int64): <p>Number of Add To Cart button clicks for all products in the orange bag during your Livestream.</p>
    total_livestreams (int64): <p>Total count of Livestream sessions in the selected period.</p>
    average_live_duration (float): <p>Average duration of your Livestream.</p>
    average_views_duration (float): <p>Average time viewers watch your Livestreams.</p>
    new_followers (int64): <p>Total followers gained from your Livestream.</p>
    new_buyers (int64): <p>Number of buyers who have not had placed orders (including paid and unpaid) via your Livestream in the past 365 days.
    existing_buyers (int64): <p>Number of buyers who have already had placed orders (including paid and unpaid) via your Livestream in the past 365 d
    sales_net (float): <p>Value of placed orders (paid and unpaid) during your Livestream, reflecting the sales amount received by sellers afte
    conversion_rate (float): <p>Livestream orders / Livestream views.</p>
  details (object[]): <p>List of shop-level detail records that returns livestream performance metrics for each selected shop within the reque
    region (string): <p>Region code of the shop.</p>
    currency (string): <p>Currency code used for all amount-based metrics of this shop item.</p>
    orders (int64): <p>Number of placed orders (paid and unpaid) during your Livestream, including cancelled orders.</p>
    buyers (int64): <p>Number of unique buyers who placed order from your Livestream.</p>
    likes (int64): <p>Total number of likes in your Livestream.</p>
    comments (int64): <p>Total number of comments acquired during your Livestream.</p>
    shop_id (int64): <p>Shop identifier.</p>
    shop_name (string): <p>Shop name.</p>
    sales_gross (float): <p>Value of placed orders (paid and unpaid) during your Livestream, reflecting the sales amount received by sellers afte
    units_sold (int64): <p>Number of items sold from placed orders during your Livestream.</p>
    total_views (int64): <p>Total views from your Livestream.</p>
    total_live_duration (int64): <p>Total duration of your Livestream.</p>
    unique_viewers (int64): <p>Total unique viewers from your Livestream.</p>
    atc_units (int64): <p>Number of Add To Cart button clicks for all products in the orange bag during your Livestream.</p>
    total_livestreams (int64): <p>Total count of Livestream sessions in the selected period.</p>
    average_live_duration (float): <p>Average duration of your Livestream.</p>
    average_views_duration (float): <p>Average time viewers watch your Livestreams.</p>
    new_followers (int64): <p>Total followers gained from your Livestream.</p>
    new_buyers (int64): <p>Number of buyers who have not had placed orders (including paid and unpaid) via your Livestream in the past 365 days.
    existing_buyers (int64): <p>Number of buyers who have already had placed orders (including paid and unpaid) via your Livestream in the past 365 d
    sales_net (float): <p>Value of placed orders (paid and unpaid) during your Livestream, reflecting the sales amount received by sellers afte
    conversion_rate (float): <p>Livestream orders / Livestream views.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "response": {
        "summary": [
            {
                "currency": "USD",
                "orders": 24544,
                "buyers": 20011,
                "likes": 822271,
                "comments": 122356,
                "sales_gross": 4939417.062404577,
                "units_sold": 25027,
                "total_views": 6041612,
                "total_live_duration": 8061951,
                "unique_viewers": 3850270,
                "atc_units": 220831,
                "total_livestreams": 472,
                "average_live_duration": 17080.40466101695,
                "average_views_duration": 47.91673441083353,
                "new_followers": 30726,
                "new_buyers": 19188,
                "existing_buyers": 823,
                "sales_net": 3478017.9173450004,
                "conversion_rate": 0.004062491930961472
            }
        ],
        "details": [
            {
                "region": "MY",
                "currency": "USD",
                "orders": 23767,
                "buyers": 19345,
                "likes": 800789,
                "comments": 119351,
                "shop_id": 123793634,
                "shop_name": "HUAWEI OFFICIAL STORE",
                "sales_gross": 4747505.5402737735,
                "units_sold": 24226,
                "total_views": 5702168,
                "total_live_duration": 6565127,
                "unique_viewers": 3616306,
                "atc_units": 214603,
                "total_livestreams": 313,
                "average_live_duration": 20974.846645367412,
                "average_views_duration": 47.33443242911413,
                "new_followers": 30022,
                "new_buyers": 18535,
                "existing_buyers": 810,
                "sales_net": 3332254.597736,
                "conversion_rate": 0.00416806379608598
            },
            {
                "region": "SG",
                "currency": "LOCAL",
                "orders": 777,
                "buyers": 666,
                "likes": 21482,
                "comments": 3005,
                "shop_id": 181050132,
                "shop_name": "Huawei Official Store",
                "sales_gross": 245043.32999999996,
                "units_sold": 801,
                "total_views": 339444,
                "total_live_duration": 1496824,
                "unique_viewers": 233964,
                "atc_units": 6228,
                "total_livestreams": 159,
                "average_live_duration": 9413.987421383648,
                "average_views_duration": 56.91718811441076,
                "new_followers": 704,
                "new_buyers": 653,
                "existing_buyers": 13,
                "sales_net": 186087.52,
                "conversion_rate": 0.0022890373669883692
            }
        ]
    },
    "request_id": "ad13785b-402c-4896-84df-6dc6c008f90d"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/principal/get_shop_livestream_performance?access_token=access_token&partner_id=partner_id&principal_id=principal_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"end_date\": \"2026-01-01\",
   \"granularity\": \"day\",
   \"shop_list\": [
      {
         \"currency\": \"USD\",
         \"shop_id\": 181050132
      }
   ],
   \"start_date\": \"2026-01-01\",
   \"timezone\": \"GMT+8\"
}")
.asString();
```
