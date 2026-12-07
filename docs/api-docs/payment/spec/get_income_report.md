# v2.payment.get_income_report

method: GET  path: /api/v2/payment/get_income_report

## Request Parameters

- income_report_id (int64) REQUIRED
  sample: 123456
  desc: <p>The identifier for income report file request.<br /></p>

## Response Parameters

response (object): 
  id (int64): <p>The identifier for income statement file request.<br /></p>
  file_name (string): <p>Income report file name.<br /></p>
  status (int32): <p>STATUS_INVALID = 0;</p><p>STATUS_PROCESSING = 1;</p><p>STATUS_DOWNLOADABLE = 2;</p><p>STATUS_DOWNLOADED = 3;</p><p>ST
  generated_time (int64): <p>File generation time.<br /></p>
  file_link (string): <p>Link to download income report file.<br /></p>
error (string): <p>Error Code<br /></p>
msg (string): <p>Error Message</p>
request_id (string): <p>Request ID</p>

## Response Sample

```json
(none)
```
