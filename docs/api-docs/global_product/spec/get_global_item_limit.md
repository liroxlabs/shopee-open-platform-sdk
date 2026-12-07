# v2.global_product.get_global_item_limit

method: GET  path: /api/v2/global_product/get_global_item_limit

## Request Parameters

- category_id (int64) REQUIRED

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning massage.
request_id (string): The identifier of the API request for error tracking.
response (object): 
  price_limit (object): 
    min_limit (float): Global item price min limit.
    max_limit (float): Global item price max limit.
  stock_limit (object): 
    min_limit (int64): Global item stock min limit.
    max_limit (int64): Global item stock max limit.
  global_item_name_length_limit (object): 
    min_limit (int64): Global item name length min limit.
    max_limit (int64): Global item name length max limit.
  global_item_image_count_limit (object): 
    min_limit (int64): Global item image count min limit.
    max_limit (int64): Global item image count max limit.
  global_item_description_length_limit (object): 
    min_limit (int64): Global item description length min limit.
    max_limit (int64): Global item description length max limit.
  tier_variation_name_length_limit (object): 
    min_limit (int64): Global item tier variation name length min limit.
    max_limit (int64): Global item tier variation name length max limit.
  tier_variation_option_length_limit (object): 
    min_limit (int64): Global item tier variation option length min limit.
    max_limit (int64): Global item tier variation option length max limit.
  text_length_multiplier (float): Length ratio of Chinese characters to English characters in parameter verification. len(text)=len(Chinese characters)*te
  extended_description_limit (object): 
    description_text_length_min (int): length min limit for item extended description text part
    description_text_length_max (int): length max limit for item extended description text part
    description_image_num_min (int): length min limit for item extended description image num
    description_image_num_max (int): length max limit for item extended description image num
    description_image_width_min (int): length min limit for item extended description image width
    description_image_height_min (int): length min limit for item extended description image hight
    description_image_aspect_ratio_min (float): length min limit for item extended description image aspect (image width / image hight )
    description_image_aspect_ratio_max (float): length max limit for item extended description image aspect (image width / image hight )
  dts_limit (object): 
    days_to_ship_range_list (object[]): <p>Allowed limit scope for Pre order</p>
      min_limit (int64): 
      max_limit (int64): 
  weight_limit (object): 
    weight_mandatory (boolean): <p>weight is mandatory or not<br /></p>
  dimension_limit (object): 
    dimension_mandatory (boolean): <p>dimension is mandatory or not for the category<br /></p>
size_chart_limit (object): 
  size_chart_mandatory (boolean): 
  support_image_size_chart (boolean): 
  support_template_size_chart (boolean): 

## Response Sample

```json
(none)
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("/api/v2/global_product/get_global_item_limit")
.asString();
```
