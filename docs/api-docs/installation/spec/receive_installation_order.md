# v2.installation.receive_installation_order

method: POST  path: /api/v2/installation/receive_installation_order

## Request Parameters

- installation_order_id (int64) REQUIRED
  sample: 59501429094404694
  desc: <p>Unique ID of the installation order. Passed to ISP on installation order creation.</p>
- reason (string) REQUIRED
  desc: <p>Reason for the installation status update.<br />Currently only support empty string.</p>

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
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/installation/receive_installation_order?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"installation_order_id\": 59501429094404694,
   \"reason\": \"\"
}")
.asString();
```
