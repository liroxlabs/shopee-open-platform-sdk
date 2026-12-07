# v2.returns.get_shipping_carrier

method: GET  path: /api/v2/returns/get_shipping_carrier

## Request Parameters

- return_sn (string) REQUIRED
  sample: 2206150VT13E3MQ
  desc: <p>The serial number of return.<br /></p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  is_shipping_proof_mandatory (boolean): <p>To indicate whether uploading shipping proof is mandatory for seller to confirm "Arrange Pickup" when is_seller_arran
  has_uploaded_seller_arrange_proof (boolean): <p>To indicate whether seller has already uploaded shipping proof for this return.</p>
  shipping_proof_template (object[]): <p>To display list of request parameters needed to upload shipping proof.</p>
    is_tracking_number_required (boolean): <p>To indicate whether it is mandatory to provide tracking number when uploading shipping proof.</p>
    is_shipping_image_file_mandatory (boolean): <p>To indicate whether it is mandatory to provide shipping image file(s) when uploading shipping proof.</p>
  reverse_logistics_carrier_list (object[]): <p>The list of logistics carriers available for sellers to choose.</p>
    reverse_logistics_carrier_id (int64): <p>To indicate the id of the non-integrated reverse logistics channel used by seller.</p>
    reverse_logistics_carrier_name (string): <p>To indicate the selected carrier name from the list of carrier names provided.</p>

## Response Sample

```json
{
	"request_id": "d52ca43b277a4f9292fb8be658bfd33d",
	"error": "-",
	"message": "-",
	"response": {
		"is_shipping_proof_mandatory": true,
		"has_uploaded_seller_arrange_proof": false,
		"shipping_proof_template": [
			{
				"is_tracking_number_required": true,
				"is_shipping_image_file_mandatory": true
			}
		],
		"reverse_logistics_carrier_list": [
			{
				"reverse_logistics_carrier_id": 0,
				"reverse_logistics_carrier_name": "test_reverse_logistics_carrier_name"
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/returns/get_shipping_carrier?access_token=access_token&partner_id=partner_id&return_sn=2206150VT13E3MQ&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
