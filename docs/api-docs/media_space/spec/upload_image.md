# v2.media_space.upload_image

method: POST  path: /api/v2/media_space/upload_image

## Request Parameters

- image (file) REQUIRED
  desc: <p>image files. Max 10.0 MB each. Image format accepted: JPG, JPEG, PNG. image number should be less than 9<br /></p>
- scene (string) REQUIRED
  desc: The scene where the picture is used, The value range is normal or desc; normal: we will process the image as a square image, it is recommended to use 
- ratio (string) REQUIRED
  sample: 3:4
  desc: <p>only applicable to whitelisted sellers.<br />only support 1:1 and 3:4;&nbsp;</p><p>1:1 by default.<br /></p>

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Indicate warning message you should take care.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  image_info (object): 
    image_id (string): Id of image
    image_url_list (object[]): Image URL of each region
      image_url_region (string): Region of image url
      image_url (string): image url
  image_info_list (object[]): 
    id (int32): <p>the index of images</p>
    error (string): <p>Indicate error type if this index's image upload processing hit error. Empty if no error happened for this index's im
    message (string): <p>Indicate error detail if this index's image upload processing hit error. Empty if no error happened for this index's 
    image_info (object): 
      image_id (string): <p>Id of image</p>
      image_url_list (object[]): <p>Image URL of each region<br /></p>
        image_url_region (string): <p>Region of image url<br /></p>
        image_url (string): <p>image url<br /></p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "-",
	"response": {
		"image_info": {
			"image_id": "-",
			"image_url_list": [
				{
					"image_url_region": "-",
					"image_url": "-"
				}
			]
		},
		"image_info_list": [
			{
				"id": 0,
				"error": "-",
				"message": "-",
				"image_info": {
					"image_id": "-",
					"image_url_list": [
						{
							"image_url_region": "-",
							"image_url": "-"
						}
					]
				}
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://open.admin.uat.shopee.io/api/v2/media_space/upload_image?partner_id=partner_id&sign=sign&timestamp=timestamp")
.field("file", new File("/path/to/file"))  //replace the sample path with your file path
.asString();
```
