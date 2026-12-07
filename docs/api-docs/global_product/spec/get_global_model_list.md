# v2.global_product.get_global_model_list

method: GET  path: /api/v2/global_product/get_global_model_list

## Request Parameters

- global_item_id (int64) REQUIRED
  sample: 28001461
  desc: The id of global item.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  tier_variation (object[]): Tier variation information of global item.
    name (string): Tier name.
    option_list (object[]): Tier option list for corresponding tier name.
      option (string): Tier option.
      image (object): Image information of tier.
        image_url (string): Image url.
        image_id (string): Id of image.
  global_model (object[]): Global models.
    global_model_id (int64): Id of global model.
    global_model_sku (string): Sku of global model.
    price_info (object): Price info of global model.
      original_price (float): Original price of global model.
    stock_info (object[]): Stock info of global model.
      stock_type (int32): Stock type. "1" means wms on hand, "2" means seller on hand.
      stock_location_id (string): Stock location id.
      current_stock (int32): Current stock.
      normal_stock (int32): Normal stock.
      reserved_stock (int32): Reserved stock.
    tier_index (int32[]): Tier index of global model.
    weight (string): <p>The weight of this global model, the unit is KG.</p><p>If don't set the weight of this global model, will use the wei
    dimension (object): <p>The dimension of this global model.</p><p>If don't set the dimension of this global model, will use the dimension of 
      package_height (int32): <p>The height of package for this global model, the unit is CM.<br /></p>
      package_length (int32): <p>The length of package for this global model, the unit is CM.<br /></p>
      package_width (int32): <p>The width of package for this global model, the unit is CM.<br /></p>
    pre_order (object): <p>Pre-order information of this global model.</p><p><br /></p><p>Notes:&nbsp;</p><p>If don't set the DTS of this global
      days_to_ship (int32): <p>Days to ship.</p>
    is_fulfillment_by_shopee (boolean): <p>If it it a FBS model</p>
  standardise_tier_variation (object[]): <p>Standardise Tier variation information of global item.<br /></p>
    variation_id (int32): <p>Standardise Tier variation ID.<br /></p>
    variation_name (string): <p>Standardise Tier variation Name.<br /></p>
    variation_group_id (int32): <p>Standardise Tier variation Group ID.<br /></p>
    variation_option_list (object[]): <p>Standardise Tier variation Options List.<br /></p>
      variation_option_id (int32): <p>Standardise Tier variation Option ID.<br /></p>
      variation_option_name (string): <p>Standardise Tier variation Option Name.<br /></p>
      image_id (string): <p>ID of image<br /></p>
      image_url (string): <p>URL of image<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "369c79e9a42147f6912e2bf21c96ba23",
    "response": {
        "tier_variation": [
            {
                "name": "tier name 1",
                "option_list": [
                    {
                        "option": "tier option 1",
                        "image": {
                            "image_url": "https://cf.shopee.sg/file/c54265d475b85e00ffb2404585e32b6f",
                            "image_id": "c54265d475b85e00ffb2404585e32b6f"
                        }
                    },
                    {
                        "option": "tier option 2",
                        "image": {
                            "image_url": "https://cf.shopee.sg/file/c54265d475b85e00ffb2404585e32b61",
                            "image_id": "c54265d475b85e00ffb2404585e32b61"
                        }
                    }
                ]
            },
            {
                "name": "tier name 2",
                "option_list": [
                    {
                        "option": "tier option 1",
                        "image": {
                            "image_url": "https://cf.shopee.sg/file/c54265d475b85e00ffb2404585e32b66",
                            "image_id": "c54265d475b85e00ffb2404585e32b66"
                        }
                    },
                    {
                        "option": "tier option 2",
                        "image": {
                            "image_url": "https://cf.shopee.sg/file/c54265d475b85e00ffb2404585e32b69",
                            "image_id": "c54265d475b85e00ffb2404585e32b69"
                        }
                    }
                ]
            }
        ],
        "global_model": [
            {
                "global_model_id": 2000449065,
                "global_model_sku": "model sku",
                "price_info": {
                    "original_price": 100.5
                },
                "stock_info": [
                    {
                        "stock_type": 1,
                        "stock_location_id": 1020,
                        "current_stock": 10,
                        "normal_stock": 10,
                        "reserved_stock": 10
                    }
                ],
                "tier_index": [0, 0]
            },
            {
                "global_model_id": 2000449066,
                "global_model_sku": "model sku",
                "price_info": {
                    "original_price": 100.5
                },
                "stock_info": [
                    {
                        "stock_type": 1,
                        "stock_location_id": 1020,
                        "current_stock": 10,
                        "normal_stock": 10,
                        "reserved_stock": 10
                    }
                ],
                "tier_index": [0, 1]
            },
            {
                "global_model_id": 2000449067,
                "global_model_sku": "model sku",
                "price_info": {
                    "original_price": 100.5
                },
                "stock_info": [
                    {
                        "stock_type": 1,
                        "stock_location_id": 1020,
                        "current_stock": 10,
                        "normal_stock": 10,
                        "reserved_stock": 10
                    }
                ],
                "tier_index": [1, 0]
            },
            {
                "global_model_id": 2000449068,
                "global_model_sku": "model sku",
                "price_info": {
                    "original_price": 100.5
                },
                "stock_info": [
                    {
                        "stock_type": 1,
                        "stock_location_id": 1020,
                        "current_stock": 10,
                        "normal_stock": 10,
                        "reserved_stock": 10
                    }
                ],
                "tier_index": [1, 1]
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/global_product/get_global_model_list?access_token=access_token&timestamp=timestamp&sign=sign&global_item_id=2800146127&merchant_id=merchant_id&partner_id=partner_id")
.asString();
```
