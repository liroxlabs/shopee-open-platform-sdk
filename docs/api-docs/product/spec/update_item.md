# v2.product.update_item

method: POST  path: /api/v2/product/update_item

## Request Parameters

- description (string) REQUIRED
  sample: Hello product product WlQPdMV4SlVoG7QD1v0fEecNoCVEBNx6
  desc: Description of item.
- weight (float) REQUIRED
  sample: 0.9
  desc: <p>The weight of this item, the unit is KG.</p><p>Updating the weight of this item will overwrite the weight of all models under this item.</p>
- pre_order (object) REQUIRED
  desc: Pre Order setting.
    - days_to_ship (int32) REQUIRED
      sample: 7
      desc: Days to ship.
    - is_pre_order (boolean) REQUIRED
      sample: false
      desc: Whether the item is pre order.
- item_name (string) REQUIRED
  sample: Hello Pgkk50jdNgEnlWvX
  desc: Item name.
- attribute_list (object[]) REQUIRED
  desc: Item attributes.
    - attribute_id (int32) REQUIRED
      sample: 5357
      desc: ID of attribute.
    - attribute_value_list (object[]) REQUIRED
        - value_id (int32) REQUIRED
          sample: 38173
          desc: ID of attribute value. In the following cases, the value id needs to be uploaded as 0, and original_value_name is mandatory, needs to be filled in cus
        - original_value_name (string) REQUIRED
          sample: Red
          desc: Value name. original_value_name from produc.get_attributes api. If value id=0, this field is required. If AttributeType is DATE_TYPE or TIMESTAMP_TYPE
        - value_unit (string) REQUIRED
          sample: kg
          desc: Unit of attribute value (quantitative attribute only).
- image (object) REQUIRED
  desc: Images of item.
    - image_id_list (object[]) REQUIRED
      desc: Image ID.
    - image_ratio (string) REQUIRED
      sample: 3:4
      desc: <p>Ratio of image, <br />OptionalAllowed ratios :<br />"1:1" (default)&nbsp;<br />"3:4"<br /></p>
- item_sku (string) REQUIRED
  sample: abc
  desc: SKU tag for item.
- item_status (string) REQUIRED
  sample: UNLIST
  desc: Item status, could be UNLIST or NORMAL.
- wholesale (object[]) REQUIRED
  desc: <p>Wholesale setting.</p><p>If you want to delete it, please pass it with blank.<br /></p>
    - min_count (int32) REQUIRED
      sample: 0
      desc: Minimum count of this tier.
    - unit_price (float) REQUIRED
      sample: 9.9
      desc: Price of this tier.
    - max_count (int32) REQUIRED
      sample: 10
      desc: Maximum count of this tier.
- item_id (int64) REQUIRED
  sample: 28001430
  desc: ID of item.
- category_id (int32) REQUIRED
  sample: 34106
  desc: ID of category.
- dimension (object) REQUIRED
  desc: <p>The dimension of this item.</p><p>Updating the dimension of this item will overwrite the dimension of all models under this item.<br /></p>
    - package_height (int32) REQUIRED
      sample: 13
      desc: <p>The height of package for this item, the unit is CM.</p>
    - package_length (int32) REQUIRED
      sample: 12
      desc: <p>The length of package for this item, the unit is CM.</p>
    - package_width (int32) REQUIRED
      sample: 14
      desc: <p>The width of package for this item, the unit is CM.</p>
- condition (string) REQUIRED
  sample: USED
  desc: Condition of item, could be NEW or USED.
- video_upload_id (string[]) REQUIRED
  sample: ["sg_f4bde9bc-ff3c-485e-a6dd-3161dab4b942_000000"]
  desc: <p>Video upload ID returned from video uploading API.</p><p>If you want to delete it, please pass it with blank.</p>
- brand (object) REQUIRED
    - brand_id (int32) REQUIRED
      sample: 0
      desc: Id of brand.
    - original_brand_name (string) REQUIRED
      sample: nike
      desc: Original name of brand.
- item_dangerous (int32) REQUIRED
  sample: 0
  desc: This field is only applicable for local sellers in Indonesia and Malaysia. Use this field to identify whether a product is a dangerous product. 0 for 
- tax_info (object) REQUIRED
  desc: Tax information
    - ncm (string) REQUIRED
      desc: <p>Mercosur Common Nomenclature, it is a convention between Mercosur member countries to easily recognize goods, services and productive factors negot
    - same_state_cfop (string) REQUIRED
      desc: Tax Code of Operations and Installments for orders that seller and buyer are in the same state. It identifies a specific operation by category at the 
    - diff_state_cfop (string) REQUIRED
      desc: Tax Code of Operations and Installments for orders that seller and buyer are in different states. It identifies a specific operation by category at th
    - csosn (string) REQUIRED
      desc: Code of Operation Status – Simples Nacional, code for company operations to identify the origin of the goods and the taxation regime of the operations
    - origin (string) REQUIRED
      desc: Product source, domestic or foreig
    - cest (string) REQUIRED
      desc: <p>Tax Replacement Specifying Code (CEST), to separate within the same NCM products that do or do not have ICMS tax substitution. (BR region)<br /><br
    - measure_unit (string) REQUIRED
      desc: <p>(BR region)<br /><br /></p><p>The value must be provided in uppercase and must match one of the supported units below:<br /><br /></p><p>AMPOLA, BA
    - invoice_option (string) REQUIRED
      desc: Value shuold be one of NO_INVOICES VAT_MARGIN_SCHEME_INVOICES VAT_INVOICES NON_VAT_INVOICES and if value is NON_VAT_INVOICE vat_rate should be null (P
    - vat_rate (string) REQUIRED
      desc: Value should be one of 0% 5% 8% 23% NO_VAT_RATE (PL region)
    - hs_code (string) REQUIRED limits=1234
      desc: HS Code. (Only for IN region)
    - tax_code (string) REQUIRED limits=GEN_Zero
      desc: Tax Code. (Only for IN region)
    - tax_type (int32) REQUIRED
      desc: <p>tax_type only for TW whitelist shop. Shopee will referred Tax type when substitute sellers for issuing e-receipts to buyers. All variations share t
    - pis (string) REQUIRED
      desc: <p>Only for BR shop.</p><p>PIS - Programa de Integração Social (Social Integration Program). It is a government tax to collect resources for the payme
    - cofins (string) REQUIRED
      desc: <p>Only for BR shop.<br /></p><p>COFINS – Contribuição para Financiamento da Seguridade Social (Contribution for Social Security Funding). It&nbsp;is 
    - icms_cst (string) REQUIRED
      desc: <p>Only for BR shop.<br /></p><p>ICMS - Imposto sobre Circulação de Mercadorias e Serviços (Circulation of Goods and Services Tax).&nbsp;</p><p>CST - 
    - pis_cofins_cst (string) REQUIRED
      desc: <p>Only for BR shop.</p><p>The CST PIS/Cofins is a code on the Electronic Invoice (NF-e) that identifies the tax situation of PIS (Programa de Integra
    - federal_state_taxes (string) REQUIRED
      desc: <p>Only for BR shop.</p><p>Enter the total percentage of the combination of federal, state, and municipal taxes, using up to two decimals.</p>
    - operation_type (string) REQUIRED
      desc: <p>Only for BR shop.</p><p>1: Retailer</p><p>2: Manufacturer</p>
    - ex_tipi (string) REQUIRED
      desc: <p>Only for BR shop.<br /></p><p>The EXTIPI field in the NF-e (Nota Fiscal Eletrônica) is used to indicate if there's an exception to the IPI (Imposto
    - fci_num (string) REQUIRED
      desc: <p>Only for BR shop.<br /></p><p>The FCI Control Number is a unique identifier assigned to each import FCI (Import Content Form). It's mandatory on th
    - recopi_num (string) REQUIRED
      desc: <p>Only for BR shop.</p><p>RECOPI NACIONAL is a Brazilian government system that facilitates the registration and management of tax-exempt operations 
    - additional_info (string) REQUIRED
      desc: <p>Only for BR shop.</p><p>Include relevant information to display on Invoice.</p>
    - group_item_info (object) REQUIRED
      desc: <p>Only for BR shop.</p><p>Required if the item is a group item.</p>
        - group_qtd (string) REQUIRED
          desc: <p>Example: The package contains 6 soda cans. Whether you are selling a pack of 6 cans (fardo) or a single can (unit), enter 6.<br /></p>
        - group_unit (string) REQUIRED
          desc: <p>Example: The package contains 6 soda cans. Whether you are selling a pack of 6 cans (fardo) or a single can (unit), enter UNI for the individual ca
        - group_unit_value (string) REQUIRED
          desc: <p>Example: The package contains 6 soda cans. Whether you are selling a pack of 6 cans (fardo) or a single can (unity), enter the value of the individ
        - original_group_price (string) REQUIRED
          desc: <p>Example: The item is a package that contains 6 soda cans. Enter the price of the whole package.<br /></p>
        - group_gtin_sscc (string) REQUIRED
          desc: <p>Example: The item is a package that contains 6 soda cans. Please inform the GTIN SSCC code for the package.<br /></p>
        - group_grai_gtin_sscc (string) REQUIRED
          desc: <p>Example: The item is box, that contain 6 packages. Each package contains 6 soda cans. Please inform the GRAI GTIN SSCC code for the Box.<br /></p>
    - export_cfop (string) REQUIRED
      desc: <p><br />7101 - for sales of self-produced goods</p><p>7102 - resale of third-party goods</p>
- complaint_policy (object) REQUIRED
  desc: Complaint Policy for item. Only required for local PL sellers, ignored otherwise.
    - warranty_time (string) REQUIRED
      desc: Value should be in one of ONE_YEAR TWO_YEARS OVER_TWO_YEARS.
    - exclude_entrepreneur_warranty (boolean) REQUIRED
      desc: If True means "I exclude warranty complaints for entrepreneur"
    - complaint_address_id (int32) REQUIRED
      desc: Address for complaint. Fetch available addresses using v2.logistics.get_address_list, and use address_id returned from it.
    - additional_information (string) REQUIRED
      desc: Additional information for warranty claim. Should be less than 1000 characters.
- description_info (object) REQUIRED
  desc: New description field. Only whitelist sellers can use it. If you use the field, please upload the description_type=extended otherwise api will return 
    - extended_description (object) REQUIRED
      desc: If description_type is extended , description information should be set by this field.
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
- description_type (string) REQUIRED
  desc: Values: See Data Definition- description_type (normal , extended). If you want to use extended_description or change description type ,this field must
- gtin_code (string) REQUIRED
  desc: <p>- GTIN is an identifier for trade items, developed by the international organization GS1.<br />- They have 8 to 14 digits. The most common are UPC,
- ds_cat_rcmd_id (string) REQUIRED
  desc: <p>category recommendation service id<br /></p>
- promotion_images (object) REQUIRED
  desc: <p>Promotion Image<br />Currently only allow one promoton image<br />You could set promotion image only if the product images' ratio is 3:4<br /></p>
    - image_id_list (string[]) REQUIRED
      desc: <p>Promotion Image<br /></p>
- compatibility_info (object) REQUIRED
    - vehicle_info_list (object[]) REQUIRED
        - brand_id (int64) REQUIRED
          sample: 1234
          desc: <p>ID of the brand.</p>
        - model_id (int64) REQUIRED
          sample: 2345
          desc: <p>ID of the model.</p>
        - year_id (int64) REQUIRED
          sample: 3456
          desc: <p>ID of the year.</p>
        - version_id (int64) REQUIRED
          sample: 4567
          desc: <p>ID of the version.</p>
- scheduled_publish_time (timestamp) REQUIRED
  sample: 1733590920
  desc: <p>Scheduled publish time of this item:&nbsp;</p><p>1) Can only set scheduled_publish_time for item with UNLIST status</p><p>2) Can only set the time 
- authorised_brand_id (int64) REQUIRED
  desc: <p>ID of authorised reseller brand.<br /></p>
- size_chart_info (object) REQUIRED
  desc: <p><br /></p>
    - size_chart (string) REQUIRED
      desc: <p>ID of size chart image. If you want to remove the image size chart of the item, please pass the "size_chart" empty.<br /></p><p><br /></p><p>You on
    - size_chart_id (int64) REQUIRED
      desc: <p>ID of template size chart. If you want to remove the template size chart of the item, please pass the "size_chart_id" as 0.</p><p><br /></p><p>You 
- certification_info (object) REQUIRED
  desc: <p>For PH product certification input<br />Required for some category and attribute option</p>
    - certification_list (object[]) REQUIRED
      desc: <p>Array of certification records for the product, each containing type, certificate number, permit ID, and proof documents.</p><p>  </p><p><br /></p>
        - certification_no (string) REQUIRED
          desc: <p>Certification number issued by the regulatory or certifying authority; uniquely identifies the certification.</p><p>refer to<br /><a href="https://
        - permit_id (int64) REQUIRED
          desc: <p>Platform-defined permit ID used to link to a specific certification template or rule.</p><p>get from&nbsp;v2.product.get_product_certification_rule
        - expiry_date (int32) REQUIRED
          sample: 1610000000
          desc: <p>Expiry timestamp. Required for PH, but not needed for TW.</p>
        - certification_proofs (object) REQUIRED
          desc: <p>An array of proof documents for the certification; each element represents one proof file.&lt;path&gt;&lt;/path&gt;</p>
            - image_id (string) REQUIRED
              desc: <p>The unique image ID of the certification proof, returned by the image upload API.</p>
            - file_name (string) REQUIRED
              desc: <p>The name of the uploaded certification proof file.</p>
            - ratio (float) REQUIRED
              desc: <p>image weight/ image height<br /><br />Will be optional in the future; can input 0.75 by default</p>
- purchase_limit_info (object) REQUIRED
  desc: <p>purchase limit info</p>
    - min_purchase_limit (int32) REQUIRED
      desc: <p>minimum purchase count for each order</p>
    - max_purchase_limit (object) REQUIRED
      desc: <p><br /></p>
        - purchase_limit (int32) REQUIRED
          desc: <p>maximum purchase limit for each order.</p>
- medicine_id (int64) REQUIRED
  desc: <p>[Only for ID local sellers] as a unique identifier for each standardized medicine, the medicine id can only be obtained offline</p>
- is_bcrs (boolean) REQUIRED
  sample: true
  desc: <p>Whether the item is subject to the Beverage Container Return Scheme (BCRS). true: BCRS item; false: non-BCRS item. Applicable only to eligible shop
- bcrs_setting (object) REQUIRED
  desc: <p>BCRS container settings for an item without variations, applied to its default model. This field can be updated without sending gtin_code. For an i
    - container_unit_list (object[]) REQUIRED
      desc: <p>Container units in one sales pack of this model. Provide at least one entry when submitting BCRS container settings. Each entry describes container
        - quantity_per_pack (int32) REQUIRED
          sample: 12
          desc: <p>Number of containers of this volume in one sales pack. Required for each submitted container unit. Use a non-negative integer; applicable BCRS quan
        - volume (int32) REQUIRED
          sample: 600
          desc: <p>Volume of each beverage container in millilitres (ml). Required for each submitted container unit. Use a non-negative integer; applicable BCRS volu

## Response Parameters

message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Indicate waring details if hit waring. Empty if no waring happened.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  description (string): Item description.
  weight (float): <p>The weight of this item, the unit is KG.</p>
  pre_order (object): 
    days_to_ship (int32): The time it takes to ship the item.
    is_pre_order (boolean): Whether item is pre order.
  item_name (string): Item name.
  item_status (string): Item status.
  images (object): Item images.
    image_id_list (string[]): ID list of item image.
    image_url_list (string[]): URL list of item image
  logistic_info (object[]): 
    estimated_shipping_fee (float): Estimated shipping fee.
    logistic_name (string): Name of logistics channel.
    enabled (boolean): Whether this channel is enabled.
    logistic_id (int32): ID of this channel.
    is_free (boolean): Whether cover shipping fee for buyer.
  item_id (int64): ID of item.
  category_id (int32): ID of item category.
  dimension (object): <p>The dimension of this item.</p>
    package_width (int32): <p>The width of package for this item, the unit is CM.</p>
    package_length (int32): <p>The length of package for this item, the unit is CM.</p>
    package_height (int32): <p>The height of package for this item, the unit is CM.</p>
  condition (string): Item condition, could be USED or NEW.
  brand (object): 
    brand_id (int32): Id of brand.
    original_brand_name (string): Original name of brand.
  item_dangerous (int32): This field is only applicable for local sellers in Indonesia and Malaysia. Use this field to identify whether a product 
  complaint_policy (object): Complaint policy
    warranty_time (string): Value should be in one of ONE_YEAR TWO_YEARS OVER_TWO_YEARS.
    exclude_entrepreneur_warranty (boolean): If True means "I exclude warranty complaints for entrepreneur"
    additional_information (string): Additional information for complaint policy
  description_info (object): New description field. Only whitelist sellers can use it. If you use the field, please upload the description_type=exten
    extended_description (object): If description_type is extended , description information should be set by this field.
      field_list (object[]): Field of extended description.
        field_type (string): Type of extended description field ：values: See Data Definition- description_field_type (text , image).
        text (string): If field_type is text， text information will be set by this field.
        image_info (object): If field_type is image，image url will be set by this field.
          image_id (string): Image id.
  description_type (string): Values: See Data Definition- description_type (normal , extended).
error (string): Indicate error type if hit error. Empty if no error happened.

## Response Sample

```json
{
	"message": "-",
	"warning": "-",
	"request_id": "326527603d034fd1b2dd6a74d70ade54",
	"response": {
		"description": "Hello product product 6xnhI3ug5D2rFpH3QoJSNNOrfUSP8rw5",
		"weight": 0.9,
		"pre_order": {
			"days_to_ship": 2,
			"is_pre_order": true
		},
		"item_name": "Hello QdlHimD4nto0OGIQ",
		"item_status": "UNLIST",
		"images": {
			"image_id_list": [
				"-"
			],
			"image_url_list": [
				"-"
			]
		},
		"logistic_info": [
			{
				"estimated_shipping_fee": 1.49,
				"logistic_name": "Ninja Van",
				"enabled": true,
				"logistic_id": 10007,
				"is_free": true
			}
		],
		"item_id": 2800143058,
		"category_id": 34106,
		"dimension": {
			"package_width": 14,
			"package_length": 12,
			"package_height": 13
		},
		"condition": "USED",
		"brand": {
			"brand_id": 0,
			"original_brand_name": "nike"
		},
		"item_dangerous": 0,
		"complaint_policy": {
			"warranty_time": "-",
			"exclude_entrepreneur_warranty": true,
			"additional_information": "-"
		},
		"description_info": {
			"extended_description": {
				"field_list": [
					{
						"field_type": "-",
						"text": "-",
						"image_info": {
							"image_id": "-"
						}
					}
				]
			}
		},
		"description_type": "-"
	},
	"error": "-"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.uat.shopeemobile.com/api/v2/product/update_item?shop_id=shop_id&partner_id=partner_id&sign=sign&access_token=access_token&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"attribute_list\": [
      {
         \"attribute_id\": 5357,
         \"attribute_value_list\": [
            {
               \"original_value_name\": \"Red\",
               \"value_id\": 38173,
               \"value_unit\": \"kg\"
            }
         ]
      }
   ],
   \"brand\": {
      \"brand_id\": 0,
      \"original_brand_name\": \"nike\"
   },
   \"category_id\": 34106,
   \"complaint_policy\": {
      \"additional_information\": \"-\",
      \"complaint_address_id\": 0,
      \"exclude_entrepreneur_warranty\": true,
      \"warranty_time\": \"-\"
   },
   \"condition\": \"USED\",
   \"description\": \"Hello product product WlQPdMV4SlVoG7QD1v0fEecNoCVEBNx6\",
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
   \"dimension\": {
      \"package_height\": 13,
      \"package_length\": 12,
      \"package_width\": 14
   },
   \"image\": {
      \"image_id_list\": [
         {}
      ]
   },
   \"item_dangerous\": 0,
   \"item_id\": 2800143058,
   \"item_name\": \"Hello Pgkk50jdNgEnlWvX\",
   \"item_sku\": \"abc\",
   \"item_status\": \"UNLIST\",
   \"logistic_info\": [
      {
         \"enabled\": true,
         \"is_free\": true,
         \"logistic_id\": 10007,
         \"shipping_fee\": 9,
         \"size_id\": 1
      }
   ],
   \"pre_order\": {
      \"days_to_ship\": 7,
      \"is_pre_order\": true
   },
   \"tax_info\": {
      \"cest\": \"-\",
      \"csosn\": \"-\",
      \"diff_state_cfop\": \"-\",
      \"hs_code\": \"-\",
      \"invoice_option\": \"-\",
      \"measure_unit\": \"-\",
      \"ncm\": \"-\",
      \"origin\": \"-\",
      \"same_state_cfop\": \"-\",
      \"tax_code\": \"-\",
      \"vat_rate\": \"-\"
   },
   \"video_upload_id\": [
      {}
   ],
   \"weight\": 0.9,
   \"wholesale\": [
      {
         \"max_count\": 10,
         \"min_count\": 0,
         \"unit_price\": 9.9
      }
   ],
   \"is_bcrs\": true,
   \"bcrs_setting\": {
      \"container_unit_list\": [
         {
            \"quantity_per_pack\": 12,
            \"volume\": 600
         }
      ]
   }
}")
.asString();
```
