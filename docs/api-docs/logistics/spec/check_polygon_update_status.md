# v2.logistics.check_polygon_update_status

method: POST  path: /api/v2/logistics/check_polygon_update_status

## Request Parameters

- task_id (string) REQUIRED
  sample: test_task_id
  desc: <p>ID that needs to be checked. Please pass the task_id returned via the v2.logistics.upload_serviceable_polygon.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  status (int32): <p>Serviceable polygon file upload status. Applicable values:&nbsp;</p><p>0: Task completed<br />1: Task in progress<br 
  message (string): <p>Details of the upload status, e.g "task in progress".</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
        "request_id": "a316752d608baf000b2c73e2e5eed5c8",
	"response": {
		"status": 1,
		"message": "task in progress"
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/check_polygon_update_status?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"task_id\": \"test_task_id\"
}")
.asString();
```
