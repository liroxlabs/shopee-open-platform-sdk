# v2.returns.upload_proof

method: POST  path: /api/v2/returns/upload_proof

## Request Parameters

- return_sn (string) REQUIRED
  sample: 211019111701669
  desc: <p>The serial number of return.</p>
- photo (object[]) REQUIRED
    - url (string) REQUIRED
      sample: https://file-proxy.seller.test.shopee.com/api/v2/files/c2hvcGVlLWRyYzAx/6cd5662c25964655827057bb2bfa69e2.png
      desc: <p>Uploaded proof image link, it is recommended to pass in the return url of api called convert_image.</p>
    - thumbnail (string) REQUIRED
      sample: https://file-proxy.seller.test.shopee.com/api/v2/files/c2hvcGVlLWRyYzAx/6cd5662c25964655827057bb2bfa69e2.png
      desc: <p>The proof image&nbsp;thumbnail.</p>
- description (string) REQUIRED
  sample: test
  desc: <p>text description in the dispute proof<br /></p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking<br /></p>
error (string): <p>Indicate error code if hit error. Empty if no error happened<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): <p>Detail informations you are querying. For this API will return null.<br /></p>

## Response Sample

```json
{
	"request_id": "openapi-a158bf23ecfa3f34a17a19ed8b12dbc9",
	"error": " ",
	"message": "success",
	"response": {}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/returns/upload_proof?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"description\": \"test\",
   \"photo\": [
      {
         \"thumbnail\": \"https://file-proxy.seller.test.shopee.com/api/v2/files/c2hvcGVlLWRyYzAx/6cd5662c25964655827057bb2bfa69e2.png\",
         \"url\": \"https://file-proxy.seller.test.shopee.com/api/v2/files/c2hvcGVlLWRyYzAx/6cd5662c25964655827057bb2bfa69e2.png\"
      }
   ],
   \"return_sn\": \"211019111701669\"
}")
.asString();
```
