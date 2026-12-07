# v2.logistics.get_shipping_document_job_status

method: POST  path: /api/v2/logistics/get_shipping_document_job_status

## Request Parameters

- job_id (string) REQUIRED
  sample: SDK0001_a86148a97a6e04ce2ed468968de344b7
  desc: <p>Generated Job ID for status tracking and download the Shipping Document</p>

## Response Parameters

request_id (string): <p>The identifier of the API request for error tracking.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
response (object): <p>Detail informations you are querying.</p>
  job_id (string): <p>Generated Job ID for status tracking and download the Shipping Document</p>
  job_name (string): <p>Generated Shipping Document file name.</p>
  job_status (string): <p>Requested Shipping Document current status. Available values:&nbsp;<span style="font-size:14px;">PROCESSING,&nbsp;</s

## Response Sample

```json
{
	"request_id": "5551ce8db5314c70a362dfe33544f074",
	"error": "",
	"message": "",
	"response": {
		"job_id": "SDK0001_a86148a97a6e04ce2ed468968de344b7",
		"job_name": "SKU ID (Thermal).*0.pdf",
		"job_status": "READY"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/get_shipping_document_job_status?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"job_id\": \"SDK0001_a86148a97a6e04ce2ed468968de344b7\"
}")
.asString();
```
