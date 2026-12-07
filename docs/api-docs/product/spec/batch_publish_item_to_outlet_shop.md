# v2.product.batch_publish_item_to_outlet_shop

method: POST  path: /api/v2/product/batch_publish_item_to_outlet_shop

## Request Parameters

- item_list (object[]) REQUIRED
  desc: <p>The item list to batch publish to Outlet shop. The list size must be between 1 and 100.</p>
    - mart_item_id (int64) REQUIRED
      desc: <p>The item ID of the item in the Mart shop.</p>
    - outlet_shop_id (int64) REQUIRED
      desc: <p>The shop ID of the Outlet shop.</p>
    - publish_item (object) REQUIRED
      desc: <p>The outlet item data to publish.</p>
        - outlet_item_id (int64) REQUIRED
          desc: <p>The item ID of the item in the Outlet shop.</p>
        - model (object[]) REQUIRED
          desc: <p>The outlet model list.</p>
            - relate_mart_model_id (int64) REQUIRED
              desc: <p>The related model ID of the product in the Mart shop.</p>
            - model_status (string) REQUIRED
              desc: <p>The model status.</p>
            - original_price (float) REQUIRED
              desc: <p>The original price of the outlet model.</p>
            - seller_stock (object[]) REQUIRED
              desc: <p>The seller stock by location.</p>
                - location_id (string) REQUIRED
                  desc: <p>The location ID.</p>
                - stock (int32) REQUIRED
                  desc: <p>The stock quantity of the location.</p>
            - pre_order (object) REQUIRED
              desc: <p>The pre-order setting of the model.</p>
                - is_pre_order (bool) REQUIRED
                  desc: <p>Indicate whether the model is pre-order.</p>
                - days_to_ship (int32) REQUIRED
                  desc: <p>The days to ship for pre-order model.</p>
        - logistic_info (object[]) REQUIRED
          desc: <p>The logistic information of the outlet item.</p>
            - logistic_id (int64) REQUIRED
              desc: <p>The logistics channel ID used for shipping the item.</p>
            - enabled (bool) REQUIRED
              desc: <p>Indicates whether the logistics channel is enabled for the item.</p>
            - shipping_fee (float) REQUIRED
              desc: <p>The shipping fee charged to the buyer for this logistics channel.</p>
            - size_id (int64) REQUIRED
              desc: <p>The parcel size ID used to calculate shipping fees.</p>
            - is_free (bool) REQUIRED
              desc: <p>Indicates whether free shipping is applied for this logistics channel.</p>
        - purchase_limit_info (object) REQUIRED
          desc: <p>The purchase limit information of the outlet item.</p>
            - min_purchase_limit (int32) REQUIRED
              desc: <p>The minimum quantity that a buyer is allowed to purchase per order.</p>
            - max_purchase_limit (object) REQUIRED
              desc: <p>The maximum purchase quantity configuration for the item.</p>
                - purchase_limit (int32) REQUIRED
                  desc: <p>The maximum quantity that a buyer is allowed to purchase per order.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  task_id (int64): <p>The task ID of the batch publish outlet item task.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"warning": "",
	"request_id": "e9f2c3d4e5f6a7b8",
	"response": {
		"task_id": 900000003
	}
}
```
