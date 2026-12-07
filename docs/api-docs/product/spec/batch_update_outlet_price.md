# v2.product.batch_update_outlet_price

method: POST  path: /api/v2/product/batch_update_outlet_price

## Request Parameters

- item_list (object[]) REQUIRED
  desc: <p>The item list to batch update price. The list size must be between 1 and 100.</p>
    - outlet_shop_id (int64) REQUIRED
      desc: <p>The shop ID of the Outlet shop.</p>
    - item_id (int64) REQUIRED
      desc: <p>The item ID of the item in the Outlet shop.</p>
    - price_list (object[]) REQUIRED
      desc: <p>The price list of item models. The list size must be at least 1.</p>
        - model_id (int64) REQUIRED
          desc: <p>The model ID of the product. Empty for item without model.</p>
        - original_price (float) REQUIRED
          desc: <p>The original price to update. The value must be greater than 0.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  task_id (int64): <p>The task ID of the batch update price task.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"warning": "",
	"request_id": "98eae35efff24dd0974c21a847127184",
	"response": {
		"task_id": 900000001
	}
}
```
