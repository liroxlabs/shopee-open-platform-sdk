# v2.returns.get_available_solutions

method: GET  path: /api/v2/returns/get_available_solutions

## Request Parameters

- return_sn (string) REQUIRED
  sample: 220106202649696
  desc: The serial number of return.

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
response (object): 
  return_sn (string): <p>The serial number of return.<br /></p>
  offer_return_refund (object): 
    eligibility (boolean): <p>To indicate whether ReturnRefund solution is available for sellers to select.</p>
    refund_amount_adjustable (boolean): <p>To indicate whether refund is adjustable for ReturnRefund solution.</p>
    max_refund_amount (float): <p>The max refund amount for ReturnRefund solution. Returned when refund_amount_adjustable is true.</p>
    min_refund_amount (float): <p>The min refund amount for ReturnRefund solution.&nbsp;Returned when refund_amount_adjustable is true.</p>
  offer_refund (object): 
    eligibility (boolean): <p>To indicate whether Refund solution is available for sellers to select.</p>
    refund_amount_adjustable (boolean): <p>To indicate whether refund is adjustable for Refund solution.</p>
    max_refund_amount (float): <p>The max refund amount for Refund solution.&nbsp;Returned when refund_amount_adjustable is true.</p>
    min_refund_amount (float): <p>The min refund amount for Refund solution.&nbsp;Returned when refund_amount_adjustable is true.</p>

## Response Sample

```json
{
	"request_id": "fdeb0c1463fc46349f7d6f448e1f00d6",
	"error": " ",
	"message": " ",
	"response": {
		"return_sn": "220106202649696",
		"offer_return_refund": {
			"eligibility": true,
			"refund_amount_adjustable": true,
			"max_refund_amount": 15.0,
			"min_refund_amount": 5.0
		},
		"offer_refund": {
			"eligibility": true,
			"refund_amount_adjustable": true,
			"max_refund_amount": 10.0,
			"min_refund_amount": 5.0
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/returns/get_available_solutions?access_token=access_token&partner_id=partner_id&return_sn=220106202649696&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
