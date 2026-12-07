# v2.logistics.set_mart_packaging_info

method: POST  path: /api/v2/logistics/set_mart_packaging_info

## Request Parameters

- enable (boolean) REQUIRED
  sample: true
  desc: <p>Indicates whether the seller has enabled or disabled the packaging fee configuration.</p><p><b>True:</b>&nbsp;The seller charges a packaging fee.</
- dimension (object) REQUIRED
  desc: <p>Required if&nbsp;enabled&nbsp;is set to&nbsp;True.</p>
    - length (int32) REQUIRED
      sample: 15
      desc: <p>The length of the packaging in centimetres (cm).</p>
    - width (int32) REQUIRED
      sample: 15
      desc: <p>The width of the packaging in centimetres (cm).</p>
    - height (int32) REQUIRED
      sample: 15
      desc: <p>The height of the packaging in centimetres (cm).</p>
- packaging_fee (object) REQUIRED
  desc: <p>Required if&nbsp;enabled&nbsp;is set to&nbsp;True.</p>
    - value (float) REQUIRED
      sample: 100.00
      desc: <p>The packaging fee price in your region's local currency.</p><p>For SG/MY/BR/MX seller: Sellers can set the price with two decimal place, other regi

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  enable (boolean): <p>Indicates whether the seller has enabled or disabled the packaging fee configuration.</p><p><b>True:</b>&nbsp;The sel
  dimension (object): <p>Returned only if&nbsp;enabled&nbsp;is set to&nbsp;True.</p>
    length (int32): <p>The length of the packaging in centimetres (cm).</p>
    width (int32): <p>The width of the packaging in centimetres (cm).</p>
    height (int32): <p>The height of the packaging in centimetres (cm).</p>
  packaging_fee (object): <p>Returned only if&nbsp;enabled&nbsp;is set to&nbsp;True.</p>
    value (float): <p>The packaging fee price in the seller's local currency.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "e3e3e7f334afb1ec6b29b57e1285f801",
	"response": {
		"enable": true,
		"dimension": {
			"length": 15,
			"width": 15,
			"height": 15
		},
		"packaging_fee": {
			"value": 100.00
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/set_mart_packaging_info?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"dimension\": {
      \"height\": 15,
      \"length\": 15,
      \"width\": 15
   },
   \"enable\": true,
   \"packaging_fee\": {
      \"value\": 100.00
   }
}")
.asString();
```
