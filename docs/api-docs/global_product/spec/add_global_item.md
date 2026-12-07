# v2.global_product.add_global_item

method: POST  path: /api/v2/global_product/add_global_item

## Request Parameters

- category_id (int64) REQUIRED
  sample: 14695
  desc: Category id of global item.
- global_item_name (string) REQUIRED
  sample: item name sample
  desc: Name of global item.
- description (string) REQUIRED
  sample: item description sample
  desc: Description of global item.
- global_item_sku (string) REQUIRED
  sample: item sku sample
  desc: Sku of global item.
- image (object) REQUIRED
  desc: Image information of global item.
    - image_id_list (string[]) REQUIRED
      sample: ["c54265d475b85e00ffb2404585e32b6f", "6fb33d484f232510b5f9b169f2758322"]
      desc: Image id list of global item.
- original_price (float) REQUIRED
  sample: 95.5
  desc: Original price of global item.
- normal_stock (int64) REQUIRED
  sample: 100
  desc: Normal stock of global item.
- weight (float) REQUIRED
  sample: 100.5
  desc: Weight of global item.
- dimension (object) REQUIRED
  desc: Dimension information of global item.
    - package_length (int64) REQUIRED
      sample: 11
      desc: Package length of global item.
    - package_width (int64) REQUIRED
      sample: 11
      desc: Package width of global item.
    - package_height (int64) REQUIRED
      sample: 11
      desc: Package height of global item.
- pre_order (object) REQUIRED
  desc: Preorder information of global item.
    - days_to_ship (int64) REQUIRED
      sample: 3
      desc: Days to ship.
- condition (string) REQUIRED
  sample: NEW
  desc: <p>Condition of global item, USED、Used and used will be mapped to Used; NEW、New and new will be mapped to New.</p>
- video_upload_id (string[]) REQUIRED
  sample: ["00a2258551b5a2f0a7c283f877330f93"]
  desc: Video upload id of global item. Only accept one video_upload_id at most.
- brand (object) REQUIRED
    - brand_id (int64) REQUIRED
      sample: 1078
      desc: Id of brand.
    - original_brand_name (string) REQUIRED
      sample: Nike
      desc: Original name of brand.
- attribute_list (object[]) REQUIRED
  desc: Item attributes.
    - attribute_id (int64) REQUIRED
      sample: 1007105
      desc: ID of attribute.
    - attribute_value_list (object[]) REQUIRED
        - value_id (int64) REQUIRED
          sample: 38173
          desc: ID of attribute value. In the following cases, the value id needs to be uploaded as 0, and original_value_name is mandatory, needs to be filled in cus
        - original_value_name (string) REQUIRED
          sample: Red
          desc: Name of attribute value. original_value_name from global_product.get_attributes api. If value id=0, this field is required. If AttributeType is DATE_T
        - value_unit (string) REQUIRED
          sample: kg
          desc: Unit of attribute value.(quantitative attribute only)
- description_info (object) REQUIRED
  desc: New description field. New description field. Only whitelist sellers can use it. If you use the field, please upload the description_type=extended oth
    - extended_description (object) REQUIRED
      desc: If description_type is extended , Description information should be set by this field.
        - field_list (object[]) REQUIRED
          desc: Field of extended description.
            - field_type (string) REQUIRED
              desc: type of extended description field ：values: See Data Definition- description_field_type (text , image).
            - text (string) REQUIRED
              desc: If field_type is text， text information will be set by this field.
            - image_info (object) REQUIRED
              desc: If field_type is image，image url will be set by this field.
                - image_id (string) REQUIRED
                  desc: Image id.
- description_type (string) REQUIRED
  desc: Values: See Data Definition- description_type (normal , extended). If you want to use extended_description, this field must be inputed
- seller_stock (object[]) REQUIRED
  desc: <p>seller_stock&nbsp;of global item.<br /></p>
    - location_id (string) REQUIRED
      sample: CNZ
      desc: <p>location_id of stock<br /></p>
    - stock (int32) REQUIRED
      sample: 100
      desc: <p>stock&nbsp;</p>
- ds_cat_rcmd_id (string) REQUIRED
  desc: <p>category recommendation service id<br /></p>
- size_chart_info (object) REQUIRED
    - size_chart (string) REQUIRED
      desc: <p>ID of size chart image. If you want to remove the image size chart of the item, please pass the "size_chart" empty.&nbsp;</p><p><br /></p><p>You on
    - size_chart_id (int64) REQUIRED
      desc: <p>ID of template size chart. If you want to remove the template size chart of the item, please pass the "size_chart_id" as 0.&nbsp;</p><p><br /></p><

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  global_item_id (int64): Id of added global item.

## Response Sample

```json
(none)
```
