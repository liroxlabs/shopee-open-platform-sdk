# v2.global_product.create_publish_task

method: POST  path: /api/v2/global_product/create_publish_task

## Request Parameters

- global_item_id (int64) REQUIRED
  sample: 3500140268
  desc: Id of global item.
- shop_id (int32) REQUIRED
  sample: 600620392
  desc: Id of shop to publish to.
- shop_region (string) REQUIRED
  sample: TW
  desc: Region of shop.
- item (object) REQUIRED
  desc: Item information.
    - item_name (string) REQUIRED
      sample: item name
      desc: <p>Name of item.&nbsp;If you upload this field, we will take your value, so you should pass the value in the local language, if you don't upload this 
    - description (string) REQUIRED
      sample: item description
      desc: <p>Description of item.&nbsp;If you upload this field, we will take your value, so you should pass the value in the local language, if you don't uploa
    - item_status (string) REQUIRED
      sample: NORMAL
      desc: Status of item.
    - original_price (float) REQUIRED
      sample: 100.5
      desc: <p>Original price of item.</p><p><b><font color="#c24f4a">For&nbsp;SG/MY/BR/MX/PL/ES/AR seller:</font></b>&nbsp;Sellers can set the price with two dec
    - image (object) REQUIRED
      desc: Image information of item.
        - image_id_list (string[]) REQUIRED
          sample: ["c54265d475b85e00ffb2404585e32b6f"]
          desc: Image id list of item.
    - model (object[]) REQUIRED
      desc: Model information of item.
        - tier_index (int32[]) REQUIRED
          sample: [0, 0]
          desc: Tier index of model.
        - original_price (float) REQUIRED
          sample: 100.5
          desc: <p>Original price of model.&nbsp;If you upload this field, we will take your value, so you should pass the value in local currency, if you don't uploa
        - model_status (string) REQUIRED
          sample: NORMAL
          desc: <p>can be&nbsp;"NORMAL" or "UNAVAILABLE". Normal models can be sold on the buyer's side, and UNAVAILABLE models cannot be sold on the buyer's side. If
    - size_chart (string) REQUIRED
      sample: 591ab15ea954b9879374765854595600
      desc: <p>Size chart of item. Only support image_id for now</p>
    - logistic (object[]) REQUIRED
      desc: Logistic information of item.
        - logistic_id (int32) REQUIRED
          sample: 1001
          desc: Logistic id.
        - enabled (boolean) REQUIRED
          sample: true
          desc: If this logistic channel is enabled.
        - shipping_fee (float) REQUIRED
          sample: 10.5
          desc: Shipping fee.
        - size_id (int32) REQUIRED
          sample: 10
          desc: Size id.
        - is_free (boolean) REQUIRED
          sample: false
          desc: If this logistic channel is free.
    - pre_order (object) REQUIRED
      desc: Preorder information of item.
        - is_pre_order (boolean) REQUIRED
          sample: true
          desc: If this item is preorder.
        - days_to_ship (int32) REQUIRED
          sample: 3
          desc: Days to ship, it's mandatory if is_pre_order is true.
    - description_info (object) REQUIRED
      desc: <p>New description field. Only whitelist sellers can use it. If you use the field, please upload the description_type=extended otherwise api will retu
        - extended_description (object) REQUIRED
          desc: If description_type is extended , Description information should be set by this field.
            - field_list (object[]) REQUIRED
              desc: Field of extended description.
                - field_type (string) REQUIRED
                  desc: Type of extended description field ：values: See Data Definition- description_field_type (text , image).
                - text (string) REQUIRED
                  desc: If field_type is text， text information will be set by this field.
                - image_info (object) REQUIRED
                  desc: If field_type is image，image url will be set by this field.
                    - image_id (string) REQUIRED
                      desc: Image id.
    - standardise_tier_variation (object[]) REQUIRED
        - variation_id (int) REQUIRED
        - variation_name (string) REQUIRED
        - variation_group_id (int) REQUIRED
        - variation_option_list (object[]) REQUIRED
            - variation_option_id (int) REQUIRED
            - variation_option_name (string) REQUIRED
            - image_id (string) REQUIRED

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier of the API request for error tracking.
response (object): 
  publish_task_id (int64): The id of publish task.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "369c79e9a42147f6912e2bf21c96ba23",
    "response": {
        "publish_task_id": 202011300000012008
    }
}
```
