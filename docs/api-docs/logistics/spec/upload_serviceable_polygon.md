# v2.logistics.upload_serviceable_polygon

method: POST  path: /api/v2/logistics/upload_serviceable_polygon

## Request Parameters

- file (file) REQUIRED
  desc: <p>The .kml file to be uploaded to denote the serviceability area of the shops.</p><p><br /></p><p>Note: Please refer to&nbsp;<a href="https://open.sh

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  task_id (string): <p>Use the task_id to call v2.logistics.check_polygon_update_status to check if the upload job has been completed.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "a316752d608baf000b2c73e2e5eed5c8",
	"response": {
		"task_id": "test_task_id"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/upload_polygon?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.field("file", new File("/path/to/file"))  //replace the sample path with your file path
.asString();
```
