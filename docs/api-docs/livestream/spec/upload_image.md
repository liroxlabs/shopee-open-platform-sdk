# v2.livestream.upload_image

method: POST  path: /api/v2/livestream/upload_image

## Request Parameters

- image (file) REQUIRED
  desc: <p>The image file to upload.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): <p>Detail informations you are querying.</p>
  image_url (string): <p>The image URL</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "6aae40843578b4c9c6f0b96ac3d27401",
	"response": {
		"image_url": "https://cf.shopee.sg/file/id-11134104-7r98o-m9y7ly25ngg927"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/livestream/upload_image?access_token=access_token&partner_id=partner_id&sign=sign&timestamp=timestamp&user_id=user_id")
.field("file", new File("/path/to/file"))  //replace the sample path with your file path
.asString();
```
