# v2.livestream.create_session

method: POST  path: /api/v2/livestream/create_session

## Request Parameters

- title (string) REQUIRED
  sample: test livestream
  desc: <p>The title of livestream session, cannot exceed 200 characters.</p>
- description (string) REQUIRED
  sample: test
  desc: <p>The description of livestream session, cannot exceed 200 characters.</p>
- cover_image_url (string) REQUIRED
  sample: https://cf.shopee.sg/file/id-11134104-7r98o-m9pq7jw2cdhx5e
  desc: <p>The cover image URL of livestream session.</p><p>Please call the v2.livestream.upload_image to upload the cover image file and get the cover_image_
- is_test (boolean) REQUIRED
  sample: false
  desc: <p>Indicate whether the livestream session is for testing purpose only.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): <p>Detail informations you are querying.</p>
  session_id (int64): <p>The identifier of livestream session.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "e3e3e7f3360690a5b55f0689f8a4e801",
	"response": {
		"session_id": 636732
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/livestream/create_session?access_token=access_token&partner_id=partner_id&sign=sign&timestamp=timestamp&user_id=user_id")
.header("Content-Type","application/json")
.body("{
   \"cover_image_url\": \"https://cf.shopee.sg/file/id-11134104-7r98o-m9pq7jw2cdhx5e\",
   \"description\": \"test\",
   \"is_test\": false,
   \"title\": \"test livestream\"
}")
.asString();
```
