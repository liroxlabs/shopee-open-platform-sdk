# v2.global_product.init_tier_variation

method: POST  path: /api/v2/global_product/init_tier_variation

## Request Parameters

- global_model (object[]) REQUIRED
  desc: Model info list, model number at most 50
    - original_price (float) REQUIRED
      sample: 12.34
      desc: Original price of global model.
    - seller_stock (object[]) REQUIRED
      desc: <p>seller_stock of global item<br /></p>
        - location_id (string) REQUIRED
          sample: CNZ
          desc: <p>location_id of stock, if the merchant has 3PF shop, the location_id cannot be empty, can use the&nbsp;<a href="https://open.shopee.com/documents/v2
        - stock (int64) REQUIRED
          sample: 100
          desc: <p>stock<br /></p>
    - global_model_sku (string) REQUIRED
      sample: sku
      desc: Sku of global model. model_sku length information needs to be no more than 100 characters.
    - tier_index (int32[]) REQUIRED
      sample: [0,1]
      desc: <p>Tier index of global model. Index starts from 0.</p><p><br /></p><p>If you want to update one tier/two tier to no tier, can just pass the tier_vari
    - weight (float) REQUIRED
      sample: 1.1
      desc: <p>The weight of this global model, the unit is KG.</p><p>If don't set the weight of this global model, will use the weight of global item by default.
    - dimension (object) REQUIRED
      desc: <p>The dimension of this global model.</p><p>If don't set the dimension of this global model, will use the dimension of global item by default.</p>
        - package_height (int32) REQUIRED
          sample: 11
          desc: <p>The height of package for this global model, the unit is CM.<br /></p>
        - package_length (int32) REQUIRED
          sample: 11
          desc: <p>The length of package for this global model, the unit is CM.<br /></p>
        - package_width (int32) REQUIRED
          sample: 11
          desc: <p>The width of package for this global model, the unit is CM.<br /></p>
    - pre_order (object) REQUIRED
      desc: <p>Pre-order information of this global model.</p><p><br /></p><p>Notes:&nbsp;</p><p>If don't set the DTS of this global model, will use the DTS of th
        - days_to_ship (int32) REQUIRED
          sample: 2
          desc: <p>Days to ship. Please get the days_to_ship range from the get_dts_limit API.</p>
- global_item_id (int32) REQUIRED
  sample: 22001469
  desc: ID of global item.
- standardise_tier_variation (object[]) REQUIRED
  desc: <p>There is at least one standardise_tier_variation and&nbsp;tier_variation.<br /></p><p><br /></p><p>If you want to update one tier/two tier to no ti
    - variation_id (int32) REQUIRED
      desc: <p>standardise tier variation ID<br /></p>
    - variation_name (string) REQUIRED
      desc: <p>standardise tier variation name<br /></p>
    - variation_group_id (int32) REQUIRED
      desc: <p>standardise tier variation group ID<br /></p>
    - variation_option_list (object[]) REQUIRED
      desc: <p>standardise tier variation option list<br /></p>
        - variation_option_id (int32) REQUIRED
          desc: <p>standardise tier variation option ID<br /></p>
        - variation_option_name (string) REQUIRED
          desc: <p>standardise tier variation option value<br /></p>
        - image_id (string) REQUIRED
          desc: <p>standardise tier variation option image ID<br /></p>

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

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/global_product/init_tier_variation?access_token=access_token&merchant_id=merchant_id&partner_id=partner_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"global_item_id\": 22001469,
   \"global_model\": [
      {
         \"dimension\": {
            \"package_height\": 11,
            \"package_length\": 11,
            \"package_width\": 11
         },
         \"global_model_sku\": \"sku\",
         \"original_price\": 12.34,
         \"pre_order\": {
            \"days_to_ship\": 2
         },
         \"seller_stock\": [
            {
               \"location_id\": \"CNZ\",
               \"stock\": 100
            }
         ],
         \"tier_index\": [
            0,
            1
         ],
         \"weight\": 1.1
      }
   ],
   \"standardise_tier_variation\": [
      {
         \"variation_group_id\": 0,
         \"variation_id\": 0,
         \"variation_name\": \"-\",
         \"variation_option_list\": [
            {
               \"image_id\": \"-\",
               \"variation_option_id\": 0,
               \"variation_option_name\": \"-\"
            }
         ]
      }
   ],
   \"tier_variation\": [
      {
         \"name\": \"tier 1\",
         \"option_list\": [
            {
               \"image\": {
                  \"image_id\": \"c54265d475b85e00ffb2404585e32b6f\"
               },
               \"option\": \"opt\"
            }
         ]
      }
   ]
}")
.asString();
```
