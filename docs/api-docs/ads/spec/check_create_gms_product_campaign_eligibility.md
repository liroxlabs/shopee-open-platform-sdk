# v2.ads.check_create_gms_product_campaign_eligibility

method: GET  path: /api/v2/ads/check_create_gms_product_campaign_eligibility

## Request Parameters


## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate warning details if hit warning. Empty if no warning happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): <p><br /></p>
  is_eligible (boolean): <p>Indicates if the seller is eligible to create a GMS Campaign</p>
  reason (string): <p>The following are the list of reasons for not being able to create a GMS Campaign:&nbsp;</p><p>active_campaign</p><p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "6f235f4a343e4feb8a9ed74c439f6663",
	"response": {
		"is_eligible": false,
		"reason": "exclusive_with_other_campaign"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ads/check_create_gms_product_campaign_eligibility?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
