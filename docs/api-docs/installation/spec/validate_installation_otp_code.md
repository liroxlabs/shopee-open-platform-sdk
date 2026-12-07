# v2.installation.validate_installation_otp_code

method: POST  path: /api/v2/installation/validate_installation_otp_code

## Request Parameters

- installation_order_id (int64) REQUIRED
  sample: 59501429094404694
  desc: <p>Unique ID of the installation order. Passed to ISP on installation order creation.</p>
- installation_otp (string) REQUIRED
  sample: OTPABC
  desc: <p>OTP Code from buyer side.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "80b43aec4bb30ae7444b06c8f8036c00"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/installation/validate_installation_otp_code?partner_id=partner_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"installation_order_id\": 59501429094404694,
   \"installation_otp\": \"OTPABC\"
}")
.asString();
```
