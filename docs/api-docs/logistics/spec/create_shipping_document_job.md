# v2.logistics.create_shipping_document_job

method: POST  path: /api/v2/logistics/create_shipping_document_job

## Request Parameters

- shipping_document_type (string) REQUIRED
  sample: NORMAL_AIR_WAYBILL, THERMAL_AIR_WAYBILL, NORMAL_JOB_AIR_WAYBILL, THERMAL_JOB_AIR_WAYBILL, THERMAL_UNPACKAGED_LABEL
  desc: <p>The type of shipping document. Available values: NORMAL_AIR_WAYBILL, THERMAL_AIR_WAYBILL, NORMAL_JOB_AIR_WAYBILL, THERMAL_JOB_AIR_WAYBILL, THERMAL_
- unpackaged_sku_requests (object[]) REQUIRED
  desc: <p>List of Unpackaged SKUs to generate labels for.</p><p><br /></p><p>Note: The unpackaged_sku_requests, package_list, and booking_sn cannot be popula
    - unpackaged_sku_id (string) REQUIRED
      sample: 844091087_11192347
      desc: <p>Unpackaged SKU ID of the model.</p>
    - quantity (int64) REQUIRED
      sample: 10
      desc: <p>Number of copies for the generated labels (maximum 600 total across all requested SKUs).</p>
- package_list (string[]) REQUIRED
  desc: <p>List of Package Numbers to generate labels for.&nbsp;(maximum 600 total)</p><p><br /></p><p>Note: The unpackaged_sku_requests, package_list, and bo
- booking_sn (string[]) REQUIRED
  desc: <p>List of Booking SN to generate labels for.&nbsp;(maximum 600 total)</p><p><br /></p><p>Note: The unpackaged_sku_requests, package_list, and booking

## Response Parameters

request_id (string): <p>The identifier of the API request for error tracking.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
response (object): <p>Detail informations you are querying.</p>
  job_id (string): <p>Generated Job ID which will be used for status tracking and download the Shipping Document</p>
  success_id_list (string[]): <p>List of Package Number, Unpackaged SKU ID, or Booking SN that succeeds in generating Shipping Document</p>
  fail_list (object[]): <p>List of Package Numbers or Unpackaged SKUs that failed in generating Shipping Document</p>
    id (string): <p>Package Number or Unpackaged SKU ID that failed in generating Shipping Document</p>
    fail_error (string): <p>Indicate error type if one element hit error.</p>
    fail_message (string): <p>Indicate error details if one element hit error.</p>

## Response Sample

```json
{
	"request_id": "5551ce8db5314c70a362dfe33544f074",
	"error": "",
	"message": "",
	"response": {
		"job_id": "SDK0001_a86148a97a6e04ce2ed468968de344b7",
		"success_id_list": [
			"844091087_11192347"
		],
		"fail_list": []
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/create_shipping_document_job?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"shipping_document_type\": \"THERMAL_UNPACKAGED_LABEL\",
   \"unpackaged_sku_requests\": [
      {
         \"quantity\": 10,
         \"unpackaged_sku_id\": \"844091087_11192347\"
      }
   ]
}")
.asString();
```
