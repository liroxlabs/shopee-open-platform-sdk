# v2.discount.delete_sip_discount

method: POST  path: /api/v2/discount/delete_sip_discount

## Request Parameters

- region (string) REQUIRED
  sample: TW
  desc: <p>The region of SIP affiliate shop that needs to delete discount.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  region (string): <p>The region of SIP affiliate shop that needs to delete discount.<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f3300e17fd592d912468724401",
    "response": {
        "region": "TW"
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/discount/delete_sip_discount?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"region\": \"TW\"
}")
.asString();
```
