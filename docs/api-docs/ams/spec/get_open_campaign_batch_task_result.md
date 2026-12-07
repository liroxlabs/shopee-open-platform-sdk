# v2.ams.get_open_campaign_batch_task_result

method: GET  path: /api/v2/ams/get_open_campaign_batch_task_result

## Request Parameters

- task_id (string) REQUIRED
  sample: abcd-abcd-abcd
  desc: <p>Task id, used to query task progress</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  status (string): <p>Task status. Applicable values:</p><p>Doing</p><p>Done</p><p>Fail</p><p><br /></p><p>Note: Please&nbsp;note that task
  progress_rate (int32): <p>Progress rate, 80 means 80%</p>
  fail_reason (string): <p>Error message, if it is not empty, it means there is an error</p><p>Will not return the detail error for each product

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"status": "Doing",
		"progress_rate": 80,
		"fail_reason": ""
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_open_campaign_batch_task_result?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&task_id=abcd-abcd-abcd&timestamp=timestamp")
.asString();
```
