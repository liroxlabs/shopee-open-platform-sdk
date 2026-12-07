# v2.product.get_model_list

method: GET  path: /api/v2/product/get_model_list

## Request Parameters

- item_id (int64) REQUIRED
  sample: 178312
  desc: The ID of the item

## Response Parameters

message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  tier_variation (object[]): Variation config of item.
    option_list (object[]): Option list.
      option (string): Option name.
      image (object): 
        image_id (string): Id of image
        image_url (string): Url of image.
    name (string): Variation name.
  model (object[]): Model list.
    price_info (object[]): <p>Price info.</p><p>For&nbsp;<b><font color="#c24f4a">SG/MY/BR/MX/PL/ES/AR</font></b> seller:&nbsp;Sellers can set the 
      currency (string): <p>Currency for the item price.</p>
      current_price (float): Current price of item.
      original_price (float): Original price of item.
      inflated_price_of_original_price (float): Original price of item after tax.
      inflated_price_of_current_price (float): Current price of item after tax.
      sip_item_price (float): <p>SIP item price. If item is from SIP primary shop, this field will be returned.</p>
      sip_item_price_source (string): <p>SIP item price source, could be manual or auto.If item is from SIP primary shop, this field will be returned.</p>
      sip_item_price_currency (string): <p>The currency of sip_item_price.If item is from SIP primary shop, this field will be returned.<br /></p>
      local_price (float): <p>The original price multiplied by the local adjustment rate equals the local price. The local price is denominated in 
      local_promotion_price (float): <p>During the promotion period, the CB price is multiplied by the local adjustment rate. Once the promotion starts, the 
    model_id (int64): Model ID.
    tier_index (int32[]): Tier index of this model.
    promotion_id (uint64): Current promotion ID of this model.
    has_promotion (boolean): <p>Indicates whether the model is currently under any ongoing promotion.</p><p>  </p><p><br /></p>
    model_sku (string): SKU of this model. the length should be under 100.
    model_status (string): <p>The model status. Should be&nbsp;MODEL_NORMAL or&nbsp;MODEL_UNAVAILABLE.&nbsp;MODEL_NORMAL models can be sold on the 
    pre_order (object): (Only whitelisted users can use)
      is_pre_order (boolean): Pre-order.
      days_to_ship (int32): The days to ship.
    stock_info_v2 (object): <p>new stock info.<br /></p><p>Please check this FAQ for more detail:&nbsp;<a href="https://open.shopee.com/faq?top=162&
      summary_info (object): <p>stock summary Info<br /></p>
        total_reserved_stock (int32): <p>Stock reserved for promotion.<br /></p><p><br /></p><p>Note: For SIP P Item, will return the total reserved stock for
        total_available_stock (int32): <p>Stock can be sold currently<br /></p>
      seller_stock (object[]): <p>Seller-managed stock<br /></p>
        location_id (string): <p>location id<br /></p>
        stock (int32): <p>stock in the current warehouse<br /></p>
        if_saleable (boolean): <p>To return if the stock of the location id is saleable<br /></p>
      shopee_stock (object[]): <p>Shopee warehouse stock<br /></p>
        location_id (string): <p>location id<br /></p>
        stock (string): <p>stock<br /></p>
      advance_stock (object): <p>Only for PH/VN/ID/MY local selected shops.</p>
        sellable_advance_stock (int32): <p>Refers to Advance Fulfillment&nbsp;stock that Seller has shipped out and is available&nbsp;to be used to fulfill an o
        in_transit_advance_stock (int32): <p>Refers to Advance Fulfillment stock that seller has shipped out and is still in transit and unavailable to be used to
    gtin_code (string): <p><b><font color="#c24f4a">(Only TW seller and BR local seller available)</font></b> gtin code.</p>
    weight (string): <p>The weight of this model, the unit is KG.</p><p>If don't set the weight of this model, will use the weight of item by
    dimension (object): <p>The dimension of this model.</p><p>If don't set the dimension of this model, will use the dimension of item by defaul
      package_height (int32): <p>The height of package for this model, the unit is CM.<br /></p>
      package_length (int32): <p>The length of package for this model, the unit is CM.<br /></p>
      package_width (int32): <p>The width of package for this model, the unit is CM.<br /></p>
    is_fulfillment_by_shopee (boolean): <p>whether model is fulfillment by shopee</p>
    ssp_id (int64): <p>The ID of the Standardized Shop Product (SSP) to associate with the default model of the new item. The value must be 
    cssp_id (int64): <p>The ID of the country-specific Standardized Shop Product (CSSP) to associate with the default model of the new item. 
  standardise_tier_variation (object[]): <p>Standardise Variation config of item.<br /></p>
    variation_id (int64): <p>Standardise Variation ID<br /></p>
    variation_name (string): <p>Standardise Variation Name<br /></p>
    variation_group_id (int64): <p>Standardise Variation Group ID<br /></p>
    variation_option_list (object[]): <p>Standardise Variation Option List<br /></p>
      variation_option_id (int64): <p>Standardise Option ID<br /></p>
      variation_option_name (string): <p>Standardise Option Name<br /></p>
      image_id (string): <p>ID of image<br /></p>
      image_url (string): <p>URL of image<br /></p>
error (string): Indicate error type if hit error. Empty if no error happened.

## Response Sample

```json
{
	"message": "-",
	"warning": "-",
	"request_id": "75c2b01e50764cec8cfdc61e75c1f26d",
	"response": {
		"tier_variation": [
			{
				"option_list": [
					{
						"option": "testsku1",
						"image": {
							"image_id": "-",
							"image_url": "-"
						}
					}
				],
				"name": "-"
			}
		],
		"model": [
			{
				"price_info": [
					{
						"currency": "TWD",
						"current_price": 100,
						"original_price": 100,
						"inflated_price_of_original_price": 100,
						"inflated_price_of_current_price": 100,
						"sip_item_price": 100,
						"sip_item_price_source": "manual",
						"sip_item_price_currency": "CNY"
					}
				],
				"model_sku": "blue bag",
				"model_status": "MODEL_NORMAL",
				"pre_order": {
					"is_pre_order": false,
					"days_to_ship": 3
				},
				"stock_info_v2": {
					"summary_info": {
						"total_reserved_stock": 0,
						"total_available_stock": 0
					},
					"seller_stock": [
						{
							"location_id": "-",
							"stock": 0,
							"if_saleable": true
						}
					],
					"shopee_stock": [
						{
							"location_id": "-",
							"stock": "-"
						}
					]
				},
				"gtin_code": "-",
				"weight": "1.1",
                                "dimension": {
                                    "package_height": 11,
                                    "package_length": 11,
                                    "package_width": 11
                },
			}
		],
		"standardise_tier_variation": [
			{
				"variation_name": "-",
				"variation_option_list": [
					{
						"variation_option_name": "-",
						"image_id": "-",
						"image_url": "-"
					}
				]
			}
		]
	},
	"error": "-"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_model_list?access_token=access_token&item_id=178312&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
