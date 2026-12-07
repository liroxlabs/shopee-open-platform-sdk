# v2.product.add_item

method: POST  path: /api/v2/product/add_item

## Request Parameters

- original_price (float) REQUIRED
  sample: 123.3
  desc: Item price
- description (string) REQUIRED
  sample: item description test
  desc: if description_type is normal , Description information should be set by this field.
- weight (float) REQUIRED
  sample: 1.1
  desc: <p>The weight of this item, the unit is KG.</p>
- item_name (string) REQUIRED
  sample: Item Name Example
  desc: Item name
- item_status (string) REQUIRED
  sample: UNLIST
  desc: Item status, could be UNLIST or NORMAL
- dimension (object) REQUIRED
  desc: <p>The dimension of this item.</p>
    - package_height (int32) REQUIRED
      sample: 11
      desc: <p>The height of package for this item, the unit is CM.<br /></p>
    - package_length (int32) REQUIRED
      sample: 11
      desc: <p>The length of package for this item, the unit is CM.<br /></p>
    - package_width (int32) REQUIRED
      sample: 11
      desc: <p>The width of package for this item, the unit is CM.<br /></p>
- logistic_info (object[]) REQUIRED
  desc: Logistic channel setting
    - size_id (int32) REQUIRED
      sample: 0
      desc: Size ID, If specify logistic fee_type is SIZE_SELECTION size_id is required.
    - shipping_fee (float) REQUIRED
      sample: 23.12
      desc: Shipping fee, Only needed when logistics fee_type = CUSTOM_PRICE.
    - enabled (boolean) REQUIRED
      sample: true
      desc: Whether channel is enabled for this item
    - logistic_id (int32) REQUIRED
      sample: 80101
      desc: ID of the channel
    - is_free (boolean) REQUIRED
      sample: false
      desc: Whether cover shipping fee for buyer
- attribute_list (object[]) REQUIRED
  desc: This field is optional(expect Indonesia) depending on the specific attribute under different categories. Should call shopee.item.GetAttributes to get 
    - attribute_id (int32) REQUIRED
      sample: 4990
      desc: ID of attribute
    - attribute_value_list (object[]) REQUIRED
        - value_id (int32) REQUIRED
          sample: 32142
          desc: Value ID. In the following cases, the value id needs to be uploaded as 0, and original_value_name is mandatory, needs to be filled in customized value
        - original_value_name (string) REQUIRED
          sample: Brand
          desc: Value name. original_value_name from product.get_attributes api. If value id=0, this field is required. If AttributeType is DATE_TYPE or TIMESTAMP_TYP
        - value_unit (string) REQUIRED
          sample:  kg
          desc: Unit of attribute value (quantitative attribute only).
- category_id (int32) REQUIRED
  sample: 14695
  desc: ID of category
- image (object) REQUIRED
  desc: Item images
    - image_id_list (string[]) REQUIRED
      desc: ID of image
    - image_ratio (string) REQUIRED
      desc: <p>Ratio of image, <br />OptionalAllowed ratios :<br />"1:1" (default)&nbsp;<br />"3:4"<br /></p><p>only applicable to whitelisted seller.<br /></p>
- pre_order (object) REQUIRED
  desc: Pre order setting
    - is_pre_order (boolean) REQUIRED
      sample: false
      desc: Whether item is pre order
    - days_to_ship (int32) REQUIRED
      sample: 3
      desc: The guaranteed days to ship orders. Please get the days_to_ship range from get_dts_limit api
- item_sku (string) REQUIRED
  desc: SKU tag of item
- condition (string) REQUIRED
  sample: NEW
  desc: <p>Condition of item, USED、Used and used will be mapped to Used; NEW、New and new will be mapped to New. Required for BR.</p>
- wholesale (object[]) REQUIRED
  desc: Wholesale setting
    - min_count (int32) REQUIRED
      sample: 1
      desc: Minimum count of this tier
    - max_count (int32) REQUIRED
      sample: 100
      desc: Maximum count of this tier
    - unit_price (float) REQUIRED
      sample: 28.3
      desc: Unit price of this tier
- video_upload_id (string[]) REQUIRED
  sample: ["sg_f4bde9bc-ff3c-485e-a6dd-3161dab4b942_000000"]
  desc: Video upload ID returned from video uploading API. Only accept one video_upload_id.
- brand (object) REQUIRED
    - brand_id (int32) REQUIRED
      sample: 0
      desc: Id of brand.
    - original_brand_name (string) REQUIRED
      sample: nike
      desc: Original name of brand( No Brand if not brand).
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
      desc: <p>Product source, domestic or foreig (BR region).</p><p>|0 - National, except for those indicated in codes 3, 4, 5, and 8|<br /> |1 - Foreign: Direct
    - cest (string) REQUIRED
      desc: <p>Tax Replacement Specifying Code (CEST), to separate within the same NCM products that do or do not have ICMS tax substitution. (BR region)<br /><br
    - measure_unit (string) REQUIRED
      desc: <p>(BR region)<br /><br /></p><p>The value must be provided in uppercase and must match one of the supported units below:<br /><br /></p><p> </p><p>AM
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
      desc: <p>Only for BR shop.</p><p>Enter the total percentage of the combination of federal, state, and municipal taxes, using up to two decimals.<br /></p>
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
      sample: 7101
      desc: <p>[BR region]</p><p>7101 - for sales of self-produced goods</p><p>7102 - resale of third-party goods</p>
    - vat_rate (string) REQUIRED
      sample: "10.5%"
      desc: <p>[AR region]</p>
- complaint_policy (object) REQUIRED
  desc: Complaint Policy for item. Only required for local PL sellers, ignored otherwise.
    - warranty_time (string) REQUIRED
      desc: Value should be in one of ONE_YEAR TWO_YEARS OVER_TWO_YEARS.
    - exclude_entrepreneur_warranty (boolean) REQUIRED
      desc: Whether to exclude warranty complaints for entrepreneurs.If True means "I exclude warranty complaints for entrepreneur"
    - complaint_address_id (int64) REQUIRED
      desc: Address for complaint. Fetch available addresses using v2.logistics.get_address_list, and use address_id  returned from it.
    - additional_information (string) REQUIRED
      desc: Additional information for warranty claim. Should be less than 1000 characters.
- description_info (object) REQUIRED
  desc: New description field. Only whitelist sellers can use it. If you use the field, please upload the description_type=extended otherwise api will return 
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
- description_type (string) REQUIRED
  desc: Values: See Data Definition- description_type (normal , extended). If you want to use extended_description, this field must be inputed
- seller_stock (object[]) REQUIRED
  desc: <p>seller stock（Please notice that stock(including Seller Stock and Shopee Stock) should be larger than or equal to real-time reserved stock）</p>
    - location_id (string) REQUIRED
      desc: location id
    - stock (int32) REQUIRED
      desc: stock
- gtin_code (string) REQUIRED
  desc: <p>- GTIN is an identifier for trade items, developed by the international organization GS1.<br />- They have 8 to 14 digits. The most common are UPC,
- ds_cat_rcmd_id (string) REQUIRED
  desc: <p>category recommendation service id</p>
- promotion_images (object) REQUIRED
  desc: <p>Promotion Image<br />Currently only allow one promoton image<br />You could set promotion image only if the product images' ratio is 3:4<br /></p>
    - image_id_list (string[]) REQUIRED
      desc: <p>Promotion Image<br /></p>
- compatibility_info (object) REQUIRED
    - vehicle_info_list (object[]) REQUIRED
        - brand_id (int64) REQUIRED
          sample: 1234
          desc: <p>ID of the brand.<br /></p>
        - model_id (int64) REQUIRED
          sample: 2345
          desc: <p>ID of the model.<br /></p>
        - year_id (int64) REQUIRED
          sample: 3456
          desc: <p>ID of the year.<br /></p>
        - version_id (int64) REQUIRED
          sample: 4567
          desc: <p>ID of the version.<br /></p>
- scheduled_publish_time (timestamp) REQUIRED
  sample: 1733590920
  desc: <p>Scheduled publish time of this item:&nbsp;</p><p>1) Can only set scheduled_publish_time for item with UNLIST status</p><p>2) Can only set the time 
- authorised_brand_id (int64) REQUIRED
  desc: <p>ID of authorised reseller brand.</p>
- size_chart_info (object) REQUIRED
    - size_chart (string) REQUIRED
      desc: <p>ID of size chart image. If you want to remove the image size chart of the item, please pass the "size_chart" empty.&nbsp;</p><p><br /></p><p>You on
    - size_chart_id (int64) REQUIRED
      desc: <p>ID of template size chart. If you want to remove the template size chart of the item, please pass the "size_chart_id" as 0.&nbsp;</p><p><br /></p><
- certification_info (object) REQUIRED
  desc: <p>For PH product certification input<br />Required for some category and attribute option</p>
    - certification_list (object[]) REQUIRED
      desc: <p>Array of certification records for the product, each containing type, certificate number, permit ID, and proof documents.</p><p>  </p><p><br /></p>
        - certification_no (string) REQUIRED
          desc: <p>Certification No.</p>
        - permit_id (int64) REQUIRED
          desc: <p>Permit ID, get from&nbsp;<span style="font-size:14px;">v2.product.get_product_certification_rule</span></p><br />
        - expiry_date (int32) REQUIRED
          sample: 1610000000
          desc: <p>Expiry timestamp. Required for PH, but not needed for TW.</p>
        - certification_proofs (object[]) REQUIRED
          desc: <p>An array of proof documents for the certification; each element represents one proof file.&lt;path&gt;&lt;/path&gt;</p>
            - file_name (string) REQUIRED
              desc: <p>The name of the uploaded certification proof file.</p>
            - image_id (int32) REQUIRED
              desc: <p>The unique image ID of the certification proof, returned by the image upload API.</p>
            - ratio (float) REQUIRED
              desc: <p>image weight/ image height<br /><br />Will be optional in the future; can input 0.75 by default</p>
- purchase_limit_info (object) REQUIRED
  desc: <p>purchase limit info</p>
    - min_purchase_limit (int32) REQUIRED
      desc: <p>minimum purchase count for each order</p>
    - max_purchase_limit (object) REQUIRED
        - purchase_limit (int32) REQUIRED
          desc: <p>maximum purchase limit for each order.</p>
- medicine_id (int64) REQUIRED
  desc: <p>[Only for ID local sellers] as a unique identifier for each standardized medicine, the medicine id can only be obtained offline</p>
- ssp_id (int64) REQUIRED
  desc: <p>The ID of the Standardized Shop Product (SSP) to associate with the default model of the new item. The value must be greater than 0 when provided. 
- cssp_id (int64) REQUIRED
  desc: <p>The ID of the country-specific Standardized Shop Product (CSSP) to associate with the default model of the new item. The value must be greater than
- is_bcrs (boolean) REQUIRED
  sample: true
  desc: <p>Whether the item is subject to the Beverage Container Return Scheme (BCRS). true: BCRS item; false: non-BCRS item. Applicable only to eligible shop
- bcrs_setting (object) REQUIRED
  desc: <p>BCRS container settings for the item's default model. To specify settings for variations created later, use model[].bcrs_setting in v2.product.init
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
request_id (string): The identifier for an API request for error tracking
response (object): 
  description (string): Description of item
  weight (float): <p>The weight of this item, the unit is KG.<br /></p>
  pre_order (object): Pre order setting
    days_to_ship (int32): The guaranteed days to ship orders.
    is_pre_order (boolean): Whether this item is pre order
  item_name (string): Item name
  images (object): Item images
    image_id_list (string[]): ID of image
    image_url_list (string[]): Display URL of image
  item_status (string): Item status
  price_info (object): Item price info
    current_price (float): Current price of item
    original_price (float): Original price of item
  logistic_info (object[]): Logistic setting
    size_id (int32): Size ID
    shipping_fee (float): Shipping fee
    enabled (boolean): Whether this channel is enabled for this item
    logistic_id (int32): Logistic channel ID
    is_free (boolean): Whether cover shipping fee for buyer
  item_id (int64): Item ID
  attribute (object[]): Item attributes
    attribute_id (int32): Attribute ID
    attribute_value_list (object[]): 
      original_value_name (string): Value name
      value_id (int32): Value ID
      value_unit (string): Unit of attribute value
  category_id (int32): Category ID
  dimension (object): <p>The dimension of this item.<br /></p>
    package_width (int32): <p>The width of package for this item, the unit is CM.<br /></p>
    package_length (int32): <p>The length of package for this item, the unit is CM.<br /></p>
    package_height (int32): <p>The height of package for this item, the unit is CM.<br /></p>
  condition (string): Item condition, could be NEW or USED
  video_info (object[]): Item video
    video_url (string): Video playback url
    thumbnail_url (string): Video preview image url
    duration (int32): Video duration
  wholesale (object[]): Wholesale setting
    min_count (int32): Minimum count of this tier
    max_count (int32): Maximum count of this tier
    unit_price (float): Unit price of this tier
  brand (object): 
    brand_id (int32): Id of brand.
    original_brand_name (string): Original name of brand.
  item_dangerous (int32): This field is only applicable for local sellers in Indonesia and Malaysia. Use this field to identify whether a product 
  description_info (object): New description field. Only whitelist sellers can use it. If item with extended_description this field will return, othe
    extended_description (object): If description_type is extended , description information should be set by this field.
      field_list (object[]): Field of extended description.
        field_type (string): Type of extended description field ：values: See Data Definition- description_field_type (text , image).
        text (string): If field_type is text, text information will be set by this field.
        image_info (object): If field_type is image, image url will be set by this field.
          image_id (string): Image id.
  description_type (string): Values: See Data Definition- description_type (normal , extended).
  complaint_policy (object): Complaint Policy for item. Only returned for local PL sellers.
    warranty_time (string): Time for a warranty claim. Could be ONE_YEAR, TWO_YEARS, OVER_TWO_YEARS.
    exclude_entrepreneur_warranty (boolean): If True means "I exclude warranty complaints for entrepreneur"
    complaint_address_id (int64): The identity of complaint address.
    additional_information (string): Additional information for complaint policy.
  seller_stock (object[]): seller stock
    location_id (string): location id
    stock (int32): stock
error (string): Indicate error type if hit error. Empty if no error happened.

## Response Sample

```json
{
	"message": "-",
	"warning": "-",
	"request_id": "98eae35efff24dd0974c21a847127184",
	"response": {
		"description": "description",
		"weight": 1,
		"pre_order": {
			"days_to_ship": 1,
			"is_pre_order": true
		},
		"item_name": "Hello Product",
		"images": {
			"image_id_list": [
				"-"
			],
			"image_url_list": [
				"-"
			]
		},
		"item_status": "NORMAL",
		"price_info": {
			"current_price": 148.02,
			"original_price": 148.02
		},
		"logistic_info": [
			{
				"size_id": 0,
				"shipping_fee": 0.1,
				"enabled": true,
				"logistic_id": 88014,
				"is_free": true
			}
		],
		"item_id": 3000142341,
		"attributes": [
			{
				"attribute_id": 4990,
				"attribute_value_list": [
					{
						"original_value_name": "Samsung ID",
						"value_id": 32142,
						"value_unit": "kg"
					}
				]
			}
		],
		"category_id": 14695,
		"dimension": {
			"package_width": 11,
			"package_length": 11,
			"package_height": 11
		},
		"condition": "NEW",
		"video_info": [
			{
				"video_url": "https://cvf.shopee.sg/file/c67b847c954fd710e0d35ef1e22378d1",
				"thumbnail_url": "https://cf.shopee.sg/file/6fc53c203151635da72151cfbad03cdf",
				"duration": 15
			}
		],
		"wholesale": [
			{
				"min_count": 1,
				"max_count": 100,
				"unit_price": 13.3
			}
		],
		"brand": {
			"brand_id": 0,
			"original_brand_name": "nike"
		},
		"item_dangerous": 0,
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
		"description_type": "-",
		"complaint_policy": {
			"warranty_time": "ONE_YEAR",
			"exclude_entrepreneur_warranty": true,
			"complaint_address_id": 0,
			"additional_information": "-"
		},
		"seller_stock": [
			{
				"location_id": "-",
				"stock": 0
			}
		]
	},
	"error": "-"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.uat.shopeemobile.com/api/v2/product/add_item?sign=sign&access_token=access_token&timestamp=timestamp&shop_id=shop_id&partner_id=partner_id")
.header("Content-Type","application/json")
.body("{
   \"attribute_list\": [
      {
         \"attribute_id\": 4990,
         \"attribute_value_list\": [
            {
               \"original_value_name\": \"Brand\",
               \"value_id\": 32142,
               \"value_unit\": \" kg\"
            }
         ]
      }
   ],
   \"brand\": {
      \"brand_id\": 0,
      \"original_brand_name\": \"nike\"
   },
   \"category_id\": 14695,
   \"complaint_policy\": {
      \"additional_information\": \"-\",
      \"complaint_address_id\": 0,
      \"exclude_entrepreneur_warranty\": true,
      \"warranty_time\": \"-\"
   },
   \"condition\": \"NEW\",
   \"description\": \"item description test\",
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
      \"package_height\": 11,
      \"package_length\": 11,
      \"package_width\": 11
   },
   \"image\": {
      \"image_id_list\": [
         \"-\"
      ]
   },
   \"item_dangerous\": 0,
   \"item_name\": \"Item Name Example\",
   \"item_sku\": \"-\",
   \"item_status\": \"UNLIST\",
   \"logistic_info\": [
      {
         \"enabled\": true,
         \"is_free\": true,
         \"logistic_id\": 80101,
         \"shipping_fee\": 23.12,
         \"size_id\": 0
      }
   ],
   \"normal_stock\": 33,
   \"original_price\": 123.3,
   \"pre_order\": {
      \"days_to_ship\": 3,
      \"is_pre_order\": true
   },
   \"seller_stock\": [
      {
         \"location_id\": \"-\",
         \"stock\": 0
      }
   ],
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
      \"sg_f4bde9bc-ff3c-485e-a6dd-3161dab4b942_000000\"
   ],
   \"weight\": 1.1,
   \"wholesale\": [
      {
         \"max_count\": 100,
         \"min_count\": 1,
         \"unit_price\": 28.3
      }
   ],
   \"bcrs_setting\": {
      \"container_unit_list\": [
         {
            \"quantity_per_pack\": 12,
            \"volume\": 600
         }
      ]
   },
   \"is_bcrs\": true
}")
.asString();
```
