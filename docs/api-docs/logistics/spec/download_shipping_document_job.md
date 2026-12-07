# v2.logistics.download_shipping_document_job

method: POST  path: /api/v2/logistics/download_shipping_document_job

## Request Parameters

- job_id (string) REQUIRED
  sample: SDK0001_a86148a97a6e04ce2ed468968de344b7
  desc: <p>Generated Job ID for status tracking and download the Shipping Document</p>

## Response Parameters

file (file): 

## Response Sample

```json
(none)
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/download_shipping_document_job?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"job_id\": \"SDK0001_a86148a97a6e04ce2ed468968de344b7\"
}")
.asString();
```
