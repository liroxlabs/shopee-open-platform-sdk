# v2.product.update_model

method: POST  path: /api/v2/product/update_model

## Request Parameters

- item_id (int64) REQUIRED
  sample: 1000
  desc: ID of item
- model (object[]) REQUIRED
  desc: Length should be between 1 to 50
    - model_id (int64) REQUIRED
      sample: 1625698439
      desc: ID of model
    - model_sku (string) REQUIRED
      sample: abc
      desc: <p>Seller SKU for model, model_sku length information needs to be no more than 100 characters. <b><font color="#c24f4a">CNSC and KRSC sellers are not 
    - pre_order (object) REQUIRED
        - is_pre_order (boolean) REQUIRED
          sample: false
          desc: Pre-order
        - days_to_ship (int32) REQUIRED
          sample: 3
          desc: The days to ship. Only work for is_pre_order=true
    - gtin_code (string) REQUIRED
      desc: <p>- GTIN is an identifier for trade items, developed by the international organization GS1.<br />- They have 8 to 14 digits. The most common are UPC,
    - model_status (string) REQUIRED
      desc: <p>can be&nbsp;"NORMAL" or "UNAVAILABLE". <b><font color="#c24f4a">Only CNSC and KRSC sellers can set the model_status.</font></b>&nbsp;Normal models 
    - weight (float) REQUIRED
      sample: 1.1
      desc: <p>The weight of this model, the unit is KG.</p><p>If don't set the weight of this model, will use the weight of item by default.</p><p>If set the dim
    - dimension (object) REQUIRED
      desc: <p>The dimension of this model.</p><p>If don't set the dimension of this model, will use the dimension of item by default.</p>
        - package_height (int32) REQUIRED
          sample: 11
          desc: <p>The height of package for this model, the unit is CM.<br /></p>
        - package_length (int32) REQUIRED
          sample: 11
          desc: <p>The length of package for this model, the unit is CM.<br /></p>
        - package_width (int32) REQUIRED
          sample: 11
          desc: <p>The width of package for this model, the unit is CM.<br /></p>
    - bcrs_setting (object) REQUIRED
      desc: <p>BCRS container settings for this model. The item-level BCRS flag is set through is_bcrs in v2.product.add_item or v2.product.update_item. An omitte
        - container_unit_list (object[]) REQUIRED
          desc: <p>Container units in one sales pack of this model. Provide at least one entry when submitting BCRS container settings. Each entry describes container
            - quantity_per_pack (int32) REQUIRED
              sample: 12
              desc: <p>Number of containers of this volume in one sales pack. Required for each submitted container unit. Use a non-negative integer; applicable BCRS quan
            - volume (int32) REQUIRED
              sample: 600
              desc: <p>Volume of each beverage container in millilitres (ml). Required for each submitted container unit. Use a non-negative integer; applicable BCRS volu

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking

## Response Sample

```json
{
"error": "",
"message": "",
"warning": "",
"request_id": "aaaaaaa",
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/product/update_model?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"model\": [
      {
         \"model_sku\": \"abc\",
         \"pre_order\": {
            \"is_pre_order\": false
         },
         \"weight\": 1.1,
         \"bcrs_setting\": {
            \"container_unit_list\": [
               {
                  \"quantity_per_pack\": 12,
                  \"volume\": 600
               }
            ]
         },
         \"model_id\": 2000
      }
   ],
   \"item_id\": 1000
}")
.asString();
```
