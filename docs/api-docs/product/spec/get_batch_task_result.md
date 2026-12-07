# v2.product.get_batch_task_result

method: GET  path: /api/v2/product/get_batch_task_result

## Request Parameters

- task_type (int32) REQUIRED
  desc: <p>The task type. 1: price; 2: stock; 3: publish outlet; 4: add item.</p>
- task_id (int64) REQUIRED
  desc: <p>The task ID to query.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  publish_status (int32): <p>The publish status. 1: ongoing; 2: finished.</p>
  success_list (object[]): <p>The batch task success records.</p>
    shop_id (int64): <p>The shop ID</p>
    item_id (int64): <p>The item ID of the item in the shop.</p>
    model_id (int64): <p>The model ID of the model in the shop.</p>
  failed_list (object[]): <p>The batch task failed records.</p>
    shop_id (int64): <p>The shop ID</p>
    item_id (int64): <p>The item ID of the item in the shop.</p>
    model_id (int64): <p>The model ID of the model in the shop.</p>
    failed_reason (string): <p>The failed reason.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"warning": "",
	"request_id": "c9f2c3d4e5f6a7b8",
	"response": {
		"publish_status": 2,
		"success_list": [
			{
				"shop_id": 100001,
				"item_id": 200001,
				"model_id": 300001
			},
			{
				"shop_id": 100002,
				"item_id": 200002,
				"model_id": 300003
			},
			{
				"shop_id": 100002,
				"item_id": 200002,
				"model_id": 300004
			}
		],
		"failed_list": [
			{
				"shop_id": 100001,
				"item_id": 200001,
				"model_id": 300002,
				"failed_reason": "model price is invalid"
			}
		]
	}
}
```

## Request Sample (Java)

```java
{
	"task_type": 1,
	"task_id": 900000001
}
```
