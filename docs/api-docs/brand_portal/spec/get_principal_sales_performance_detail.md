# v2.principal.get_principal_sales_performance_detail

method: POST  path: /api/v2/principal/get_principal_sales_performance_detail

## Request Parameters

- start_date (string) REQUIRED
  sample: 2026-01-01
  desc: <p>Start date of the requested period in&nbsp;YYYY-MM-DD&nbsp;format.<br /><br />Limitations:<br /></p><p>- Must use the YYYY-MM-DD format.</p><p>- Mu
- end_date (string) REQUIRED
  sample: 2026-01-01
  desc: <p>End date of the requested period in YYYY-MM-DD format.<br /><br />Limitations:<br /><br />- Must use the YYYY-MM-DD format.<br /><br />- Must be a 
- timezone (string) REQUIRED
  sample: GMT+8
  desc: <p>Timezone used for date boundary calculation, selectable date validation, and timestamp conversion.<br /><br /></p><p>Limitations:</p><p>- Enum valu
- granularity (string) REQUIRED
  sample: day
  desc: <p>Aggregation granularity that determines the validation rules for the requested date range and the reporting period.</p><p><br /></p><p>Limitations:
- region_list (object[]) REQUIRED
  desc: <p>List of principal regions to be queried.</p><p><br /></p><p>Limitations:</p><p>- Optional. If omitted or empty, the API queries all regions that be
    - region (string) REQUIRED
      sample: MY
      desc: <p>Target region code of the principal to be queried.<br /><br /></p><p>Limitations:</p><p>- Required for every region object in region_list.</p><p>- 
    - currency (string) REQUIRED
      sample: USD
      desc: <p>Currency used for amount-based metrics for the region.<br /><br /></p><p>Limitations:</p><p>- Optional for every region object in region_list.</p><

## Response Parameters

request_id (string): <p>The identifier for an API request, used for troubleshooting and log tracing.</p>
error (string): <p>Indicate error type if any error happened. Empty string if no error.</p>
message (string): <p>Indicate error details if any error happened. Empty string if no error.</p>
response (object): <p>Business response payload. See&nbsp;Business Response Parameters&nbsp;below.</p>
  summary (object[]): <p>Aggregated summary metrics for the requested date range and selected granularity, representing the overall performanc
    currency (string): <p>Currency code used for all monetary metrics in the summary. When multiple regions are requested, the summary currency
    sales (float): <p>Total order value (paid and unpaid) within the selected time period, reflecting the sales amount received by sellers 
    orders (int64): <p>The number of placed orders, including unpaid orders.</p>
    units_sold (int64): <p>The number of units associated with the orders placed, including unpaid orders.</p>
    average_basket_size (float): <p>Average Basket Size = Sales ÷ Orders. It measures average sales per order.</p>
    items_per_order (float): <p>Items Per Order = Units Sold ÷ Orders. It measures the average number of items sold per transaction.</p>
    average_selling_price (float): <p>Average selling price = Sales ÷ Units Sold. It measures average sales per unit.</p>
    product_clicks (int64): <p>Total number of times your item cards were clicked over the selected time period, on both App and PC. This metric is 
    product_views (int64): <p>The number of visits to the product page.</p>
    unique_visitors (int64): <p>Total number of unique visitors who viewed your shop or product pages over the selected time period. Multiple views b
    item_conversion_rate (float): <p>Item conversion rate = Units Sold ÷ Product Views.</p>
    order_conversion_rate (float): <p>Number of orders divided by total number of product clicks over the selected time period. This metric is only availab
  details (object[]): <p>List of region-level detail records that returns performance metrics for each selected region within the requested da
    region (string): <p>Region code.</p>
    currency (string): <p>Currency code used for all monetary metrics of this region item.</p>
    sales (float): <p>Total order value (paid and unpaid) within the selected time period, reflecting the sales amount received by sellers 
    orders (int64): <p>The number of placed orders, including unpaid orders.</p>
    units_sold (int64): <p>The number of units associated with the orders placed, including unpaid orders.</p>
    average_basket_size (float): <p>Average Basket Size = Sales ÷ Orders. It measures average sales per order.</p>
    items_per_order (float): <p>Items Per Order = Units Sold ÷ Orders. It measures the average number of items sold per transaction.</p>
    average_selling_price (float): <p>Average selling price = Sales ÷ Units Sold. It measures average sales per unit.</p>
    product_clicks (int64): <p>Total number of times your item cards were clicked over the selected time period, on both App and PC. This metric is 
    product_views (int64): <p>The number of visits to the product page.</p>
    unique_visitors (int64): <p>Total number of unique visitors who viewed your shop or product pages over the selected time period. Multiple views b
    item_conversion_rate (float): <p>Item conversion rate = Units Sold ÷ Product Views.</p>
    order_conversion_rate (float): <p>Number of orders divided by total number of product clicks over the selected time period. This metric is only availab

## Response Sample

```json
{
	"request_id": "d9572a36-1f32-4a81-8703-2626839661ff",
	"error": "-",
	"message": "-",
	"response": {
		"summary": [
			{
				"currency": "USD",
				"sales": 512345.6789,
				"orders": 2841,
				"units_sold": 3017,
				"average_basket_size": 180.33497606476593,
				"items_per_order": 1.0619500175994367,
				"average_selling_price": 169.78683460391116,
				"product_clicks": 245611,
				"product_views": 438204,
				"unique_visitors": 501922,
				"item_conversion_rate": 0.006885012912712344,
				"order_conversion_rate": 0.01156784118186897
			}
		],
		"details": [
			{
				"region": "MY",
				"currency": "USD",
				"sales": 264223.328658,
				"orders": 1483,
				"units_sold": 1527,
				"average_basket_size": 178.16812451652055,
				"items_per_order": 1.0296695886716116,
				"average_selling_price": 173.0342689312377,
				"product_clicks": 144826,
				"product_views": 267188,
				"unique_visitors": 297432,
				"item_conversion_rate": 0.005715077024417264,
				"order_conversion_rate": 0.010239874055763468
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/principal/get_principal_sales_performance_detail?access_token=access_token&partner_id=partner_id&principal_id=principal_id&sign=sign&timestamp=timestamp")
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
