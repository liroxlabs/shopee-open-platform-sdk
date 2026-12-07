# v2.product.unlink_item_from_ssp

method: POST  path: /api/v2/product/unlink_item_from_ssp

## Request Parameters

- item_id (int64) REQUIRED
  sample: 3944904935
  desc: <p>The ID of the item.</p>
- model_cssp_pairs (object[]) REQUIRED
  desc: <p>Non-empty mappings between item models and CSSPs. Each mapping requires model_id and cssp_id; ssp_id is optional.</p>
    - model_id (int64) REQUIRED
      sample: 260003143310
      desc: <p>The ID of the item model.</p>
    - cssp_id (int64) REQUIRED
      sample: 8122415000010099
      desc: <p>The ID of the country-specific Standardized Shop Product (CSSP).</p>
    - ssp_id (int64) REQUIRED
      sample: 22865
      desc: <p>The optional ID of the parent Standardized Shop Product (SSP).</p>

## Response Parameters

error (string): <p>The error code. Empty when the request succeeds.</p>
message (string): <p>Error details. Empty when no error occurs.</p>
warning (string): <p>Warning details. Empty when no warning occurs.</p>
request_id (string): <p>The request identifier used for troubleshooting.</p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "98eae35efff24dd0974c21a847127184"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/product/unlink_item_from_ssp?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"item_id\": 3944904935,
   \"model_cssp_pairs\": [
      {
         \"cssp_id\": 8122415000010099,
         \"model_id\": 260003143310,
         \"ssp_id\": 22865
      }
   ]
}")
.asString();
```
