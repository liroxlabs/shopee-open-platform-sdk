# v2.returns.query_proof

method: GET  path: /api/v2/returns/query_proof

## Request Parameters

- return_sn (string) REQUIRED
  sample: 123456
  desc: <p>The serial number of return.</p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.</p>
error (string): <p>Indicate error code if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
response (object): 
  image (object[]): 
    url (string): <p>The image url in dispute proof.</p>
    thumbnail (string): <p>The thumbnail of image.</p>
  video (object[]): 
    url (string): <p>The video url in dispute proof.&nbsp;</p>
    thumbnail (string): <p>The thumbnail of video</p>
  description (string): <p>The text description in the dispute proof.<br /></p>

## Response Sample

```json
{
	"request_id": "-",
	"error": "-",
	"message": "-",
	"response": {
		"image": [
			{
				"url": "-",
				"thumbnail": "-"
			}
		],
		"video": [
			{
				"url": "-",
				"thumbnail": "-"
			}
		],
		"description": "-"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.uat.shopeemobile.com/api/v2/returns/query_proof?access_token=access_token&partner_id=partner_id&return_sn=-&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
