# v2.product.get_weight_recommendation

method: POST  path: /api/v2/product/get_weight_recommendation

## Request Parameters

- item_name (string) REQUIRED
  sample: paper
  desc: <p>Name of the item in local language.<br /></p>
- cover_image_id (string) REQUIRED
  sample: e9a76cf159c3e7f12510a7017e120467
  desc: <p>Image id of first product image.&nbsp;<br /></p>
- category_id (int) REQUIRED
  sample: 100061
  desc: <p>Shopee's unique identifier for a category.<br /></p>
- attribute_list (object[]) REQUIRED
    - attribute_id (int) REQUIRED
      sample: 100019
      desc: <p>The Identify of each attribute.<br /></p>
    - attribute_value_list (object[]) REQUIRED
        - value_id (int) REQUIRED
          sample: 1009
          desc: <p>Unique identifier for value of this item attribute.<br /></p>
        - original_value_name (string) REQUIRED
          sample: value
          desc: <p>Value name of this item attribute.<br /></p>
        - value_unit (string) REQUIRED
          sample: kg
          desc: <p>Value unit of this item attribute.<br /></p>
- brand_id (int) REQUIRED
  sample: 100021
  desc: <p>Id of brand.<br /></p>
- description_type (string) REQUIRED
  sample: extended
  desc: <p>Type of description, values: See Data Definition- description_type (normal , extended).<br /></p>
- description (string) REQUIRED
  desc: <p>If description_type is normal , Description information should be set by this field.<br /></p>
- description_info (object) REQUIRED
  desc: <p>New description field. Only whitelist sellers can use it. If you use the field, please upload the description_type=extended.<br /></p>
    - extended_description (object) REQUIRED
      desc: <p>If description_type is extended , Description information should be set by this field.<br /></p>
        - field_list (object[]) REQUIRED
          desc: <p>Field of extended description.<br /></p>
            - field_type (string) REQUIRED
              sample: text
              desc: <p>Type of extended description field, values: See Data Definition- description_field_type (text , image).<br /></p>
            - text (string) REQUIRED
              sample: desc text
              desc: <p>If field_type is text, text information will be set by this field.<br /></p>
            - image_info (object) REQUIRED
              desc: <p>If field_type is image, image information will be set by this field.<br /></p>
                - image_id (string) REQUIRED
                  sample: 564d29618a333337fa1798f20476c4f5
                  desc: <p>Image id.<br /></p>

## Response Parameters

message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking<br /></p>
response (object): 
  normal_weight_range (float[]): <p>Recommended weight range, in kg. If there are no recommended results, return empty.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>

## Response Sample

```json
{
	"message": "",
	"warning": "",
	"request_id": "41b0c8c1c414ed0624bf1c9ebdb21d20",
	"response": {
		"normal_weight_range": [
			0.1,0.5
		]
	},
	"error": ""
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://open.admin.uat.shopee.io/api/v2/product/get_weight_recommendation?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"attribute_list\": [
      {
         \"attribute_id\": 0,
         \"attribute_value_list\": [
            {
               \"original_value_name\": \"-\",
               \"value_id\": 0,
               \"value_unit\": \"-\"
            }
         ]
      }
   ],
   \"brand_id\": 0,
   \"category_id\": 0,
   \"cover_image_id\": \"xaszciahddms\",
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
   \"item_name\": \"paper\"
}")
.asString();
```
