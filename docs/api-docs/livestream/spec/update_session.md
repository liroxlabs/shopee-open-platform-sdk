# v2.livestream.update_session

method: POST  path: /api/v2/livestream/update_session

## Request Parameters

- session_id (int64) REQUIRED
  sample: 6236215
  desc: <p>The identifier of livestream session.</p>
- title (string) REQUIRED
  sample: test title
  desc: <p>The title of the livestream session, cannot exceed 200 characters.</p>
- description (string) REQUIRED
  sample: test desc
  desc: <p>The description of the livestream session, cannot exceed 200 characters.</p>
- cover_image_url (string) REQUIRED
  sample: https://cf.shopee.sg/file/id-11134104-7r98o-m9pqmldbyce282
  desc: <p>The cover image url of the livestream session.</p><p>Please call the v2.livestream.upload_image to upload the cover image file and get the cover_im
- is_test (boolean) REQUIRED
  sample: false
  desc: <p>Indicate whether this livestream session if for testing purpose only.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "Detail informations you are querying.",
	"response": {}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/livestream/update_session?access_token=access_token&partner_id=partner_id&sign=sign&timestamp=timestamp&user_id=user_id")
.header("Content-Type","application/json")
.body("{
   \"cover_image_url\": \"https://cf.shopee.sg/file/id-11134104-7r98o-m9pqmldbyce282\",
   \"description\": \"test desc\",
   \"is_test\": false,
   \"session_id\": 6236215,
   \"title\": \"test title\"
}")
.asString();
```
