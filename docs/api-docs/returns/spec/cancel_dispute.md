# v2.returns.cancel_dispute

method: POST  path: /api/v2/returns/cancel_dispute

## Request Parameters

- return_sn (string) REQUIRED
  sample: 2412100F5217W3H
  desc: <p>Shopee's unique serial number identifier for a Return Refund request.</p><p><br /></p><p>Note:&nbsp;Sellers can only cancel compensation disputes, 
- email (string) REQUIRED
  sample: test@example.com
  desc: <p>The operator's email address. For operation record keeping purposes (same as v2.returns.dispute API).</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  return_sn (string): <p>Shopee's unique serial number identifier for a Return Refund request.</p>
  message (string): <p>To indicate whether the cancel dispute operation is successful or failed.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f328e6f2826eb18357c247bd01:010002a762916751:0000006d8199499e",
    "response": {
        "return_sn": "2412100F5217W3H",
        "message": "SUCCESS"
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/returns/cancel_dispute?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"email\": \"test@example.com\",
   \"return_sn\": \"2412100F5217W3H\"
}")
.asString();
```
