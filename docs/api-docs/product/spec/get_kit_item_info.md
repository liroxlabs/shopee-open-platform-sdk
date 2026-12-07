# v2.product.get_kit_item_info

method: GET  path: /api/v2/product/get_kit_item_info

## Request Parameters

- item_id (int64) REQUIRED limits=[0,50]
  sample: 28001430
  desc: <p>ID of kit item.</p>

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Indicate waring details if hit waring. Empty if no waring happened.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  product_info (object): 
    item_id (int64): <p>ID of this kit item.<br /></p>
    item_name (string): <p>The name of this kit item.<br /></p>
    category_id (int64[]): <p>The category of this kit item, sync from the category of the main component of this kit item.</p>
    item_status (string): <p>Enumerated type that defines the current status of the item. Applicable values: NORMAL, BANNED, UNLIST,&nbsp;SELLER_D
    item_sku (string): <p>An item SKU (stock keeping unit) is an identifier defined by a seller, sometimes called parent SKU. Item SKU can be a
    images (object): <p>Item images with 1:1 ratio.<br /></p>
      image_id_list (string[]): <p>List of image id.<br /></p>
      image_url_list (string[]): <p>List of image url.<br /></p>
      image_ratio (string): <p>1:1</p>
    long_images (object): <p>Item images with 3:4 ratio.<br /></p>
      image_id_list (string[]): <p>List of image id.<br /></p>
      image_url_list (string[]): <p>List of image url.<br /></p>
      image_ratio (string): <p>3:4</p>
    description_info (object): <p>Rich text description field. Only whitelist sellers can use it.<br /></p>
      extended_description (object): <p>If description_type is extended , Description information will be returned through this field.<br /></p>
        field_list (object[]): <p>Field of extended description.<br /></p>
          field_type (string): <p>Type of extended description field. See Data Definition- description_field_type (text , image).<br /></p>
          text (string): <p>If field_type is text, text information will be returned through this field.<br /></p>
          image_info (object): <p>If field_type is image, image will be returned through this field.<br /></p>
            image_id (string): <p>Image id.<br /></p>
            image_url (string): <p>Image url.<br /></p>
    description (string): <p>If description_type is normal, description information will be returned through this field, else description will be 
    description_type (string): <p>Type of description : values: See Data Definition- description_type (normal , extended).<br /></p>
    video_list (object): <p>Info of video list.<br /></p>
      video_url (string): <p>Url of video.<br /></p>
      thumbnail_url (string): <p>Thumbnail of video.<br /></p>
      duration (int32): <p>Duration of video.<br /></p>
    attributes (object[]): <p>The attributes of this kit item, sync from the attributes of the main component of this kit item.<br /></p>
      attribute_id (int64): <p>The Identify of each attribute.<br /></p>
      original_attribute_name (string): <p>The name of each attribute.<br /></p>
      attribute_value_list (object[]): 
        value_id (int64): <p>Unique identifier for value of this item attribute.<br /></p>
        original_value_name (string): <p>Value name of this item attribute.<br /></p>
        value_unit (string): <p>Value unit of this item attribute.<br /></p>
    weight (string): <p>The weight of this kit item, the unit is KG.</p>
    dimension (object): <p>The dimension of this kit item.</p>
      package_length (int32): <p>The length of package for this item, the unit is CM.<br /></p>
      package_width (int32): <p>The width of package for this item, the unit is CM.<br /></p>
      package_height (int32): <p>The height of package for this item, the unit is CM.<br /></p>
    brand_info (object): <p>The brand of this kit item, sync from the brand of the main component of this kit item.<br /></p>
      brand_id (int64): <p>Id of brand.<br /></p>
      original_brand_name (string): <p>Original name of brand.<br /></p>
    model_list (object[]): <p>Model info list, model number at most 9.<br /></p>
      model_id (int64): <p>ID of this kit model.<br /></p>
      model_sku (int64): <p>Seller SKU of this kit model.<br /></p>
      original_price (float): <p>Original price of this kit model.<br /></p>
      tier_index (int32[]): <p>Tier index of this kit model.<br /></p>
      component_list (object[]): 
        component_item_id (int64): <p>ID of the item that composes this kit model.<br /></p>
        component_item_name (string): <p>Name of the item that composes this kit model.<br /></p>
        component_model_id (int64): <p>ID of the model that composes this kit model.<br /></p>
        component_model_name (string): <p>Name of the model that composes this kit model.<br /></p>
        quantity (int32): <p>The amount of the item/model that composes this kit model.<br /></p>
        main_component (boolean): <p>Whether this item/model is the main component for this kit.</p>
        component_item_or_model_image (string): 
        component_item_or_model_sku (string): 
    pre_order_info (object): 
      is_pre_order (boolean): 
      days_to_ship (int32): 
    tier_variation_list (object[]): <p>Variation config of item.<br /></p>
      name (string): <p>Variation name.<br /></p>
      option_list (object[]): <p>Option list.<br /></p>
        option (string): <p>Option name.<br /></p>
        image (object[]): 
          image_id (string): <p>Id of image.<br /></p>
          image_url (string): <p>Url of image.<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "04af1e367f32142ecc4cf9be502b6141",
    "response": {
        "product_info": {
            "attributes": [],
            "brand_info": {
                "brand_id": 0,
                "original_brand_name": "No brand"
            },
            "category_id": 107290,
            "create_time": 1725439928,
            "description_info": {
                "extended_description": {
                    "field_list": [
                        {
                            "field_type": "text",
                            "text": "item description sample"
                        }
                    ]
                }
            },
            "description_type": "extended",
            "dimension": {
                "package_height": 10,
                "package_length": 10,
                "package_width": 10
            },
            "image": {
                "image_id_list": [
                    "br-11134207-7r98o-lzri4neb5vcv18",
                    "br-11134207-7r98o-lzri4neb0933bc",
                    "br-11134207-7r98o-lzri4neba3275b"
                ],
                "image_ratio": "1:1",
                "image_url_list": [
                    "https://cf.shopee.com.br/file/br-11134207-7r98o-lzri4neb5vcv18",
                    "https://cf.shopee.com.br/file/br-11134207-7r98o-lzri4neb0933bc",
                    "https://cf.shopee.com.br/file/br-11134207-7r98o-lzri4neba3275b"
                ]
            },
            "item_id": 885138291,
            "item_name": "item name sample",
            "item_sku": "item sku sample",
            "item_status": "NORMAL",
            "logistic_info": [
                {
                    "enabled": true,
                    "is_free": false,
                    "logistic_id": 90003,
                    "logistic_name": "Correios",
                    "size_id": 0
                }
            ],
            "model_list": [
                {
                    "component_list": [
                        {
                            "component_item_id": 892571386,
                            "component_item_name": "test item 1",
                            "component_model_id": 18500720947,
                            "component_model_name": "test model 1",
                            "component_item_or_model_image": "br-11134207-7r98o-lzr1wsi9uadba5",
                            "component_item_or_model_sku": "test item 1",
                            "main_component": false,
                            "quantity": 3
                        },
                        {
                            "component_item_id": 892571385,
                            "component_item_name": "test item 2",
                            "component_model_id": 18500720944,
                            "component_model_name": "test model 2",
                            "component_item_or_model_image": "br-11134207-7r98o-lzr1lyf8hji786",
                            "component_item_or_model_sku": "test item 2",
                            "main_component": false,
                            "quantity": 2
                        }
                    ],
                    "model_id": 19250366170,
                    "model_sku": "",
                    "original_price": 14,
                    "tier_index": [
                        0
                    ]
                },
                {
                    "component_list": [
                        {
                            "component_item_id": 892571386,
                            "component_item_name": "test item 3",
                            "component_model_id": 18500720950,
                            "component_model_name": "test model 3",
                            "component_item_or_model_image": "br-11134207-7r98o-lzr1wsi9uadba5",
                            "component_item_or_model_sku": "test item 3",
                            "main_component": true,
                            "quantity": 1
                        },
                        {
                            "component_item_id": 892571385,
                            "component_item_name": "test item 4",
                            "component_model_id": 18500720943,
                            "component_model_name": "test model 4",
                            "component_item_or_model_image": "br-11134207-7r98o-lzr1lyf8hji786",
                            "component_item_or_model_sku": "test item 4",
                            "main_component": false,
                            "quantity": 2
                        }
                    ],
                    "model_id": 19250366171,
                    "model_sku": "",
                    "original_price": 12,
                    "tier_index": [
                        1
                    ]
                }
            ],
            "pre_order_info": {
                "days_to_ship": 2,
                "is_pre_order": false
            },
            "sync_setting": {
                "auto_sync_dts": false
            },
            "tier_variation_list": [
                {
                    "name": "variation name sample",
                    "option_list": [
                        {
                            "option": "Kit Variation 1"
                        },
                        {
                            "option": "Kit Variation 2"
                        }
                    ]
                }
            ],
            "update_time": 1725881434,
            "video_list": [],
            "weight": "1.5"
        }
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_kit_item_info?access_token=access_token&item_id=28001430&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
