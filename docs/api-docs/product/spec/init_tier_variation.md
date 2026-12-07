# v2.product.init_tier_variation

method: POST  path: /api/v2/product/init_tier_variation

## Request Parameters

- item_id (int64) REQUIRED
  sample: 1000
  desc: ID of item
- model (object[]) REQUIRED
  desc: Model info list, model number at most 50
    - tier_index (int32[]) REQUIRED
      sample: [0]
      desc: <p>Tier index of this model.</p><p><br /></p><p>If you want to update one tier/two tier to no tier, can just pass the tier_variation and standardise_t
    - original_price (float) REQUIRED
      sample: 38.3
      desc: <p>Original price of this model.</p><p><b><font color="#c24f4a">For CO local VAT responsible seller：</font></b>Please remember the price you set in he
    - model_sku (string) REQUIRED
      sample: SKU
      desc: Seller SKU of this model, model_sku length information needs to be no more than 100 characters.
    - seller_stock (object[]) REQUIRED
      desc: <p>new stock info（Please notice that stock(including Seller Stock and Shopee Stock) should be larger than or equal to real-time reserved stock）<br /><
        - location_id (string) REQUIRED
          desc: <p>location id, you can get the location id from v2.shop.get_warehouse_detail api, if seller don't have any warehouse, you don't need to upload this f
        - stock (int32) REQUIRED
          desc: <p>stock</p>
    - gtin_code (string) REQUIRED
      desc: <p>- GTIN is an identifier for trade items, developed by the international organization GS1.</p><p>- They have 8 to 14 digits. The most common are UPC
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
          desc: <p>Whether the model is pre order.<br /></p>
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
- standardise_tier_variation (object[]) REQUIRED
  desc: <p>There is at least one standardise_tier_variation and&nbsp;tier_variation.</p><p><br /></p><p>If you want to update one tier/two tier to no tier, ca
    - variation_id (int32) REQUIRED
      sample: 1
      desc: <p>standardise tier variation ID.<br /></p>
    - variation_name (string) REQUIRED
      sample: name1
      desc: <p>standardise tier variation name<br /></p>
    - variation_group_id (int32) REQUIRED
      sample: 2
      desc: <p>standardise tier variation group ID<br /></p>
    - variation_option_list (object[]) REQUIRED
      desc: <p>standardise tier variation option list<br /></p>
        - variation_option_id (int32) REQUIRED
          desc: <p>standardise tier variation option ID.<br /></p>
        - variation_option_name (string) REQUIRED
          sample: option2
          desc: <p>standardise tier variation option value<br /></p>
        - image_id (string) REQUIRED
          sample: 82becb4830bd2ee90ad6acf8a9dc26d7
          desc: <p>standardise tier variation option image ID<br /></p>

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking
response (object): 
  item_id (int64): ID of item
  tier_variation (object[]): Variations of item
    name (string): Variation name
    option_list (object[]): Options of this variation
      image (object): Image of this option
        image_url (string): URL of image
      option (string): Option name
  model (object[]): 
    tier_index (object[]): Tier index of model. Index starts from 0.
    model_id (int64): ID of model
    model_sku (string): Seller SKU of this model
    price_info (object[]): 
      original_price (float): Original price
    seller_stock (object[]): <p>new stock info<br /></p>
      location_id (string): <p>location id<br /></p>
      stock (int32): <p>stock</p>
    weight (float): <p>The weight of this model, the unit is KG.</p><p>If don't set the weight of this model, will use the weight of item by
    dimension (object): <p>The dimension of this model.</p><p>If don't set the dimension of this model, will use the dimension of item by defaul
      package_height (int32): <p>The height of package for this model, the unit is CM.<br /></p>
      package_length (int32): <p>The length of package for this model, the unit is CM.<br /></p>
      package_width (int32): <p>The width of package for this model, the unit is CM.<br /></p>
    ssp_id (int64): <p>The ID of the Standardized Shop Product (SSP) to associate with the default model of the new item. The value must be 
    cssp_id (int64): <p>The ID of the country-specific Standardized Shop Product (CSSP) to associate with the default model of the new item. 

## Response Sample

```json
{
  "error": "-",
  "message": "-",
  "warning": "-",
  "request_id": "req-123456",
  "response": {
    "tier_variation": [
      {
        "name": "Color",
        "option_list": [
          {
            "image": { "image_url": "https://cf.shopee.sg/file/img-cream" },
            "option": "Cream stripe"
          },
          {
            "image": { "image_url": "https://cf.shopee.sg/file/img-blue" },
            "option": "Blue stripe"
          },
          {
            "image": { "image_url": "https://cf.shopee.sg/file/img-mint" },
            "option": "Mint stripe"
          }
        ]
      },
      {
        "name": "Size",
        "option_list": [
          { "option": "S" },
          { "option": "M" },
          { "option": "L" }
        ]
      }
    ],
    "model": [
      {
        "tier_index": [0,0],
        "model_id": 43464493931,
        "model_sku": "SKU-Cream-S",
        "price_info": [{ "original_price": 100000 }],
        "seller_stock": [{ "location_id": "-", "stock": 3 }],
        "weight": 1.1
      },
      {
        "tier_index": [0,1],
        "model_id": 43464493932,
        "model_sku": "SKU-Cream-M",
        "price_info": [{ "original_price": 100000 }],
        "seller_stock": [{ "location_id": "-", "stock": 2 }],
        "weight": 1.1
      },
      {
        "tier_index": [0,2],
        "model_id": 43464493933,
        "model_sku": "SKU-Cream-L",
        "price_info": [{ "original_price": 100000 }],
        "seller_stock": [{ "location_id": "-", "stock": 0 }],
        "weight": 1.1
      },
      {
        "tier_index": [1,0],
        "model_id": 43464493934,
        "model_sku": "SKU-Blue-S",
        "price_info": [{ "original_price": 100000 }],
        "seller_stock": [{ "location_id": "-", "stock": 1 }],
        "weight": 1.1
      },
      {
        "tier_index": [1,1],
        "model_id": 43464493935,
        "model_sku": "SKU-Blue-M",
        "price_info": [{ "original_price": 100000 }],
        "seller_stock": [{ "location_id": "-", "stock": 4 }],
        "weight": 1.1
      },
      {
        "tier_index": [1,2],
        "model_id": 43464493936,
        "model_sku": "SKU-Blue-L",
        "price_info": [{ "original_price": 100000 }],
        "seller_stock": [{ "location_id": "-", "stock": 3 }],
        "weight": 1.1
      },
      {
        "tier_index": [2,0],
        "model_id": 43464493937,
        "model_sku": "SKU-Mint-S",
        "price_info": [{ "original_price": 100000 }],
        "seller_stock": [{ "location_id": "-", "stock": 1 }],
        "weight": 1.1
      },
      {
        "tier_index": [2,1],
        "model_id": 43464493938,
        "model_sku": "SKU-Mint-M",
        "price_info": [{ "original_price": 100000 }],
        "seller_stock": [{ "location_id": "-", "stock": 2 }],
        "weight": 1.1
      },
      {
        "tier_index": [2,2],
        "model_id": 43464493939,
        "model_sku": "SKU-Mint-L",
        "price_info": [{ "original_price": 100000 }],
        "seller_stock": [{ "location_id": "-", "stock": 5 }],
        "weight": 1.1
      }
    ]
  }
}


```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/product/init_tier_variation?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"model\": [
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
   \"standardise_tier_variation\": [
      {
         \"variation_group_id\": 2,
         \"variation_id\": 1,
         \"variation_name\": \"name1\",
         \"variation_option_list\": [
            {
               \"image_id\": \"82becb4830bd2ee90ad6acf8a9dc26d7\",
               \"variation_option_id\": 0,
               \"variation_option_name\": \"option2\"
            }
         ]
      }
   ],
   \"tier_variation\": [
      {
         \"name\": \"Color\",
         \"option_list\": [
            {
               \"image\": {
                  \"image_id\": \"82becb4830bd2ee90ad6acf8a9dc26d7\"
               },
               \"option\": \"Red\"
            }
         ]
      }
   ],
   \"item_id\": 43464493923
}")
.asString();
```
