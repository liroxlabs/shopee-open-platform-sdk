# v2.product.get_ssp_recommendation

method: GET  path: /api/v2/product/get_ssp_recommendation

## Request Parameters


## Response Parameters

error (string): <p>The error code. Empty when the request succeeds.</p>
message (string): <p>Error details. Empty when no error occurs.</p>
warning (string): <p>Warning details. Empty when no warning occurs.</p>
request_id (string): <p>The request identifier used for troubleshooting.</p>
response (object): <p>The response data.</p>
  auto_enroll_items (object[]): <p>Items that are eligible for automatic SSP enrollment.</p>
    item_id (int64): <p>The ID of the item.</p>
    ssp_id (int64): <p>The ID of the Standardized Shop Product (SSP).</p>
    model_cssp (object): <p>The model and CSSP mapping recommended for the item.</p>
      model_id (int64): <p>The ID of the item model.</p>
      cssp_id (int64): <p>The ID of the country-specific Standardized Shop Product (CSSP).</p>
      ssp_id (int64): <p>The ID of the Standardized Shop Product (SSP).</p>
  possible_to_be_enroll_items (object[]): <p>Items that may be eligible for SSP enrollment.</p>
    item_id (int64): <p>The ID of the item.</p>
    ssp_id (int64): <p>The ID of the Standardized Shop Product (SSP).</p>
    model_cssp (object): <p>The model and CSSP mapping recommended for the item.</p>
      model_id (int64): <p>The ID of the item model.</p>
      cssp_id (int64): <p>The ID of the country-specific Standardized Shop Product (CSSP).</p>
      ssp_id (int64): <p>The ID of the Standardized Shop Product (SSP).</p>
  auto_enroll_time (int32): <p>The automatic enrollment end time as a Unix timestamp in seconds. This field is meaningful for automatic-enrollment i

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "98eae35efff24dd0974c21a847127184",
	"response": {
		"auto_enroll_items": [
			{
				"item_id": 1000000000,
				"ssp_id": 1000000000,
				"model_cssp": {
					"model_id": 1000000001,
					"cssp_id": 1000000000,
					"ssp_id": 1000000000
				}
			}
		],
		"possible_to_be_enroll_items": [
			{
				"item_id": 1000000000,
				"ssp_id": 1000000000,
				"model_cssp": {
					"model_id": 1000000001,
					"cssp_id": 1000000000,
					"ssp_id": 1000000000
				}
			}
		],
		"auto_enroll_time": 1786588000
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_ssp_recommendation?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
