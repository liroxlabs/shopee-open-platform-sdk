# v2.product.get_product_certification_rule

method: POST  path: /api/v2/product/get_product_certification_rule

## Request Parameters

- attribute_list (object[]) REQUIRED
  desc: Item attributes.
    - attribute_id (int64) REQUIRED
      sample: 5357
      desc: ID of attribute.
    - attribute_value_list (object[]) REQUIRED
        - value_id (int64) REQUIRED
          sample: 38173
          desc: ID of attribute value. In the following cases, the value id needs to be uploaded as 0, and original_value_name is mandatory, needs to be filled in cus
        - original_value_name (string) REQUIRED
          sample: Red
          desc: Value name. original_value_name from produc.get_attributes api. If value id=0, this field is required. If AttributeType is DATE_TYPE or TIMESTAMP_TYPE
        - value_unit (string) REQUIRED
          sample: kg
          desc: Unit of attribute value (quantitative attribute only).
- category_id (int64) REQUIRED
  desc: ID of category.

## Response Parameters

message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Indicate waring details if hit waring. Empty if no waring happened.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  certification_rule_list (object[]): New description field. Only whitelist sellers can use it. If you use the field, please upload the description_type=exten
    certification_type (int64): <p>type of certification; always=1</p>
    is_mandatory (boolean): <p>if this type of certification is mandatory for product</p>
    permit_id (int32): 
    name (string): <p>Permit Type Name</p>
error (string): Indicate error type if hit error. Empty if no error happened.

## Response Sample

```json
{
	"message": "-",
	"warning": "-",
	"request_id": "326527603d034fd1b2dd6a74d70ade54",
	"response": {
		"certification_rule_list": [
			{
				"certification_type": 3,
				"is_mandatory": true
			}
		]
	},
	"error": "-"
}
```
