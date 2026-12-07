# v2.product.get_item_limit

method: GET  path: /api/v2/product/get_item_limit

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
  wholesale_price_threshold_percentage (object): 
    min_limit (int64): Item wholesale price percentage of original price min limit.
    max_limit (int64): Item wholesale price percentage of original price min limit.
  stock_limit (object): 
    min_limit (int64): Item stock min limit.
    max_limit (int64): Item stock max limit.
  item_name_length_limit (object): 
    min_limit (int64): Item name length min limit.
    max_limit (int64): Item name length max limit.
  item_image_count_limit (object): 
    min_limit (int64): Item image count min limit.
    max_limit (int64): Item image count max limit.
  item_description_length_limit (object): 
    min_limit (int64): Item description length min limit.
    max_limit (int64): Item description length max limit.
  tier_variation_name_length_limit (object): 
    min_limit (int64): Item tier variation name length min limit.
    max_limit (int64): Item tier variation name length max limit.
  tier_variation_option_length_limit (object): 
    min_limit (int64): Item tier variation option length min limit.
    max_limit (int64): Item tier variation option length max limit.
  item_count_limit (object): 
    max_limit (int64): Item count max limit.
  extended_description_limit (object): 
    description_text_length_min (int): length min limit for item extended description text part
    description_text_length_max (int): length max limit for item extended description text part
    description_image_num_min (int): length min limit for item extended description image num
    description_image_num_max (int): length max limit for item extended description image num
    description_image_width_min (int): length min limit for item extended description image width
    description_image_height_min (int): length min limit for item extended description image hight
    description_image_aspect_ratio_min (float): length min limit for item extended description image aspect  (image width / image hight )
    description_image_aspect_ratio_max (float): length max limit for item extended description image aspect (image width / image hight )
  dts_limit (object): 
    days_to_ship_limit (object): <p>Pre order limits for the category</p>
      min_limit (int): 
      max_limit (int): 
    non_pre_order_days_to_ship (int): 
  weight_limit (object): 
    weight_mandatory (boolean): <p>weight is mandatory or not</p>
  dimension_limit (object): 
    dimension_mandatory (boolean): <p>dimension is mandatory or not for the category</p>
  size_chart_limit (object): 
    size_chart_mandatory (boolean): 
    support_image_size_chart (boolean): 
    support_template_size_chart (boolean): 
gtin_limit (object): 
  gtin_validation_rule (string): <p>Indicate gtin_code validation logic in&nbsp;</p><p>v2.product.add_item</p><p>v2.product.update_item<br />v2.product.i

## Response Sample

```json
(none)
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("/api/v2/product/get_item_limit")
.asString();
```
