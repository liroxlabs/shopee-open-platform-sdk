# v2.product.batch_update_outlet_stock

method: POST  path: /api/v2/product/batch_update_outlet_stock

## Request Parameters

- item_list (object[]) REQUIRED
  desc: <p>The item list to batch update stock. The list size must be between 1 and 100.</p>
    - outlet_shop_id (int64) REQUIRED
      desc: <p>The shop ID of the Outlet shop.</p>
    - item_id (int64) REQUIRED
      desc: <p>The item ID of the item in the Outlet shop.</p>
    - stock_list (object[]) REQUIRED
      desc: <p>The stock list of item models. The list size must be at least 1.</p>
        - model_id (int64) REQUIRED
          desc: <p>The model ID of the product. Empty for item without model.</p>
        - seller_stock (object[]) REQUIRED
          desc: <p>The seller stock by location.</p>
            - location_id (string) REQUIRED
              desc: <p>location id, you can get the location id from v2.shop.get_warehouse_detail api, if seller don't have any warehouse, you don't need to upload this f
            - stock (int32) REQUIRED
              desc: <p>The stock quantity of the location.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  task_id (int64): <p>The task ID of the batch update stock task.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"warning": "",
	"request_id": "d9f2c3d4e5f6a7b8",
	"response": {
		"task_id": 900000002
	}
}
```
