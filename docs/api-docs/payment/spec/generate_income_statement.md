# v2.payment.generate_income_statement

method: GET  path: /api/v2/payment/generate_income_statement

## Request Parameters

- release_time_from (int64) REQUIRED
  sample: 1751302800
  desc: <p>The release_time_from must be</p><p><b>- Monday</b>&nbsp;(local time) for a weekly report</p><p>- <b>The 1st day</b> (local time) of a Month for a 
- release_time_to (int64) REQUIRED
  sample: 1753981199
  desc: <p>The release_time_to must be</p><p>- <b>Sunday</b> (local time) for a weekly report</p><p>-&nbsp;<b>The last day</b>&nbsp;(local time) of a Month fo
- statement_type (int32) REQUIRED
  sample: 1
  desc: <p>STATEMENT_TYPE_WEEKLY = 1;</p><p>STATEMENT_TYPE_MONTHLY = 2;</p><p><br /></p><p>Local seller Income statement requires this value to be set.</p><p>

## Response Parameters

response (object): 
  id (int64): <p>Identifier of income statement file.</p>
error (string): <p>error code</p>
message (string): <p>error message</p>

## Response Sample

```json
{
	"response": {
		"id": 123456789
	},
	"error": "-",
	"message": "-"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/payment/generate_income_statement?access_token=access_token&partner_id=partner_id&release_time_from=1751302800&release_time_to=1753981199&shop_id=shop_id&sign=sign&statement_type=1&timestamp=timestamp")
.asString();
```
