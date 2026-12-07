# v2.returns.convert_image

method: POST  path: /api/v2/returns/convert_image

## Request Parameters

- return_sn (string) REQUIRED
  sample: 220707155172370
  desc: <p>The serial number of return.<br /></p>
- upload_image (file) REQUIRED
  desc: <p>The proof picture to be uploaded must be within 10MB in size, and the format only supports .jpg, .jpeg, and .png. Only one picture is allowed to be

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error code if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): 
  url (string): <p>The link uploaded to the image server can be used with the upload_proof interface.</p>
  thumbnail (string): <p>The image thumbnail.</p>

## Response Sample

```json
{
	"request_id": "openapi-5c30ac4af4a567464b3bcb85f327d0de",
	"error": " ",
	"message": "success",
	"response": {
		"url": "https://file-proxy.seller.test.shopee.com/api/v2/files/c2hvcGVlLWRyYzAx/6cd5662c25964655827057bb2bfa69e2.png",
		"thumbnail": "https://file-proxy.seller.test.shopee.com/api/v2/files/c2hvcGVlLWRyYzAx/6cd5662c25964655827057bb2bfa69e2.png"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/returns/convert_image?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.field("file", new File("/path/to/file"))  //replace the sample path with your file path
.asString();
```
