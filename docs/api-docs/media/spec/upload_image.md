# v2.media.upload_image

method: POST  path: /api/v2/media/upload_image

## Request Parameters

- business (int32) REQUIRED
  sample: 2
  desc: <p>Defines the business type of the uploaded image. Supported values:&nbsp;</p><p>2 = Returns</p>
- scene (int32) REQUIRED
  sample: 1
  desc: <p>Defines the purpose of the uploaded image under the specified business type.&nbsp;Supported values:</p><p>- If&nbsp;business = 2 (Returns): 1 = Ret
- images (file) REQUIRED
  desc: <p>The image files to be uploaded. Rules and restrictions by business and scene:</p><p>- If business = 2 (Returns) and scene = 1 (Return Seller Self A

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate warning message you should take care.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  image_list (object[]): <p>List of uploaded images.</p>
    image_id (string): <p>Unique ID of the uploaded image.</p>
    image_url (string): <p>URL of the uploaded image.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f33e59c815329b4ac9cc52c501",
    "response": {
        "image_list": [
            {
                "image_id": "test_image_id",
                "image_url": "test_image_url"
            }
        ]
    },
    "warning": ""
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/media/upload_image?partner_id=partner_id&sign=sign&timestamp=timestamp")
.field("file", new File("/path/to/file"))  //replace the sample path with your file path
.asString();
```
