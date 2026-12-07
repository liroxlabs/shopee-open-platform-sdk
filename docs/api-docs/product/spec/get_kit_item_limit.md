# v2.product.get_kit_item_limit

method: GET  path: /api/v2/product/get_kit_item_limit

## Request Parameters

- category_id (int64) REQUIRED
  sample: 400055
  desc: <p>Shopee's unique identifier for a category.<br /></p>

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  price_limit (object): 
    min_limit (float): Item price max limit.
    max_limit (float): Item price min limit.
  item_name_length_limit (object): 
    min_limit (int64): Item name length min limit.
    max_limit (int64): Item name length max limit.
  item_image_count_limit (object): 
    min_limit (int64): Item image count min limit.
    max_limit (int64): Item image count max limit.
  description_limit (object): 
    description_length_min (int64): <p>Item description length min limit.<br /></p>
    description_length_max (int64): <p>length max limit for item extended description text part.<br /></p>
    description_text_length_min (int64): <p>length min limit for item extended description text part, when one of the minimum limits for image and text is reache
    description_text_length_max (int64): length max limit for item extended description text part
    description_image_num_min (int64): <p>length min limit for item extended description image num, when one of the minimum limits for image and text is reache
    description_image_num_max (int64): <p>length max limit for item extended description image num.</p>
    description_image_width_min (int64): <p>length min limit for item extended description image width.</p>
    description_image_height_min (int64): <p>length min limit for item extended description image hight.</p>
    description_image_aspect_ratio_min (float): <p>length min limit for item extended description image aspect ( aspect_ratio= image width / image hight ).</p>
    description_image_aspect_ratio_max (float): <p>length max limit for item extended description image aspect ( aspect_ratio= image width / image hight ).</p>
  tier_variation_name_length_limit (object): 
    min_limit (int32): <p>Item tier variation name length min limit.<br /></p>
    max_limit (int32): <p>Item tier variation name length max limit.<br /></p>
  tier_variation_option_length_limit (object): 
    min_limit (int32): <p>Item tier variation option length min limit.<br /></p>
    max_limit (int32): <p>Item tier variation option length max limit.<br /></p>
  weight_limit (object): 
    weight_mandatory (boolean): <p>Whether weight is mandatory or not for the category.</p>
  dimension_limit (object): 
    dimension_mandatory (boolean): <p>Whether dimension is mandatory or not for the category.</p>
  dts_limit (object): 
    non_pre_order_days_to_ship (int32): <p>Days to ship for non pre-order products.<br /></p>
    support_pre_order (boolean): <p>Whether support pre_order for the category.<br /></p>
    days_to_ship_limit (object): <p>Days to ship for pre-order products.<br /></p>
      min_limit (int32): <p>Min limit of days to ship for pre-order products.<br /></p>
      max_limit (int32): <p>Max limit of days to ship for pre-order products.<br /></p>
  component_count_limit_of_single_model (object): 
    min_limit (int32): <p>Item count min limit that&nbsp;each kit variations support.</p>
    max_limit (int32): <p>Item count max limit that&nbsp;each kit variations support.<br /></p>

## Response Sample

```json
{
	"error": "-",
	"message": "success",
	"warning": "-",
	"request_id": "28ad0434c6954963a2a6d6ed7195554d",
	"response": {
		"price_limit": {
			"min_limit": 5.5,
			"max_limit": 10000000
		},
		"item_name_length_limit": {
			"min_limit": 5,
			"max_limit": 99
		},
		"item_image_count_limit": {
			"min_limit": 1,
			"max_limit": 10
		},
		"description_limit": {
			"description_length_min": 10,
			"description_length_max": 499,
			"description_text_length_min": 10,
			"description_text_length_max": 499,
			"description_image_num_min": 1,
			"description_image_num_max": 5,
			"description_image_width_min": 1,
			"description_image_height_min": 1,
			"description_image_aspect_ratio_min": 0.5,
			"description_image_aspect_ratio_max": 32
		},
		"tier_variation_name_length_limit": {
			"min_limit": 1,
			"max_limit": 50
		},
		"tier_variation_option_length_limit": {
			"min_limit": 1,
			"max_limit": 50
		},
		"weight_limit": {
			"weight_mandatory": true
		},
		"dimension_limit": {
			"dimension_mandatory": true
		},
		"dts_limit": {
			"non_pre_order_days_to_ship": 2,
			"support_pre_order": true,
			"days_to_ship_limit": {
				"min_limit": 3,
				"max_limit": 30
			}
		},
		"component_count_limit_of_single_model": {
			"min_limit": 2,
			"max_limit": 10
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_kit_item_limit?access_token=access_token&category_id=400055&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
