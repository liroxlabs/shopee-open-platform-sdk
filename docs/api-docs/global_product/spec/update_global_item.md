# v2.global_product.update_global_item

method: POST  path: /api/v2/global_product/update_global_item

## Request Parameters

- global_item_id (int64) REQUIRED
  sample: 100369
  desc: Id of global item.
- category_id (int32) REQUIRED
  sample: 7535
  desc: Category id of global item.
- global_item_name (string) REQUIRED
  sample: item name
  desc: Name of global item.
- description (string) REQUIRED
  sample: item description
  desc: Description of global item.
- global_item_sku (string) REQUIRED
  sample: item sku
  desc: Sku of global item.
- weight (float) REQUIRED
  sample: 100.5
  desc: <p>The weight of this global item, the unit is KG.</p><p>Updating the weight of this&nbsp;global item will overwrite the weight of all global models u
- dimension (object) REQUIRED
  desc: <p>The dimension of this global item.</p><p>Updating the dimension of this global item will overwrite the dimension of all global models under this gl
    - package_length (int32) REQUIRED
      sample: 11
      desc: <p>The length of package for this global item, the unit is CM.</p>
    - package_width (int32) REQUIRED
      sample: 11
      desc: <p>The width of package for this global item, the unit is CM.</p>
    - package_height (int32) REQUIRED
      sample: 11
      desc: <p>The height of package for this global item, the unit is CM.</p>
- pre_order (object) REQUIRED
  desc: <p>Preorder information of global item.</p><p><br /></p><p>Updating the DTS of global item will overwrite the DTS of all global models under the globa
    - days_to_ship (int32) REQUIRED
      sample: 3
      desc: Days to ship.
- condition (string) REQUIRED
  sample: NEW
  desc: Condition of global item, "NEW" or "USED" is available.
- image (object) REQUIRED
  desc: Image information of global item.
    - image_id_list (string[]) REQUIRED
      sample:  ["c54265d475b85e00ffb2404585e32b6f",             "6fb33d484f232510b5f9b169f2758322"]
      desc: Image id list of global item.
- video_upload_id (string[]) REQUIRED
  sample: ["591ab15ea954b9879374765854595600"]
  desc: Video upload id of global item.
- brand (object) REQUIRED
    - brand_id (int32) REQUIRED
      sample: 1078
      desc: Id of brand.
- attribute_list (object[]) REQUIRED
  desc: Item attributes.
    - attribute_id (int32) REQUIRED
      sample: 1007105
      desc: ID of attribute.
    - attribute_value_list (object[]) REQUIRED
        - value_id (int32) REQUIRED
          sample: 38173
          desc: ID of attribute value. In the following cases, the value id needs to be uploaded as 0, and original_value_name is mandatory, needs to be filled in cus
        - original_value_name (string) REQUIRED
          sample: Red
          desc: Name of attribute value. original_value_name from global_product.get_attributes api. If value id=0, this field is required. If AttributeType is DATE_T
        - value_unit (string) REQUIRED
          sample: Kg
          desc: Unit of attribute value.(quantitative attribute only)
- description_info (object) REQUIRED
  desc: New description field. New description field. Only whitelist sellers can use it. If you use the field, please upload the description_type=extended oth
    - extended_description (object) REQUIRED
      desc: If description_type is extended , Description information should be set by this field.
        - field_list (object[]) REQUIRED
          desc: Field of extended description.
            - field_type (string) REQUIRED
              desc: Type of extended description field ：values: See Data Definition- description_field_type (text , image).
            - text (string) REQUIRED
              desc: If field_type is text, text information will be set by this field.
            - image_info (object) REQUIRED
              desc: If field_type is image, image url will be set by this field.
                - image_id (string) REQUIRED
                  desc: Image id.
- description_type (string) REQUIRED
  desc: Values: See Data Definition- description_type (normal , extended). If you want to use extended_description or change description type ,this field must
- size_chart_info (object) REQUIRED
    - size_chart (string) REQUIRED
      desc: <p>ID of size chart image. If you want to remove the image size chart of the item, please pass the "size_chart" empty.&nbsp;</p><p>You only need to fi
    - size_chart_id (int64) REQUIRED
      desc: <p>ID of template size chart. If you want to remove the template size chart of the item, please pass the "size_chart_id" as 0.&nbsp;</p><p>You only ne

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  global_item_id (int64): Id of updated global item.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "98eae35efff24dd0974c21a847127184",
    "response": {
        "global_item_id": 2800146127
    }
}
```
