# v2.principal.get_principal_affiliate_performance

method: POST  path: /api/v2/principal/get_principal_affiliate_performance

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
  summary (object[]): <p>Aggregated summary metrics for the requested date range, representing the overall affiliate performance of the reques
    currency (string): <p>Currency code used for all amount-based metrics in the summary. Summary values are returned in USD.</p>
    sales_placed (float): <p>Total value of placed orders generated through affiliate marketing during the selected period. Placed orders are orde
    sales_confirmed (float): <p>Total value of confirmed orders generated through affiliate marketing during the selected period. Confirmed orders ar
    units_sold_placed (int64): <p>Total number of items sold in placed orders generated through affiliate marketing during the selected period.</p>
    units_sold_confirmed (int64): <p>Total number of items sold in confirmed orders generated through affiliate marketing during the selected period.</p>
    orders_placed (int64): <p>Total number of placed orders generated through affiliate marketing during the selected period. Placed orders are ord
    orders_confirmed (int64): <p>Total number of confirmed orders generated through affiliate marketing during the selected period. Confirmed orders a
    estimated_commission_placed (float): <p>Estimated total payout from placed affiliate marketing orders during the selected period.</p>
    estimated_commission_confirmed (float): <p>Estimated total payout from confirmed affiliate marketing orders during the selected period.</p>
    roi_placed (float): <p>Return on Investment = Sales Placed / Estimated Commission Placed. It can be used to evaluate the efficiency of your 
    roi_confirmed (float): <p>Return on Investment = Sales Confirmed / Estimated Commission Confirmed. It can be used to evaluate the efficiency of
    buyers_placed (int64): <p>Total number of unique buyers who placed affiliate marketing orders from the selected principal during the selected p
    buyers_confirmed (int64): <p>Total number of unique buyers with confirmed affiliate marketing orders from the selected principal during the select
    new_buyers_placed (int64): <p>Total number of unique new buyers who placed affiliate marketing orders from the selected principal during the select
    new_buyers_confirmed (int64): <p>Total number of unique new buyers with confirmed affiliate marketing orders from the selected principal during the se
  details (object[]): <p>List of region-level detail records that returns affiliate performance metrics for each selected region within the re
    region (string): <p>Region code of this detail item.</p>
    currency (string): <p>Currency code used for all amount-based metrics of this region item.</p>
    sales_placed (float): <p>Total value of placed orders generated through affiliate marketing during the selected period for this region. Placed
    sales_confirmed (float): <p>Total value of confirmed orders generated through affiliate marketing during the selected period for this region. Con
    units_sold_placed (int64): <p>Total number of items sold in placed orders generated through affiliate marketing during the selected period for this
    units_sold_confirmed (int64): <p>Total number of items sold in confirmed orders generated through affiliate marketing during the selected period for t
    orders_placed (int64): <p>Total number of placed orders generated through affiliate marketing during the selected period for this region. Place
    orders_confirmed (int64): <p>Total number of confirmed orders generated through affiliate marketing during the selected period for this region. Co
    estimated_commission_placed (float): <p>Estimated total payout from placed affiliate marketing orders during the selected period for this region.</p>
    estimated_commission_confirmed (float): <p>Estimated total payout from confirmed affiliate marketing orders during the selected period for this region.</p>
    roi_placed (float): <p>Return on Investment = Sales Placed / Estimated Commission Placed. It can be used to evaluate the efficiency of your 
    roi_confirmed (float): <p>Return on Investment = Sales Confirmed / Estimated Commission Confirmed. It can be used to evaluate the efficiency of
    buyers_placed (int64): <p>Total number of unique buyers who placed affiliate marketing orders from this region during the selected period.</p>
    buyers_confirmed (int64): <p>Total number of unique buyers with confirmed affiliate marketing orders from this region during the selected period.<
    new_buyers_placed (int64): <p>Total number of unique new buyers who placed affiliate marketing orders from this region during the selected period.<
    new_buyers_confirmed (int64): <p>Total number of unique new buyers with confirmed affiliate marketing orders from this region during the selected peri

## Response Sample

```json
{
    "error": "",
    "message": "",
    "response": {
        "summary": [
            {
                "currency": "USD",
                "sales_placed": 2638975.3032753896,
                "sales_confirmed": 2614407.688750359,
                "units_sold_placed": 20118,
                "units_sold_confirmed": 19926,
                "orders_placed": 22174,
                "orders_confirmed": 19456,
                "estimated_commission_placed": 76814.87132010002,
                "estimated_commission_confirmed": 76075.89821397001,
                "roi_placed": 34.355005195261626,
                "roi_confirmed": 34.36578141209865,
                "buyers_placed": 20676,
                "buyers_confirmed": 18836,
                "new_buyers_placed": 15175,
                "new_buyers_confirmed": 13618
            }
        ],
        "details": [
            {
                "region": "MY",
                "currency": "USD",
                "sales_placed": 2196698.681816249,
                "sales_confirmed": 2176115.5220428193,
                "units_sold_placed": 17366,
                "units_sold_confirmed": 17202,
                "orders_placed": 19287,
                "orders_confirmed": 16802,
                "estimated_commission_placed": 57418.763793350015,
                "estimated_commission_confirmed": 56850.331386400016,
                "roi_placed": 38.257505677450006,
                "roi_confirmed": 38.27797426988084,
                "buyers_placed": 18003,
                "buyers_confirmed": 16301,
                "new_buyers_placed": 13300,
                "new_buyers_confirmed": 11889
            },
            {
                "region": "SG",
                "currency": "LOCAL",
                "sales_placed": 567144.2500000002,
                "sales_confirmed": 562035.1700000002,
                "units_sold_placed": 2752,
                "units_sold_confirmed": 2724,
                "orders_placed": 2887,
                "orders_confirmed": 2654,
                "estimated_commission_placed": 24868.776899999997,
                "estimated_commission_confirmed": 24649.923740000006,
                "roi_placed": 22.80547420086431,
                "roi_confirmed": 22.800685954576508,
                "buyers_placed": 2673,
                "buyers_confirmed": 2535,
                "new_buyers_placed": 1875,
                "new_buyers_confirmed": 1729
            }
        ]
    },
    "request_id": "d518f85d-e0af-41b8-aa72-2e43598031a1"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/principal/get_principal_affiliate_performance?access_token=access_token&partner_id=partner_id&principal_id=principal_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"end_date\": \"2026-01-01\",
   \"granularity\": \"day\",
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
