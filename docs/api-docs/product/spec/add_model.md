# v2.product.add_model

method: POST  path: /api/v2/product/add_model

## Request Parameters

- item_id (int64) REQUIRED
  sample: 1000
  desc: ID of item
- model_list (object[]) REQUIRED limits=[1,50]
  desc: Model list
    - tier_index (int32[]) REQUIRED
      sample: [0]
      desc: Tier index of model
    - original_price (float) REQUIRED
      sample: 38.3
      desc: Normal stock for price
    - model_sku (string) REQUIRED
      sample: SKU
      desc: Seller sku, model_sku length information needs to be no more than 100 characters.
    - seller_stock (object[]) REQUIRED
      desc: <p>new stock info for model（Please notice that stock(including Seller Stock and Shopee Stock) should be larger than or equal to real-time reserved sto
        - location_id (string) REQUIRED
          desc: <p>location id,&nbsp;you can get the location id from v2.shop.get_warehouse_detail api, if seller don't have any warehouse, you don't need to upload t
        - stock (int32) REQUIRED
          desc: <p>stock<br /></p>
    - gtin_code (string) REQUIRED
      desc: <p>- GTIN is an identifier for trade items, developed by the international organization GS1.<br />- They have 8 to 14 digits. The most common are UPC,
    - weight (float) REQUIRED
      sample: 1.1
      desc: <p>The weight of this model, the unit is KG.</p><p>If don't set the weight of this model, will use the weight of item by default.</p><p>If set the dim
    - dimension (object) REQUIRED
      desc: <p>The dimension of this model.</p><p>If don't set the dimension of this model, will use the dimension of item by default.</p>
        - package_height (int32) REQUIRED
          sample: 11
          desc: <p>The height of package for this model, the unit is CM.</p>
        - package_length (int32) REQUIRED
          sample: 11
          desc: <p>The length of package for this model, the unit is CM.<br /></p>
        - package_width (int32) REQUIRED
          sample: 11
          desc: <p>The width of package for this model, the unit is CM.<br /></p>
    - pre_order (object) REQUIRED
      desc: <p>Pre-order information of this model.</p><p><br /></p><p>Notes:&nbsp;</p><p>If don't set the DTS of this model, will use the DTS of the item by defa
        - is_pre_order (boolean) REQUIRED
          sample: false
          desc: <p>Whether the model is pre order.</p>
        - days_to_ship (int32) REQUIRED
          sample: 2
          desc: <p>Days to ship. Please get the days_to_ship range from the get_dts_limit API.</p>
    - ssp_id (int64) REQUIRED
      desc: <p>The ID of the Standardized Shop Product (SSP) to associate with the default model of the new item. The value must be greater than 0 when provided. 
    - cssp_id (int64) REQUIRED
      desc: <p>The ID of the country-specific Standardized Shop Product (CSSP) to associate with the default model of the new item. The value must be greater than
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
request_id (string): 
response (object): 
  model (object[]): 
    tier_index (int32[]): model tier index
    model_id (int64): ID of model
    model_sku (string): Seller SKU of this model, model_sku length information needs to be no more than 100 characters.
    price_info (object[]): 
      original_price (float): <p>Original Price.</p><p><font color="#c24f4a"><b>For CO local VAT responsible seller：</b></font>Please remember the pri
    seller_stock (object[]): <p>new stock info</p>
      location_id (string): <p>location id<br /></p>
      stock (int32): <p>stock<br /></p>
    weight (float): <p>The weight of this model, the unit is KG.</p><p>If don't set the weight of this model, will use the weight of item by
    dimension (object): <p>The dimension of this model.</p><p>If don't set the dimension of this model, will use the dimension of item by defaul
      package_height (int32): <p>The height of package for this model, the unit is CM.<br /></p>
      package_length (int32): <p>The length of package for this model, the unit is CM.<br /></p>
      package_width (int32): <p>The width of package for this model, the unit is CM.<br /></p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "-",
	"response": {
		"model": [
			{
				"model_sku": "sku",
				"price_info": [
					{
						"original_price": 52.4
					}
				],
				"seller_stock": [
					{
						"location_id": "-",
						"stock": 0
					}
				],
				"weight": 1.1
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/product/add_model?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"model_list\": [
      {
         \"gtin_code\": \"-\",
         \"model_sku\": \"SKU\",
         \"original_price\": 38.3,
         \"seller_stock\": [
            {
               \"location_id\": \"-\",
               \"stock\": 0
            }
         ],
         \"weight\": 1.1,
         \"bcrs_setting\": {
            \"container_unit_list\": [
               {
                  \"quantity_per_pack\": 12,
                  \"volume\": 600
               }
            ]
         },
         \"tier_index\": [
            0
         ]
      }
   ],
   \"item_id\": 1000
}")
.asString();
```
