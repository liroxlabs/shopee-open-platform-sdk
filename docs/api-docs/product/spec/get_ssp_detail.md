# v2.product.get_ssp_detail

method: GET  path: /api/v2/product/get_ssp_detail

## Request Parameters

- ssp_id (int64) REQUIRED
  sample: 22865
  desc: <p>The ID of the Standardized Shop Product (SSP).</p>
- cssp_id (int64) REQUIRED
  sample: 400012701718692
  desc: <p>The ID of the country-specific Standardized Shop Product (CSSP).</p>

## Response Parameters

error (string): <p>The error code. Empty when the request succeeds.</p>
message (string): <p>Error details. Empty when no error occurs.</p>
warning (string): <p>Warning details. Empty when no warning occurs.</p>
request_id (string): <p>The request identifier used for troubleshooting.</p>
response (object): <p>The response data.</p>
  ssp_info (object): <p>The requested SSP details.</p>
    ssp_id (int64): <p>The ID of the Standardized Shop Product (SSP).</p>
    title (string): <p>The display title of the SSP.</p>
    images (string[]): <p>Image identifiers associated with the SSP or CSSP.</p>
    category_path (object[]): <p>The category hierarchy of the SSP.</p>
      category_id (int64): <p>The category ID.</p>
      category_name (string): <p>The category name.</p>
      display_name (string): <p>The localized display name.</p>
    description (string): <p>The SSP description.</p>
    attributes (object[]): <p>The attributes associated with the SSP or CSSP.</p>
      attr_id (int32): <p>The attribute ID.</p>
      attr_name (string): <p>The attribute name.</p>
      attr_display_name (string): <p>The localized attribute name.</p>
      attr_val_info (object[]): <p>The values of the attribute.</p>
        attr_val_id (int64): <p>The attribute value ID.</p>
        attr_val (string): <p>The attribute value.</p>
        attr_val_display_name (string): <p>The localized attribute value.</p>
        custom_value (string): <p>A custom attribute value when applicable.</p>
      input_type (int32): <p>The input type of the attribute.</p>
      input_validator (int32): <p>The validator type of the attribute.</p>
      format_type (int32): <p>The format type of the attribute.</p>
      datetime_format (int32): <p>The date-time format when the attribute is a date or time.</p>
    brand (object): <p>The SSP brand information.</p>
      brand_id (int64): <p>The brand ID.</p>
      display_name (string): <p>The localized display name.</p>
    tier_variation (object[]): <p>The tier variation definitions.</p>
      name (string): <p>The tier variation name.</p>
      options (string[]): <p>The available tier variation options.</p>
      images (string[]): <p>Image identifiers associated with the SSP or CSSP.</p>
    cssps (object[]): <p>The country-specific products under the SSP.</p>
      ssp_id (int64): <p>The ID of the Standardized Shop Product (SSP).</p>
      cssp_id (int64): <p>The ID of the country-specific Standardized Shop Product (CSSP).</p>
      title (string): <p>The display title of the CSSP.</p>
      images (string[]): <p>Image identifiers associated with the SSP or CSSP.</p>
      tier_indices (int32[]): <p>The tier option indices identifying the CSSP variation.</p>
      desc (string): <p>The CSSP description.</p>
      brand_id (int64): <p>The brand ID.</p>
      attributes (object[]): <p>The attributes associated with the SSP or CSSP.</p>
        attr_id (int32): <p>The attribute ID.</p>
        attr_name (string): <p>The attribute name.</p>
        attr_display_name (string): <p>The localized attribute name.</p>
        attr_val_info (object[]): <p>The values of the attribute.</p>
          attr_val_id (int64): <p>The attribute value ID.</p>
          attr_val (string): <p>The attribute value.</p>
          attr_val_display_name (string): <p>The localized attribute value.</p>
          custom_value (string): <p>A custom attribute value when applicable.</p>
        input_type (int32): <p>The input type of the attribute.</p>
        input_validator (int32): <p>The validator type of the attribute.</p>
        format_type (int32): <p>The format type of the attribute.</p>
        datetime_format (int32): <p>The date-time format when the attribute is a date or time.</p>
      tier_variation (object[]): <p>The tier variation definitions.</p>
        name (string): <p>The tier variation name.</p>
        options (string[]): <p>The available tier variation options.</p>
        images (string[]): <p>Image identifiers associated with the SSP or CSSP.</p>
      brand_name (string): <p>The brand name.</p>
    profile_type (int32): <p>The SSP profile type.</p>

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"warning": "-",
	"request_id": "98eae35efff24dd0974c21a847127184",
	"response": {
		"ssp_info": {
			"ssp_id": 1000000000,
			"title": "wireless headphones",
			"images": [
				"sg-11134201-example"
			],
			"category_path": [
				{
					"category_id": 100001,
					"category_name": "Audio",
					"display_name": "Audio"
				}
			],
			"description": "Standardized product description",
			"attributes": [
				{
					"attr_id": 10001,
					"attr_name": "Color",
					"attr_display_name": "Color",
					"attr_val_info": [
						{
							"attr_val_id": 10002,
							"attr_val": "Black",
							"attr_val_display_name": "Black",
							"custom_value": "-"
						}
					],
					"input_type": 0,
					"input_validator": 0,
					"format_type": 0,
					"datetime_format": 0
				}
			],
			"brand": {
				"brand_id": 10001,
				"display_name": "Audio"
			},
			"tier_variation": [
				{
					"name": "Color",
					"options": [
						"Black"
					],
					"images": [
						"sg-11134201-example"
					]
				}
			],
			"cssps": [
				{
					"ssp_id": 1000000000,
					"cssp_id": 1000000000,
					"title": "wireless headphones",
					"images": [
						"sg-11134201-example"
					],
					"tier_indices": [
						0
					],
					"desc": "Country-specific product description",
					"brand_id": 10001,
					"attributes": [
						{
							"attr_id": 10001,
							"attr_name": "Color",
							"attr_display_name": "Color",
							"attr_val_info": [
								{
									"attr_val_id": 10002,
									"attr_val": "Black",
									"attr_val_display_name": "Black",
									"custom_value": "-"
								}
							],
							"input_type": 0,
							"input_validator": 0,
							"format_type": 0,
							"datetime_format": 0
						}
					],
					"tier_variation": [
						{
							"name": "Color",
							"options": [
								"Black"
							],
							"images": [
								"sg-11134201-example"
							]
						}
					],
					"brand_name": "Example Brand"
				}
			],
			"profile_type": 0
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_ssp_detail?access_token=access_token&cssp_id=400012701718692&partner_id=partner_id&shop_id=shop_id&sign=sign&ssp_id=22865&timestamp=timestamp")
.asString();
```
