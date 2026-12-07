# v2.global_product.get_publish_task_result

method: GET  path: /api/v2/global_product/get_publish_task_result

## Request Parameters

- publish_task_id (int) REQUIRED
  sample: 202011300000012008
  desc: Id of publish task.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  publish_status (string): Status of publish task.
  success (object): If publish task is successful, this field shows the published results.
    region (string): The region of published item.
    shop_id (string): The shop id of published item.
    item_id (string): The id of published item.
  failed (object): If publish task is failed, this field shows the failed reason.
    failed_reason (string): Failed reason.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "369c79e9a42147f6912e2bf21c96ba23",
    "response": {
        "publish_status": "success",
        "success": {
            "region": "TW",
            "shop_id": 13349,
            "item_id": 1099283
        }
    }
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/global_product/get_publish_task_result?access_token=access_token&merchant_id=merchant_id&partner_id=partner_id&publish_task_id=202011300000012008&sign=sign&timestamp=timestamp")
.asString();
```
