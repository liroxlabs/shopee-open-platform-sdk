# v2.payment.get_income_statement

method: GET  path: /api/v2/payment/get_income_statement

## Request Parameters

- income_statement_id (int64) REQUIRED
  sample: 123456
  desc: <p>The identifier for income statement file request.<br />return from the API&nbsp;<span style="font-size:14px;">v2.payment.generate_income_statement<

## Response Parameters

response (object): 
  id (int64): <p>The identifier for income statement file request.<br /></p>
  file_name (string): <p>Income statement file name.</p>
  status (int32): <p>STATUS_INVALID = 0;</p><p>STATUS_PROCESSING = 1;</p><p>STATUS_DOWNLOADABLE = 2;</p><p>STATUS_DOWNLOADED = 3;</p><p>ST
  generated_time (int64): <p>File generation time.</p>
  file_link (string): <p>Link to download income statement file.</p>
error (string): <p>Error Code</p>
message (string): <p>Error Message</p>

## Response Sample

```json
{
	"response": {
		"id": 123456,
		"file_name": "weekly_report_20241111.pdf",
		"status": 1,
		"generated_time": 12345678987654,
		"file_link": "https://seller.uat.shopee.sg/api/v4/accounting/pc/seller_income/income_report/get_income_document_file?path=0/ODljOWY0MjYtOTExMS00MmIxLTkzOGEtNzQ1MmEyZThiZGJi/weekly_report_20241111.pdf"
	},
	"error": "-",
	"message": "-"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.uat.shopeemobile.com/api/v2/payment/get_income_statement?access_token=access_token&income_statement_id=123456&partner_id=partner_id&shop_id=123456&sign=sign&timestamp=timestamp")
.asString();
```
