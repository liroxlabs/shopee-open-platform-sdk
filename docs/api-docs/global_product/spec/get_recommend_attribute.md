# v2.global_product.get_recommend_attribute

method: GET  path: /api/v2/global_product/get_recommend_attribute

## Request Parameters

- global_item_name (string) REQUIRED
  sample: iphone6s
  desc: Name of item.
- category_id (int) REQUIRED
  sample: 1065001
  desc: ID of category.
- cover_image_id (string) REQUIRED
  sample: 30aa47695d1afb99e296956699f67be6
  desc: ID of image.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  attribute_list (object[]): Attribute info list.
    attribute_id (int): ID of attribute.
    attribute_value_list (object[]): Value list of this attribute.
      value_id (int): ID of attribute value.

## Response Sample

```json
{
	"error": "",
	"message": "",
	"warning": "",
	"request_id": "aaaaaaa",
	"response": {
		"attribute_list": [{
			"attribute_id": 123,
			"attribute_value_list": [{
				"value_id": 1234
			}]

		}]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/global_product/get_recommend_attribute?access_token=access_token&category_id=1065001&cover_image_id=30aa47695d1afb99e296956699f67be6&global_item_name=iphone6s&merchant_id=merchant_id&partner_id=partner_id&sign=sign&timestamp=timestamp")
.asString();
```
