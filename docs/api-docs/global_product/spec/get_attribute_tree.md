# v2.global_product.get_attribute_tree

method: GET  path: /api/v2/global_product/get_attribute_tree

## Request Parameters

- category_id_list (int[]) REQUIRED
  desc: <p>Max count is 20</p>
- language (string) REQUIRED
  sample: "en"
  desc: <p>Language</p><p>Support Lanuage:</p><p>"SG": [ "en", "zh-Hans", "ms" ],&nbsp;</p><p>"MY": [ "en", "zh-Hans", "ms" ],</p><p>"PH": [ "en", "zh-Hans" ]

## Response Parameters

error (string): <p>Error<br /></p>
message (string): <p>Message<br /></p>
warning (string): <p>Warning<br /></p>
request_id (string): <p>Request ID<br /></p>
response (object): <p>Resopnse<br /></p>
  list (object[]): <p>Each result corresponds to one category in category_ids<br /></p>
    attribute_tree (object[]): <p>One category's attribute trees<br /></p>
      attribute_id (int): <p>Attribute ID<br /></p>
      mandatory (boolean): <p>Is mandatory or not<br /></p>
      name (string): <p>Attribute Name<br /></p>
      attribute_value_list (object[]): <p>All available values for this attribute<br /></p>
        value_id (int): <p>Value ID<br /></p>
        name (string): <p>Value name<br /></p>
        value_unit (string): <p>Value unit<br /></p>
        child_attribute_list (object[]): <p>Child attributes for the value of parent attribute<br />The structure content is the same as attribute_tree<br /></p>
        multi_lang (object): <p>Translate results for value name display<br /></p>
          language (string): <p>Language<br /></p>
          value (string): <p>Translate result<br /></p>
      attribute_info (object): <p>Attribute extra info<br /></p>
        input_type (int): <p>SINGLE_DROP_DOWN = 1</p><p>SINGLE_COMBO_BOX = 2</p><p>FREE_TEXT_FILED&nbsp; &nbsp; &nbsp; &nbsp; = 3</p><p>MULTI_DROP
        input_validation_type (int): <p>VALIDATOR_NO_VALIDATE_TYPE =&nbsp; 0</p><p>VALIDATOR_INT_TYPE = 1&nbsp;</p><p>VALIDATOR_STRING_TYPE = 2</p><p>VALIDAT
        format_type (int): <p>FORMAT_NORMAL = 1</p><p>FORMAT_QUANTITATIVE_WITH_UNIT = 2<br /></p>
        date_format_type (int): <p>YEAR_MONTH_DATE = 0 (DD/MM/YYYY)</p><p>YEAR_MONTH = 1 (MM/YYYY)<br /></p>
        attribute_unit_list (string[]): <p>Attribute's available units list<br /></p>
        mandatory_region (string[]): <p>Attribute is mandatory for these regions</p>
        max_value_count (int): <p>Max selected value count<br /></p>
        introduction (string): <p>introduction of special attribute<br /></p>
        is_oem (boolean): 
        support_search_value (boolean): <p>Indicates whether this attribute has searchable values.</p><p>If yes, please call v2.global_product.search_global_att
      multi_lang (object[]): <p>Translate result for attribute name display<br /></p>
        language (string): <p>Language<br /></p>
        value (string): <p>Translate result<br /></p>
    category_id (int): <p>Category ID<br /></p>
    warning (string): <p>Warning msg</p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "-",
	"response": {
		"list": [
			{
				"attribute_tree": [
					{
						"attribute_id": 0,
						"mandatory": true,
						"name": "-",
						"attribute_value_list": [
							{
								"value_id": 0,
								"name": "-",
								"value_unit": "-",
								"child_attribute_list": [
									{}
								],
								"multi_lang": {
									"language": "-",
									"value": "-"
								}
							}
						],
						"attribute_info": {
							"input_type": 0,
							"input_validation_type": 0,
							"format_type": 0,
							"date_format_type": 0,
							"attribute_unit_list": [
								"-"
							],
							"mandatory_region": [
								"-"
							],
							"max_value_count": 0
						},
						"multi_lang": [
							{
								"language": "-",
								"value": "-"
							}
						]
					}
				],
				"category_id": 0
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://open.admin.uat.shopee.io/api/v2/global_product/get_mtsku_attribute_tree?access_token=access_token&category_ids=1234,5678&language=en&merchant_id=merchant_id&partner_id=partner_id&sign=sign&timestamp=timestamp")
.asString();
```
