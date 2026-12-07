# v2.product.update_kit_item

method: POST  path: /api/v2/product/update_kit_item

## Request Parameters

- item_id (int64) REQUIRED
  sample: 28001430
  desc: <p>ID of kit item.<br /></p>
- item_setting (object) REQUIRED
    - item_name (string) REQUIRED
      sample: item name sample
      desc: <p>The name of this kit item.<br /></p>
    - images (object) REQUIRED
      desc: <p>Item images with 1:1 ratio.<br /></p>
        - image_id_list (string[]) REQUIRED
          desc: <p>ID of image.<br /></p>
    - long_images (object) REQUIRED
      desc: <p>Item images with 3:4 ratio.<br /></p>
        - image_id_list (string[]) REQUIRED
          desc: <p>ID of image.<br /></p>
    - video_upload_id (string[]) REQUIRED
      sample: ["sg_f4bde9bc-ff3c-485e-a6dd-3161dab4b942_000000"]
      desc: <p>Video upload ID returned from video uploading API. Only accept one video_upload_id.<br /></p>
    - description (string) REQUIRED
      sample: item description sample
      desc: <p>If description_type is normal, description information should be set by this field.<br /></p>
    - description_info (object) REQUIRED
      desc: <p>Rich text description field. Only whitelist sellers can use it. If you use the field, please upload the description_type=extended otherwise api wil
        - extended_description (object) REQUIRED
          desc: <p>If description_type is extended , Description information should be set by this field.<br /></p>
            - field_list (object[]) REQUIRED
              desc: <p>Field of extended description.<br /></p>
                - field_type (string) REQUIRED
                  desc: <p>Type of extended description field. See Data Definition- description_field_type (text , image).<br /></p>
                - text (string) REQUIRED
                  desc: <p>If field_type is text, text information will be set by this field.<br /></p>
                - image_info (object) REQUIRED
                  desc: <p>If field_type is image, image will be set by this field.<br /></p>
                    - image_id (string) REQUIRED
                      desc: <p>Image id.<br /></p>
    - description_type (string) REQUIRED
      sample: extended
      desc: <p>See Data Definition- description_type (normal , extended). If you want to use extended_description, this field must be inputed.<br /></p>
    - logistic_info (object[]) REQUIRED
      desc: <p>Logistic channel setting.<br /></p>
        - logistic_id (int64) REQUIRED
          desc: <p>ID of the channel.<br /></p>
        - enabled (boolean) REQUIRED
          desc: <p>Whether channel is enabled for this kit item.<br /></p>
        - shipping_fee (float) REQUIRED
          desc: <p>Shipping fee. Only needed when logistics fee_type = CUSTOM_PRICE.<br /></p>
        - size_id (int64) REQUIRED
          desc: <p>Size ID. Only needed when logistic fee_type = SIZE_SELECTION.<br /></p>
        - is_free (boolean) REQUIRED
          desc: <p>Whether cover shipping fee for buyer.<br /></p>
    - unlisted (boolean) REQUIRED
      sample: false
      desc: <p>Unlist or not.<br /></p>
    - item_sku (string) REQUIRED
      sample: item sku sample
      desc: <p>SKU tag of item<br /></p>
    - weight (float) REQUIRED
      sample: 1.1
      desc: <p>The weight of this kit item, the unit is KG.<br /></p>
    - dimension (object) REQUIRED
      desc: <p>The dimension of this kit item.<br /></p>
        - package_length (int32) REQUIRED
          sample: 11
          desc: <p>The length of package for this kit item, the unit is CM.<br /></p>
        - package_width (int32) REQUIRED
          sample: 11
          desc: <p>The width of package for this kit item, the unit is CM.<br /></p>
        - package_height (int32) REQUIRED
          sample: 11
          desc: <p>The height of package for this kit item, the unit is CM.<br /></p>
    - pre_order (object) REQUIRED
      desc: <p>Pre order setting.<br /></p>
        - is_pre_order (boolean) REQUIRED
          sample: false
          desc: <p>Whether kit item is pre order.<br /></p>
        - days_to_ship (int64) REQUIRED
          sample: 10
          desc: <p>The guaranteed days to ship orders. Please get the days_to_ship range from get_kit_item_limit api.<br /></p>
    - model_list (object[]) REQUIRED
      desc: <p>Model info list, model number at most 9.<br /></p>
        - model_id (int64) REQUIRED
          sample: 1002066586922
          desc: <p>ID of this kit model.<br /></p>
        - tier_index (int64[]) REQUIRED
          sample: [2]
          desc: <p>Tier index of this kit model.<br /></p>
        - model_sku (string) REQUIRED
          sample: model sku sample
          desc: <p>Seller SKU of this kit model, model_sku length information needs to be no more than 100 characters.<br /></p>
        - original_price (float) REQUIRED
          sample: 38.3
          desc: <p>Original price of this kit model.<br /></p>
        - component_list (object[]) REQUIRED
          desc: <p>Please get the amount of item/model that one kit model support from get_kit_item_limit.<br /></p>
            - component_item_id (int64) REQUIRED
              sample: 892568916
              desc: <p>ID of the item that composes this kit model.<br /></p>
            - component_model_id (int64) REQUIRED
              sample: 8501462426
              desc: <p>ID of the model that composes this kit model.<br /></p>
            - quantity (int64) REQUIRED
              sample: 2
              desc: <p>The amount of the item/model that composes this kit model.<br /></p>
            - main_component (boolean) REQUIRED
              sample: false
              desc: <p>Whether this item/model is the main component for this kit.</p><p>One kit item can only have one item/model as main component.</p>
    - tier_variation_list (object[]) REQUIRED
      desc: <p>Tier variation info list.&nbsp;</p><p>Only support one tier variation, and each kit item can have from 1 to 9 kit variations.</p>
        - name (string) REQUIRED
          desc: <p>Tier variation name.<br /></p>
        - option_list (object[]) REQUIRED
          desc: <p>Tier variation option info list.<br /></p>
            - option (string) REQUIRED
              desc: <p>Option name.<br /></p>
            - image (object) REQUIRED
              desc: <p>Option image.<br /></p>
                - image_id (string) REQUIRED
                  desc: <p>ID of image. If you choose to define, you need to define an image for all options.<br /></p>
- sync_setting (object) REQUIRED
    - auto_sync_dts (boolean) REQUIRED
      desc: <p>Auto sync the pre_order setting from main component or not.<br /></p>

## Response Parameters

error (string): 
message (string): 
warning (string): 
request_id (string): 

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "cfe8f48ee16ed5d246259e6e88551041",
    "warning": ""
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.uat.shopeemobile.com/api/v2/product/update_kit_item?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"item_id\": 0,
   \"item_setting\": {
      \"description\": \"-\",
      \"description_info\": {
         \"extended_description\": {
            \"field_list\": [
               {
                  \"field_type\": \"-\",
                  \"image_info\": {
                     \"image_id\": \"-\"
                  },
                  \"text\": \"-\"
               }
            ]
         }
      },
      \"description_type\": \"-\",
      \"dimension\": {
         \"package_height\": 0.1,
         \"package_length\": 0.1,
         \"package_width\": 0.1
      },
      \"images\": {
         \"image_id_list\": [
            \"-\"
         ]
      },
      \"item_name\": \"-\",
      \"item_sku\": \"-\",
      \"logistic_info\": [
         {
            \"enabled\": true,
            \"is_free\": true,
            \"logistic_id\": 0,
            \"shipping_fee\": 0.1,
            \"size_id\": 0
         }
      ],
      \"long_images\": {
         \"image_id_list\": [
            \"-\"
         ]
      },
      \"model_list\": [
         {
            \"component_list\": [
               {
                  \"component_item_id\": 0,
                  \"component_model_id\": 0,
                  \"main_component\": true,
                  \"quantity\": 0
               }
            ],
            \"model_id\": 0,
            \"model_sku\": \"-\",
            \"original_price\": 0.1
         }
      ],
      \"pre_order\": {
         \"days_to_ship\": 0,
         \"is_pre_order\": true
      },
      \"tier_variation_list\": [
         {
            \"name\": \"-\",
            \"option_list\": [
               {
                  \"image\": {
                     \"image_id\": \"-\"
                  },
                  \"option\": \"-\"
               }
            ]
         }
      ],
      \"unlisted\": true,
      \"video_upload_id\": [
         \"-\"
      ],
      \"weight\": 0.1
   },
   \"sync_setting\": {
      \"auto_sync_dts\": true
   }
}")
.asString();
```
