# v2.returns.offer

method: POST  path: /api/v2/returns/offer

## Request Parameters

- return_sn (string) REQUIRED
  sample: 211101140608253
  desc: The serial number of return.
- proposed_solution (string) REQUIRED
  sample: RETURN_REFUND
  desc: The new solution to be offered. See "Data Definition - ReturnSolution"
- proposed_adjusted_refund_amount (float) REQUIRED
  sample: 100.0
  desc: The new refund amount to be offered

## Response Parameters

request_id (string): The identifier for an API request for error tracking
error (string): The error code
message (string): The error description
response (object): 
  return_sn (string): <p>The serial number of return.</p>

## Response Sample

```json
{
	"request_id": "772aff4cd09f4f649e32efa36d4546fd",
	"error": " ",
	"message": " ",
	"response": {
		"return_sn": "211101140608253"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/returns/offer?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"proposed_adjusted_refund_amount\": 100,
   \"proposed_solution\": \"RETURN_REFUND\",
   \"return_sn\": \"211101140608253\"
}")
.asString();
```
