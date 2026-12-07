# v2.global_product.get_global_item_info

method: GET  path: /api/v2/global_product/get_global_item_info

## Request Parameters

- global_item_id_list (int64) REQUIRED
  desc: Global item id list. Length limit is [1,20].

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning massage.
request_id (string): The identifier of the API request for error tracking.
response (object): 
  global_item_list (object[]): 
    global_item_id (int64): Shopee's unique identifier for an global item.
    global_item_name (string): Name of the global item.
    description (string): Description of the global item.
    global_item_sku (string): An global item SKU (stock keeping unit) is an identifier defined by a seller, sometimes called parent SKU. Item SKU can 
    global_item_status (string): The current status of the item. You can only query global product with normal status, otherwise api will return error.
    create_time (timestamp): Timestamp that indicates the date and time that the global item was created.
    update_time (timestamp): Timestamp that indicates the last time that there was a change in value of the global item.
    stock_info (object[]): If the item has models, this field will not be returned, please get it through get_model_list api.
      stock_type (int32): The stock type.
      stock_location_id (string): location_id of the stock.
      normal_stock (int32): The normal stock quantity of the variation in the listing currency.
      reserved_stock (int32): The reserved stock quantity of the variation in the listing currency.
    price_info (object[]): If the item has models, price_info will not be returned. Please get the price of each model through the get_global_model
      currency (string): The three-digit code representing the currency unit used for the item in Shopee Listings.
      original_price (float): The original price of the item in the listing currency.
      sip_item_price (float): SIP item price.
      sip_item_price_source (string): source of sip' price. ( auto or manual).
    image (object): 
      image_id_list (string[]): List of image url.
      image_url_list (string[]): List of image id.
    weight (string): <p>The weight of this global item, the unit is KG.</p><p>If set the weight of global models under this item, will return
    dimension (object): <p>The dimension of this global item.</p><p>If set the dimension of global models under this global item, will return th
      package_length (int32): <p>The length of package for this global item, the unit is CM.</p>
      package_width (int32): <p>The width of package for this global item, the unit is CM.</p>
      package_height (int32): <p>The height of package for this global item, the unit is CM.</p>
    pre_order (object): <p>If set the DTS of global models under this item, will return the max DTS of all global models during the switching pe
      days_to_ship (int32): Days to ship.
    size_chart (string): Url of size chart image.
    condition (string): Is it second-hand.
    has_model (boolean): Does it contain model.
    video (object): 
      video_url (string): Url of video.
      thumbnail_url (string): Thumbnail of video.
      duration (int32): Duration of video.
    category_id (int32): Shopee's unique identifier for a category.
    brand (object): 
      brand_id (int32): Id of brand.
      original_brand_name (string): Original name of brand.
    attribute_list (object[]): 
      attribute_id (int32): The Identify of each category.
      original_attribute_name (string): The name of each attribute.
      attribute_value_list (object[]): 
        value_id (int32): Unique identifier for value of this item attribute.
        original_value_name (string): Value name of this item attribute.
        value_unit (string): Value unit of this item attribute.
    description_info (object): New description field.New description field. Only whitelist sellers can use it. If you use the field, please upload the 
      extended_description (object): If description_type is extended , Description information will be returned through this field.
        field_list (object[]): Field of extended description
          field_type (string): Type of extended description field: values: See Data Definition- description_field_type (text , image).
          text (string): If field_type is text, text information will be returned through this field.
          image_info (object): If field_type is image, image url will be returned through this field.
            image_id (string): Image id.
            image_url (string): Image url.
    description_type (object): Type of description : values: See Data Definition- description_type (normal , extended).
    is_fulfillment_by_shopee (boolean): <p>whether item is fulfillment by shopee</p>
    size_chart_id (int64): <p>size_chart 模板ID</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "6f235f4a343e4feb8a9ed74c439f6663",
    "response": {
        "global_item_list": [
            {
                "global_item_id": 2700141503,
                "global_item_name": "MY OLD NEW two tier model item 5",
                "description": "MY OLD NEW default no model itemMY OLD NEW default no model itemMY OLD NEW default no model item",
                "global_item_sku": "",
                "global_item_status": 1,
                "create_time": 1605247451,
                "update_time": 1605247451,
                "image": {
                    "image_id_list": [
                        "bf5a022e4624ff6c01ef151001762db7",
                        "1a689fb0124a6d8762761f3ae13815ed",
                        "7432bfa3713715bc1f88f4025241eb6d"
                    ],
                    "image_url_list": [
                        "https://s-cf-tw.shopeesz.com/file/bf5a022e4624ff6c01ef151001762db7",
                        "https://s-cf-tw.shopeesz.com/file/1a689fb0124a6d8762761f3ae13815ed",
                        "https://s-cf-tw.shopeesz.com/file/7432bfa3713715bc1f88f4025241eb6d"
                    ]
                },
                "weight": 1,
                "dimension": {
                    "package_length": 0,
                    "package_width": 0,
                    "package_height": 0
                },
                "pre_order": {
                    "days_to_ship": 2
                },
                "size_chart": "",
                "condition": "NEW",
                "has_model": true
            },
            {
                "global_item_id": 2700141501,
                "global_item_name": "MY OLD NEW two tier model item 9",
                "description": "MY OLD NEW default no model itemMY OLD NEW default no model itemMY OLD NEW default no model item",
                "global_item_sku": "",
                "global_item_status": 1,
                "create_time": 1605247451,
                "update_time": 1605247451,
                "image": {
                    "image_id_list": [
                        "bf5a022e4624ff6c01ef151001762db7",
                        "1a689fb0124a6d8762761f3ae13815ed",
                        "7432bfa3713715bc1f88f4025241eb6d"
                    ],
                    "image_url_list": [
                        "https://s-cf-tw.shopeesz.com/file/bf5a022e4624ff6c01ef151001762db7",
                        "https://s-cf-tw.shopeesz.com/file/1a689fb0124a6d8762761f3ae13815ed",
                        "https://s-cf-tw.shopeesz.com/file/7432bfa3713715bc1f88f4025241eb6d"
                    ]
                },
                "weight": 1,
                "dimension": {
                    "package_length": 0,
                    "package_width": 0,
                    "package_height": 0
                },
                "pre_order": {
                    "days_to_ship": 2
                },
                "size_chart": "",
                "condition": "NEW",
                "has_model": true
            },
            {
                "global_item_id": 2700141500,
                "global_item_name": "MY OLD NEW default no model item",
                "description": "MY OLD NEW default no model itemMY OLD NEW default no model item",
                "global_item_sku": "",
                "global_item_status": 1,
                "create_time": 1605247451,
                "update_time": 1605247451,
                "stock_info": [
                    {
                        "stock_type": 2,
                        "stock_location_id": "KRZ",
                        "normal_stock": 44,
                        "reserved_stock": 0
                    }
                ],
                "price_info": [
                    {
                        "currency": "CNY",
                        "original_price": 0,
                        "sip_item_price":0,
                        "sip_item_price_source":"auto"
                    }
                ],
                "image": {
                    "image_id_list": [
                        "bf5a022e4624ff6c01ef151001762db7",
                        "1a689fb0124a6d8762761f3ae13815ed"
                    ],
                    "image_url_list": [
                        "https://s-cf-tw.shopeesz.com/file/bf5a022e4624ff6c01ef151001762db7",
                        "https://s-cf-tw.shopeesz.com/file/1a689fb0124a6d8762761f3ae13815ed"
                    ]
                },
                "weight": 1,
                "dimension": {
                    "package_length": 0,
                    "package_width": 0,
                    "package_height": 0
                },
                "pre_order": {
                    "days_to_ship": 2
                },
                "size_chart": "",
                "condition": "NEW",
                "has_model": false
            },
            {
                "global_item_id": 2700141449,
                "global_item_name": "MY OLD NEW one tier model item 8",
                "description": "MY OLD NEW default no model itemMY OLD NEW default no model itemMY OLD NEW default no model item",
                "global_item_sku": "",
                "global_item_status": 1,
                "create_time": 1605247451,
                "update_time": 1605247451,
                "image": {
                    "image_id_list": [
                        "bf5a022e4624ff6c01ef151001762db7",
                        "1a689fb0124a6d8762761f3ae13815ed",
                        "906948af93fcc0b36efa60983c200987"
                    ],
                    "image_url_list": [
                        "https://s-cf-tw.shopeesz.com/file/bf5a022e4624ff6c01ef151001762db7",
                        "https://s-cf-tw.shopeesz.com/file/1a689fb0124a6d8762761f3ae13815ed",
                        "https://s-cf-tw.shopeesz.com/file/906948af93fcc0b36efa60983c200987"
                    ]
                },
                "weight": 1,
                "dimension": {
                    "package_length": 0,
                    "package_width": 0,
                    "package_height": 0
                },
                "pre_order": {
                    "days_to_ship": 2
                },
                "size_chart": "",
                "condition": "NEW",
                "has_model": true
            },
            {
                "global_item_id": 2700141448,
                "global_item_name": "MY OLD NEW two tier model item 8",
                "description": "MY OLD NEW default no model itemMY OLD NEW default no model itemMY OLD NEW default no model item",
                "global_item_sku": "",
                "global_item_status": 1,
                "create_time": 1605247451,
                "update_time": 1605247451,
                "image": {
                    "image_id_list": [
                        "bf5a022e4624ff6c01ef151001762db7",
                        "1a689fb0124a6d8762761f3ae13815ed",
                        "7432bfa3713715bc1f88f4025241eb6d"
                    ],
                    "image_url_list": [
                        "https://s-cf-tw.shopeesz.com/file/bf5a022e4624ff6c01ef151001762db7",
                        "https://s-cf-tw.shopeesz.com/file/1a689fb0124a6d8762761f3ae13815ed",
                        "https://s-cf-tw.shopeesz.com/file/7432bfa3713715bc1f88f4025241eb6d"
                    ]
                },
                "weight": 1,
                "dimension": {
                    "package_length": 0,
                    "package_width": 0,
                    "package_height": 0
                },
                "pre_order": {
                    "days_to_ship": 2
                },
                "size_chart": "",
                "condition": "NEW",
                "has_model": true
            },
            {
                "global_item_id": 2700141447,
                "global_item_name": "MY OLD NEW two tier model item 6",
                "description": "MY OLD NEW default no model itemMY OLD NEW default no model itemMY OLD NEW default no model item",
                "global_item_sku": "",
                "global_item_status": 1,
                "create_time": 1605247451,
                "update_time": 1605247451,
                "image": {
                    "image_id_list": [
                        "bf5a022e4624ff6c01ef151001762db7",
                        "1a689fb0124a6d8762761f3ae13815ed",
                        "7432bfa3713715bc1f88f4025241eb6d"
                    ],
                    "image_url_list": [
                        "https://s-cf-tw.shopeesz.com/file/bf5a022e4624ff6c01ef151001762db7",
                        "https://s-cf-tw.shopeesz.com/file/1a689fb0124a6d8762761f3ae13815ed",
                        "https://s-cf-tw.shopeesz.com/file/7432bfa3713715bc1f88f4025241eb6d"
                    ]
                },
                "weight": 1,
                "dimension": {
                    "package_length": 0,
                    "package_width": 0,
                    "package_height": 0
                },
                "pre_order": {
                    "days_to_ship": 2
                },
                "size_chart": "",
                "condition": "NEW",
                "has_model": true
            },
            {
                "global_item_id": 2700141319,
                "global_item_name": "MY OLD NEW one tier model item 1",
                "description": "MY OLD NEW default no model itemMY OLD NEW default no model itemMY OLD NEW default no model item",
                "global_item_sku": "",
                "global_item_status": 1,
                "create_time": 1605247451,
                "update_time": 1605247451,
                "image": {
                    "image_id_list": [
                        "bf5a022e4624ff6c01ef151001762db7",
                        "1a689fb0124a6d8762761f3ae13815ed",
                        "906948af93fcc0b36efa60983c200987"
                    ],
                    "image_url_list": [
                        "https://s-cf-tw.shopeesz.com/file/bf5a022e4624ff6c01ef151001762db7",
                        "https://s-cf-tw.shopeesz.com/file/1a689fb0124a6d8762761f3ae13815ed",
                        "https://s-cf-tw.shopeesz.com/file/906948af93fcc0b36efa60983c200987"
                    ]
                },
                "weight": 1,
                "dimension": {
                    "package_length": 0,
                    "package_width": 0,
                    "package_height": 0
                },
                "pre_order": {
                    "days_to_ship": 2
                },
                "size_chart": "",
                "condition": "NEW",
                "has_model": true
            },
            {
                "global_item_id": 2700141318,
                "global_item_name": "MY OLD NEW two tier model item 7",
                "description": "MY OLD NEW default no model itemMY OLD NEW default no model itemMY OLD NEW default no model item",
                "global_item_sku": "",
                "global_item_status": 1,
                "create_time": 1605247451,
                "update_time": 1605247451,
                "image": {
                    "image_id_list": [
                        "bf5a022e4624ff6c01ef151001762db7",
                        "1a689fb0124a6d8762761f3ae13815ed",
                        "7432bfa3713715bc1f88f4025241eb6d"
                    ],
                    "image_url_list": [
                        "https://s-cf-tw.shopeesz.com/file/bf5a022e4624ff6c01ef151001762db7",
                        "https://s-cf-tw.shopeesz.com/file/1a689fb0124a6d8762761f3ae13815ed",
                        "https://s-cf-tw.shopeesz.com/file/7432bfa3713715bc1f88f4025241eb6d"
                    ]
                },
                "weight": 1,
                "dimension": {
                    "package_length": 0,
                    "package_width": 0,
                    "package_height": 0
                },
                "pre_order": {
                    "days_to_ship": 2
                },
                "size_chart": "",
                "condition": "NEW",
                "has_model": true
            },
            {
                "global_item_id": 2700141317,
                "global_item_name": "MY OLD NEW one tier model item 0",
                "description": "MY OLD NEW default no model itemMY OLD NEW default no model itemMY OLD NEW default no model item",
                "global_item_sku": "",
                "global_item_status": 1,
                "create_time": 1605247451,
                "update_time": 1605247451,
                "image": {
                    "image_id_list": [
                        "bf5a022e4624ff6c01ef151001762db7",
                        "1a689fb0124a6d8762761f3ae13815ed",
                        "906948af93fcc0b36efa60983c200987"
                    ],
                    "image_url_list": [
                        "https://s-cf-tw.shopeesz.com/file/bf5a022e4624ff6c01ef151001762db7",
                        "https://s-cf-tw.shopeesz.com/file/1a689fb0124a6d8762761f3ae13815ed",
                        "https://s-cf-tw.shopeesz.com/file/906948af93fcc0b36efa60983c200987"
                    ]
                },
                "weight": 1,
                "dimension": {
                    "package_length": 0,
                    "package_width": 0,
                    "package_height": 0
                },
                "pre_order": {
                    "days_to_ship": 2
                },
                "size_chart": "",
                "condition": "NEW",
                "has_model": true
            },
            {
                "global_item_id": 2700141316,
                "global_item_name": "MY OLD NEW two tier model item 2",
                "description": "MY OLD NEW default no model itemMY OLD NEW default no model itemMY OLD NEW default no model item",
                "global_item_sku": "",
                "global_item_status": 1,
                "create_time": 1605247451,
                "update_time": 1605247451,
                "image": {
                    "image_id_list": [
                        "bf5a022e4624ff6c01ef151001762db7",
                        "1a689fb0124a6d8762761f3ae13815ed",
                        "7432bfa3713715bc1f88f4025241eb6d"
                    ],
                    "image_url_list": [
                        "https://s-cf-tw.shopeesz.com/file/bf5a022e4624ff6c01ef151001762db7",
                        "https://s-cf-tw.shopeesz.com/file/1a689fb0124a6d8762761f3ae13815ed",
                        "https://s-cf-tw.shopeesz.com/file/7432bfa3713715bc1f88f4025241eb6d"
                    ]
                },
                "weight": 1,
                "dimension": {
                    "package_length": 0,
                    "package_width": 0,
                    "package_height": 0
                },
                "pre_order": {
                    "days_to_ship": 2
                },
                "size_chart": "",
                "condition": "NEW",
                "has_model": true,
                "brand":{
                    "brand_id":123,
                    "original_brand_name":"nike"
                },
                "attribute_list": [
                    {
                        "attribute_id": 4811,
                        "original_attribute_name": "Brand: L2 Default [14644]",
                        "is_mandatory": false,
                        "attribute_value_list":[
                              {
                                  "value_id": 0,
                                  "original_value_name": "",
                                  "value_unit": ""
                              }
                        ]
                    }
                ],
"description_type":"extended",
"description_info":{
                    "extended_description":{
                        "field_list":[
                            {
                                "field_type":"text",
                                "text":"text description 1"
                            },
                            {
                                "field_type":"image",
                                "image_info":{
                                    "image_id":"1e076dff0699d8e778c06dd6c02df1fe",
                                    "image_url":"https://cf.shopee.sg/file/1e076dff0699d8e778c06dd6c02df1fe"
                                }
                            },
                            {
                                "field_type":"image",
                                "image_info":{
                                    "image_id":"c07ac95ba7bb624d731e37fe2f0349de",
                                    "image_url":"https://cf.shopee.sg/file/c07ac95ba7bb624d731e37fe2f0349de"
                                }
                            },
                            {
                                "field_type":"text",
                                "text":"text description 1"
                            }
                        ]
                    }
                }
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/global_product/get_global_item_info?timestamp=timestamp&global_item_id_list=2700141503,2700141501,2700141500,2700141449,2700141448,2700141447,2700141319,2700141318,2700141317&sign=sign&merchant_id=merchant_id&partner_id=partner_id&access_token=access_token")
.asString();
```
