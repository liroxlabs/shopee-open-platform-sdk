# v2.payment.generate_income_report

method: GET  path: /api/v2/payment/generate_income_report

## Request Parameters

- release_time_from (int64) REQUIRED
  sample: 1234567890
  desc: <p>Start time in epoch<br /></p>
- release_time_to (int64) REQUIRED
  sample: 1234567890
  desc: <p>End time in epoch</p>

## Response Parameters

response (object): 
  id (int64): <p>Identifier of income report file.</p>
error (string): <p>error code</p>
msg (string): <p>error message</p>
request_id (string): <p>request id</p>

## Response Sample

```json
(none)
```
