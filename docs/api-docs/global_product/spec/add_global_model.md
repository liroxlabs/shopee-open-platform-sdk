# v2.global_product.add_global_model

method: POST  path: /api/v2/global_product/add_global_model

## Request Parameters

- global_item_id (int64) REQUIRED
  sample: 37001402
  desc: ID of global item.
- global_model (object[]) REQUIRED
  desc: Global model setting list. Limit is  [1,50].
    - global_model_sku (string) REQUIRED
      sample: sku
      desc: Sku of global model. model_sku length information needs to be no more than 100 characters.
    - tier_index (int32[]) REQUIRED
      sample: [1]
      desc: Tier index of global model.
    - seller_stock (object[]) REQUIRED
      desc: <p>seller_stock of global item<br /></p>
        - location_id (string) REQUIRED
          sample: CNZ
          desc: <p>location_id of stock, if the merchant has 3PF shop, the location_id cannot be empty, can use the&nbsp;<a href="https://open.shopee.com/documents/v2
        - stock (int32) REQUIRED
          sample: 100
          desc: <p>stock<br /></p>
    - original_price (float) REQUIRED
      sample: 123.21
      desc: Original price of global item.
    - weight (float) REQUIRED
      sample: 1.1
      desc: <p>The weight of this global model, the unit is KG.</p><p>If don't set the weight of this global model, will use the weight of global item by default.
    - dimension (object) REQUIRED
      desc: <p>The dimension of this global model.</p><p>If don't set the dimension of this global model, will use the dimension of global item by default.</p>
        - package_height (int32) REQUIRED
          sample: 11
          desc: <p>The height of package for this global model, the unit is CM.</p>
        - package_length (int32) REQUIRED
          sample: 11
          desc: <p>The length of package for this global model, the unit is CM.</p>
        - package_width (int32) REQUIRED
          sample: 11
          desc: <p>The width of package for this global model, the unit is CM.</p>
    - pre_order (object) REQUIRED
      desc: <p>Pre-order information of this global model.</p><p><br /></p><p>Notes:&nbsp;</p><p>If don't set the DTS of this global model, will use the DTS of th
        - days_to_ship (int32) REQUIRED
          sample: 2
          desc: <p>Days to ship. Please get the days_to_ship range from the get_dts_limit API.</p>

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "98eae35efff24dd0974c21a847127184"
}
```
