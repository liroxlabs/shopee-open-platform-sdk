# v2.product.get_item_base_info

method: GET  path: /api/v2/product/get_item_base_info

## Request Parameters

- item_id_list (int64[]) REQUIRED limits=[0,50]
  sample: [34001,34002]
  desc: item_id list; limit [0,50]
- need_tax_info (boolean) REQUIRED
  sample: true
  desc: if true will response tax_info
- need_complaint_policy (boolean) REQUIRED
  sample: true
  desc: if true will response complaint_policy

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Indicate waring details if hit waring. Empty if no waring happened.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  item_list (object[]): 
    item_id (int64): Shopee's unique identifier for an item.
    category_id (int32): Shopee's unique identifier for a category.
    item_name (string): Name of the item in local language.
    description (string): if description_type is normal , Description information will be returned through this field，else description will be emp
    item_sku (string): An item SKU (stock keeping unit) is an identifier defined by a seller, sometimes called parent SKU. Item SKU can be assi
    create_time (timestamp): Timestamp that indicates the date and time that the item was created.
    update_time (timestamp): Timestamp that indicates the last time that there was a change in value of the item, such as price/stock change.
    attribute_list (object[]): 
      attribute_id (int32): The Identify of each category.
      original_attribute_name (string): The name of each attribute.
      is_mandatory (boolean): This is to indicate whether this attribute is mandantory.
      attribute_value_list (object[]): 
        value_id (int32): Unique identifier for value of this item attribute.
        original_value_name (string): Value name of this item attribute.
        value_unit (string): Value unit of this item attribute.
    price_info (object[]): If the item has models, price_info will not be returned. Please get the price of each model through the get_model_list a
      currency (string): The three-digit code representing the currency unit used for the item in Shopee Listings.
      original_price (float): The original price of the item in the listing currency.
      current_price (float): The current price of the item in the listing currency. If product under a onging promotion, current_price will be the pr
      inflated_price_of_original_price (float): The After-tax original price of the item in the listing currency.
      inflated_price_of_current_price (float): The After-tax current price of the item in the listing currency.
      sip_item_price (float): The price of the item in sip.If item is for CNSC primary shop, this field will not be returned
      sip_item_price_source (string): source of sip' price. ( auto or manual).If item is for CNSC SIP primary shop, this field will not be returned
      local_price (float): <p>The original price multiplied by the local adjustment rate equals the local price. The local price is denominated in 
      local_promotion_price (float): <p>During the promotion period, the CB price is multiplied by the local adjustment rate. Once the promotion starts, the 
    image (object): 
      image_url_list (string[]): List of image url.
      image_id_list (string[]): List of image id.
      image_ratio (string): <p>Image ratio<br /></p>
    weight (string): <p>The weight of this item, the unit is KG.</p><p>If set the weight of models under this item, will return the max weigh
    dimension (object): <p>The dimension of this item.</p><p>If set the dimension of models under this item, will return the dimension with larg
      package_length (int32): <p>The length of package for this item, the unit is CM.</p>
      package_width (int32): <p>The width of package for this item, the unit is CM.</p>
      package_height (int32): <p>The height of package for this item, the unit is CM.</p>
    logistic_info (object[]): The logistics list.
      logistic_id (int32): The identity of logistic channel.
      logistic_name (string): The name of logistic.
      enabled (boolean): Related to shopee.logistics.GetLogistics result.logistics.enabled only affect current item.
      shipping_fee (float): Only needed when logistics fee_type = CUSTOM_PRICE.
      size_id (int32): If specify logistic fee_type is SIZE_SELECTION size_id is required.
      is_free (boolean): when seller chooses this option, the shipping fee of this channel on item will be set to 0. Default value is False.
      estimated_shipping_fee (float): Estimated shipping fee calculated by weight. Don't exist if channel is no-integrated.
    pre_order (object): 
      is_pre_order (boolean): Pre-order will be set true.
      days_to_ship (int32): <p>The days to ship. Only work for pre-orde.</p>
    wholesales (object[]): The wholesales tier list.
      min_count (int32): The min count of this tier wholesale.
      max_count (int32): The max count of this tier wholesale.
      unit_price (float): The current price of the wholesale in the listing currency.If item is in promotion, this price is useless.
      inflated_price_of_unit_price (float): The After-tax Price of the wholesale show to buyer.
    condition (string): Is it second-hand.
    size_chart (string): Url of size chart image.
    item_status (string): <p>Enumerated type that defines the current status of the item. Applicable values: NORMAL, BANNED, UNLIST,&nbsp;<b><font
    deboost (boolean): <p>If deboost is true, means that the item's search ranking is lowered.<br /></p>
    has_model (boolean): Does it contain model.
    default_model_id (int32): <p>default model id</p>
    has_promotion (boolean): <p>Indicates whether the item is currently under any ongoing promotion.</p>
    video_info (object[]): Info of video list.
      video_url (string): Url of video.
      thumbnail_url (string): Thumbnail of video.
      duration (int32): <p>Duration of video.</p>
    brand (object): 
      brand_id (int32): Id of brand.
      original_brand_name (string): Original name of brand.
    item_dangerous (int32): This field is only applicable for local sellers in Indonesia and Malaysia. Use this field to identify whether a product 
    gtin_code (string): <p>gtin code for br region, will return this code only item has default model</p><p><br /></p><p>Note: gtin_code = "00" 
    size_chart_id (int64): <p>id of new size chart.<br /></p>
    medicine_id (int64): <p>[Only for ID local sellers] as a unique identifier for each standardized medicine.</p>
    promotion_image (object): 
      image_id_list (string[]): <p>Promotion image<br /></p>
      image_url_list (string[]): <p>Promiton image urls</p>
      image_ratio (string): <p>Promotion image ratio</p>
    compatibility_info (object): 
      vehicle_info_list (object[]): 
        brand_id (int64): <p>ID of the brand.</p>
        model_id (int64): <p>ID of the model.<br /></p>
        year_id (int64): <p>ID of the year.<br /></p>
        version_id (int64): <p>ID of the version.<br /></p>
    scheduled_publish_time (timestamp): <p>Scheduled publish time of this item.</p>
    authorised_brand_id (int64): <p>ID of authorised reseller brand.<br /></p>
    ssp_id (int64): <p>Shopee's unique identifier for Shopee&nbsp;Standard Product.<br /></p>
    is_fulfillment_by_shopee (boolean): <p>return true if the item only has a default model and it is FBS model</p>
    tag (object): 
      kit (boolean): <p>Indicate if the item is kit item.</p>
    purchase_limit_info (object): <p>purchase limit info</p>
      min_purchase_limit (int32): <p>minimum purchase count for each order</p>
      max_purchase_limit (object): 
        purchase_limit (int32): <p>maximum purchase limit for each order</p>
    certification_info (object): <p>For PH product certification input<br />Required for some category and attribute option</p>
      certification_list (object[]): <p>Array of certification records for the product, each containing type, certificate number, permit ID, and proof docume
        permit_id (int32): <p>Permit ID, get from&nbsp;v2.product.get_product_certification_rule</p>
        certification_no (string): <p>Certification No.</p>
        expiry_date (int32): <p>expiry timestamp</p>
        certification_proofs (object[]): <p>An array of proof documents for the certification; each element represents one proof file.</p>
          image_id (string): <p>The unique image ID of the certification proof, returned by the image upload API.</p>
          ratio (float): <p>image weight/ image height.</p>
          file_name (string): <p>The name of the uploaded certification proof file.</p>
          image_url (string): <p>The image url of the proof</p>
  complaint_policy (object): Complaint policy.Only returned for local PL sellers, and need_complaint_policy in request is true.
    warranty_time (string): Time for a warranty claim.Value should be in one of ONE_YEAR TWO_YEARS OVER_TWO_YEARS.
    exclude_entrepreneur_warranty (boolean): If True means "I exclude warranty complaints for entrepreneur"
    complaint_address_id (int64): The identity of complaint address.
    additional_information (string): Additional information for complaint policy
  tax_info (object): Tax information
    ncm (string): <p>Mercosur Common Nomenclature, it is a convention between Mercosur member countries to easily recognize goods, service
    diff_state_cfop (string): Tax Code of Operations and Installments for orders that seller and buyer are in different states. It identifies a specif
    csosn (string): Code of Operation Status – Simples Nacional, code for company operations to identify the origin of the goods and the tax
    origin (string): Product source, domestic or foreig (BR region)
    cest (string): <p>Tax Replacement Specifying Code (CEST), to separate within the same NCM products that do or do not have ICMS tax subs
    measure_unit (string): (BR region)
    invoice_option (string): Value shuold be one of NO_INVOICES VAT_MARGIN_SCHEME_INVOICES VAT_INVOICES NON_VAT_INVOICES and if value is NON_VAT_INVO
    vat_rate (string): Value should be one of 0% 5% 8% 23% NO_VAT_RATE (PL region)
    hs_code (string): HS Code (Only for IN region)
    tax_code (string): Tax Code (Only for IN region)
    tax_type (int32): <p>tax_type only for TW whitelist shop. Shopee will referred Tax type when substitute sellers for issuing e-receipts to 
    pis (string): <p>Only for BR shop.</p><p>PIS - Programa de Integração Social (Social Integration Program). It is a government tax to c
    cofins (string): <p>Only for BR shop.<br /></p><p>COFINS – Contribuição para Financiamento da Seguridade Social (Contribution for Social 
    icms_cst (string): <p>Only for BR shop.<br /></p><p>ICMS - Imposto sobre Circulação de Mercadorias e Serviços (Circulation of Goods and Ser
    pis_cofins_cst (string): <p>Only for BR shop.</p><p>The CST PIS/Cofins is a code on the Electronic Invoice (NF-e) that identifies the tax situati
    federal_state_taxes (string): <p>Only for BR shop.</p><p>Enter the total percentage of the combination of federal, state, and municipal taxes, using u
    operation_type (string): <p>Only for BR shop.</p><p>1: Retailer</p><p>2: Manufacturer</p>
    ex_tipi (string): <p>Only for BR shop.<br /></p><p>The EXTIPI field in the NF-e (Nota Fiscal Eletrônica) is used to indicate if there's an
    fci_num (string): <p>Only for BR shop.<br /></p><p>The FCI Control Number is a unique identifier assigned to each import FCI (Import Conte
    recopi_num (string): <p>Only for BR shop.</p><p>RECOPI NACIONAL is a Brazilian government system that facilitates the registration and manage
    additional_info (string): <p>Only for BR shop.</p><p>Include relevant information to display on Invoice.</p>
    group_item_info (object): <p>Only for BR shop.</p><p>Required if the item is a group item.</p>
      group_qtd (string): <p>Example: The package contains 6 soda cans. Whether you are selling a pack of 6 cans (fardo) or a single can (unit), e
      group_unit (string): <p>Example: The package contains 6 soda cans. Whether you are selling a pack of 6 cans (fardo) or a single can (unit), e
      group_unit_value (string): <p>Example: The package contains 6 soda cans. Whether you are selling a pack of 6 cans (fardo) or a single can (unity), 
      original_group_price (string): <p>Example: The item is a package that contains 6 soda cans. Enter the price of the whole package.<br /></p>
      group_gtin_sscc (string): <p>Example: The item is a package that contains 6 soda cans. Please inform the GTIN SSCC code for the package.<br /></p>
      group_grai_gtin_sscc (string): <p>Example: The item is box, that contain 6 packages. Each package contains 6 soda cans. Please inform the GRAI GTIN SSC
    export_cfop (string): <p>7101 - for sales of self-produced goods</p><p>7102 - resale of third-party goods</p><p><br /></p><p>a tax code used i
  description_info (object): New description  field. Only whitelist sellers can use it.
    extended_description (object): If description_type is extended , Description information will be returned through this field.
      field_list (object[]): Field of extended description
        field_type (string): Type of extended description field ：values: See Data Definition- description_field_type (text , image).
        text (string): If field_type is text, text information will be returned through this field.
        image_info (object): If field_type is image, image url will be returned through this field.
          image_id (string): Image id
          image_url (string): Image url.
  description_type (string): Type of description : values: See Data Definition- description_type (normal , extended).
  stock_info_v2 (object): <p>new stock object<br /></p>
    summary_info (object): <p>stock summary info<br /></p>
      total_reserved_stock (int32): <p>Stock reserved for promotion.</p><p><br /></p><p>Note: For SIP P Item, will return the total reserved stock for P Ite
      total_available_stock (int32): <p>total available stock</p>
    seller_stock (object[]): <p>seller stock<br /></p>
      location_id (string): <p>location id<br /></p>
      stock (int32): <p>stock in the current warehouse<br /></p>
      if_saleable (boolean): <p>To return if the stock of the location id is saleable<br /></p>
    shopee_stock (object[]): <p>shopee stock<br /></p>
      location_id (string): <p>location id</p>
      stock (int32): <p>stock in the current warehouse</p>
    advance_stock (object): <p>Only for PH/VN/ID/MY local selected shops.</p>
      sellable_advance_stock (int32): <p>Refers to Advance Fulfillment&nbsp;stock that Seller has shipped out and is available&nbsp;to be used to fulfill an o
      in_transit_advance_stock (int32): <p>Refers to Advance Fulfillment stock that seller has shipped out and is still in transit and unavailable to be used to

## Response Sample

```json
{
    "error": "-",
    "message": "-",
    "warning": "-",
    "request_id": "7b9da0c6926642199c33ee9dd3a266f5",
    "response": {
        "item_list": [
            {
                "item_id": 34002,
                "category_id": 14646,
                "item_name": "seller discount",
                "description": "first product 001first product",
                "item_sku": "-",
                "create_time": 1600572637,
                "update_time": 1600572640,
                "attribute_list": [
                    {
                        "attribute_id": 4811,
                        "original_attribute_name": "Brand: L2 Default [14644]",
                        "is_mandatory": true,
                        "attribute_value_list": [
                            {
                                "value_id": 0,
                                "original_value_name": "Default",
                                "value_unit": "g"
                            }
                        ]
                    }
                ],
                "price_info": [
                    {
                        "currency": "SGD",
                        "original_price": 122.02,
                        "current_price": 122.02,
                        "inflated_price_of_original_price": 222.02,
                        "inflated_price_of_current_price": 111.02,
                        "sip_item_price": 100.02,
                        "sip_item_price_source": "auto"
                    }
                ],
                "image": {
                    "image_url_list": [
                        "-"
                    ],
                    "image_id_list": [
                        "-"
                    ]
                },
                "weight": "10.02",
                "dimension": {
                    "package_length": 11,
                    "package_width": 12,
                    "package_height": 13
                },
                "logistic_info": [
                    {
                        "logistic_id": 80012,
                        "logistic_name": "-",
                        "enabled": true,
                        "shipping_fee": 5.02,
                        "size_id": 0,
                        "is_free": true,
                        "estimated_shipping_fee": 4.02
                    }
                ],
                "pre_order": {
                    "is_pre_order": true,
                    "days_to_ship": 3
                },
                "wholesales": [
                    {
                        "min_count": 1,
                        "max_count": 2,
                        "unit_price": 4.02,
                        "inflated_price_of_unit_price": 5.02
                    }
                ],
                "condition": "NEW/USED",
                "size_chart": "-",
                "item_status": "NORMAL",
                "deboost": "false",
                "has_model": false,
                "default_model_id":13123,
                "promotion_id": 13123,
                "video_info": [
                    {
                        "video_url": "-",
                        "thumbnail_url": "-",
                        "duration": 0
                    }
                ],
                "brand": {
                    "brand_id": 123,
                    "original_brand_name": "nike"
                },
                "item_dangerous": 0,
                "complaint_policy": {
                    "warranty_time": " ONE_YEAR",
                    "exclude_entrepreneur_warranty": true,
                    "complaint_address_id": 0,
                    "additional_information": "-"
                },
                "tax_info": {
                    "ncm": "-",
                    "diff_state_cfop": "-",
                    "csosn": "-",
                    "origin": "-",
                    "cest": "-",
                    "measure_unit": "-",
                    "invoice_option": "-",
                    "vat_rate": "-",
                    "hs_code": "-",
                    "tax_code": "-"
                },
                "description_info": {
                    "extended_description": {
                        "field_list": [
                            {
                                "field_type": "-",
                                "text": "-",
                                "image_info": {
                                    "image_id": "-",
                                    "image_url": "-"
                                }
                            }
                        ]
                    }
                },
                "description_type": "-",
                "stock_info_v2": {
                    "summary_info": {
                        "total_reserved_stock": 100,
                        "total_available_stock": 100
                    },
                    "seller_stock": [
                        {
                            "location_id": "-",
                            "stock": 10
                        }
                    ],
                    "shopee_stock": [
                        {
                            "location_id": "-",
                            "stock": 0
                        }
                    ]
                }
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_item_base_info?timestamp=timestamp&sign=sign&shop_id=shop_id&need_tax_info=true&item_id_list=[34001 34002]&partner_id=partner_id&need_complaint_policy=true&access_token=access_token")
.asString();
```
