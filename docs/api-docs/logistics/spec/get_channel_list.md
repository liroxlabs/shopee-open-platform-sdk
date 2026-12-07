# v2.logistics.get_channel_list

method: GET  path: /api/v2/logistics/get_channel_list

## Request Parameters


## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  logistics_channel_list (object[]): The list of logistics channel.
    logistics_channel_id (int64): The identity of logistic channel.
    logistics_channel_name (string): The name of logistic channel.
    cod_enabled (boolean): This is to indicate whether this logistic channel supports COD
    enabled (boolean): Whether this logistic channel is enabled on shop level.
    fee_type (string): <p>SIZE_SELECTION</p><p>SIZE_INPUT</p><p>FIXED_DEFAULT_PRICE</p><p>CUSTOM_PRICE<br /></p>
    size_list (object[]): Only for fee_type is SIZE_SELECTION
      size_id (string): The identity of size.
      name (string): The name of size.
      default_price (float): The pre-defined shipping fee for the specific size.
    weight_limit (object): The weight limit for this logistic channel.
      item_max_weight (float): The max weight for an item on this logistic channel.If the value is 0 or null, that means there is no limit.
      item_min_weight (float): The min weight for an item on this logistic channel. If the value is 0 or null, that means there is no limit.
    item_max_dimension (object): The dimension limit for this logistic channel.
      height (float): The max height limit.
      width (float): The max width limit.
      length (float): The max length limit.
      unit (string): The unit for the limit.
      dimension_sum (float): The sum of the item's dimension
    volume_limit (object): The limit of item volume.
      item_max_volume (float): The max volume for an item on this logistic channel.If the value is 0 or null, that means there is no limit for the item
      item_min_volume (float): The min volume for an item on this logistic channel. If the value is 0 or null, that means there is no limit for the ite
    logistics_description (string): For checkout channels, this field indicates its corresponding fulfillment channels.
    force_enable (boolean): Indicates whether the logistic channel is force enabled on Shop Level. If true, sellers cannot close this channel.
    mask_channel_id (int64): Indicate the parent logistic channel ID. If it’s 0, it indicates the channel is a checkout(masked) channel; if it’s not 
    block_seller_cover_shipping_fee (boolean): <p>Indicate whether the channel is blocked to use seller cover shipping fee function.<br /></p><p>if the channel does no
    support_cross_border (boolean): <p>Indicate whether this channel support cross border shipping.<br /></p>
    seller_logistic_has_configuration (boolean): <p>Indicate If seller has set the Seller logistics configuration if set will return true, otherwise it will return false
    logistics_capability (object): <p>The capability of one logistic channel.</p>
      seller_logistics (boolean): <p>Indicate If it's a Seller logistics channel, if it's a Seller logistics channel will return true, otherwise it will r
    preprint (boolean): <p>Indicate whether this channel support pre-print AWB</p>
    service_type_identifier (string): <p>This parameter specifies the delivery service type of logistics channel. Applicable values:&nbsp;</p><p>- instant</p>
    auto_call_driver_setting (object): 
      auto_call_driver_eligible (boolean): <p>Indicate whether this channel is eligible for Auto Call Driver.</p>
      auto_call_driver_enabled (boolean): <p>Indicate whether Auto Call Driver is currently enabled for this channel</p>
      preparation_time (int32): <p>The current valid preparation time for this channel, in minutes.</p>
      preparation_time_limit (object): <p>The preparation time range allowed for this channel.<br /><br /></p><p>Note: When calling v2.logistics.update_channel
        min_preparation_time (int32): <p>The minimum allowable preparation time, in minutes.</p>
        max_preparation_time (int32): <p>The maximum allowable preparation time, in minutes.</p>
    support_pause (boolean): <p>Indicates whether this channel supports the pause operation (Pausing allows the shop to temporarily prevent buyers fr
    compulsory_channel (boolean): <p>Indicates if the channel is compulsory. If the value is true, at least one such channel must be enabled.</p>
    channel_relation_rules (object[]): <p>Indicate the related rules &amp; channels of this logistic channel.</p>
      related_enabled_channels (int64[]): <p>Channels that will be auto-enabled in the same request if this channel is enabled.</p>
      related_dependent_block_channels (int64[]): <p>Channels that must be disabled before or while disabling this parent channel.</p>

## Response Sample

```json
{
  "error": "",
  "message": "",
  "request_id": "686fe13cb4c852300e2bf0c5d7527021",
  "response": {
    "logistics_channel_list": [
      {
        "block_seller_cover_shipping_fee": false,
        "cod_enabled": true,
        "enabled": true,
        "fee_type": "SIZE_INPUT",
        "force_enable": false,
        "item_max_dimension": {
          "dimension_sum": 90,
          "height": 30,
          "length": 30,
          "unit": "cm",
          "width": 30
        },
        "logistics_capability": {
          "seller_logistics": false
        },
        "logistics_channel_id": 40029,
        "logistics_channel_name": "Shopee Self Pick-up",
        "logistics_description": "Shopee Self Collect operating hours are from Monday to Sunday, 9AM to 9PM (could varied by Collect)<br>Enable buyer to pick up their parcels at their convenient time and get parcels early.<br>You will have 7 days to collect once parcels arrive at selected Xpress Collect.<br>Shopee Xpress will notify by push notification and SMS or you can also check parcel status at in-app My Order page.\nShopee currently offer Free Shipping for buyer self collect option<br>You can find the Xpress Collect location near you in the Shopee Xpress Collect website<br>Please remember to bring your personal ID (same as the account buyer name) upon self collect for non- Cash of Delivery order.",
        "mask_channel_id": 0,
        "seller_logistic_has_configuration": null,
        "size_list": [],
        "support_cross_border": false,
        "volume_limit": {
          "item_max_volume": 0,
          "item_min_volume": 0
        },
        "weight_limit": {
          "item_max_weight": 5,
          "item_min_weight": 0
        },
        "support_pause": false
      },
      {
        "block_seller_cover_shipping_fee": false,
        "cod_enabled": true,
        "enabled": false,
        "fee_type": "SIZE_INPUT",
        "force_enable": false,
        "item_max_dimension": {
          "dimension_sum": 0,
          "height": 0,
          "length": 0,
          "unit": "UNKNOWN",
          "width": 0
        },
        "logistics_capability": {
          "seller_logistics": false
        },
        "logistics_channel_id": 4002,
        "logistics_channel_name": "Sulit Local",
        "logistics_description": "",
        "mask_channel_id": 0,
        "seller_logistic_has_configuration": null,
        "size_list": [],
        "support_cross_border": false,
        "volume_limit": {
          "item_max_volume": 0,
          "item_min_volume": 0
        },
        "weight_limit": {
          "item_max_weight": 0,
          "item_min_weight": 0
        },
        "support_pause": false
      },
      {
        "block_seller_cover_shipping_fee": false,
        "cod_enabled": true,
        "enabled": true,
        "fee_type": "SIZE_INPUT",
        "force_enable": false,
        "item_max_dimension": {
          "dimension_sum": 0,
          "height": 0,
          "length": 0,
          "unit": "UNKNOWN",
          "width": 0
        },
        "logistics_capability": {
          "seller_logistics": false
        },
        "logistics_channel_id": 4000,
        "logistics_channel_name": "Standard Local",
        "logistics_description": "",
        "mask_channel_id": 0,
        "seller_logistic_has_configuration": null,
        "size_list": [],
        "support_cross_border": false,
        "volume_limit": {
          "item_max_volume": 0,
          "item_min_volume": 0
        },
        "weight_limit": {
          "item_max_weight": 0,
          "item_min_weight": 0
        },
        "support_pause": false
      },
      {
        "block_seller_cover_shipping_fee": false,
        "cod_enabled": true,
        "enabled": true,
        "fee_type": "SIZE_INPUT",
        "force_enable": false,
        "item_max_dimension": {
          "dimension_sum": 0,
          "height": 150,
          "length": 150,
          "unit": "cm",
          "width": 150
        },
        "logistics_capability": {
          "seller_logistics": false
        },
        "logistics_channel_id": 40018,
        "logistics_channel_name": "J&T Express",
        "logistics_description": "J&T branches operating hours are from Monday to Sunday, 9:00 AM to 5:00 PM\nEnable this channel to offer <a href=\"https://seller.shopee.ph/edu/article/1443\" target=\"_blank\">Free Shipping</a> to your buyers.<br><br>\nMaximum dimensions in centimeters (length x width x height): 150 cm x 150 cm x 150 cm\nMaximum weight in kilograms: 30 kg<br><br>\nYou need to provide your own packaging and shipping label/air waybill (AWB) on A6 size sticker paper. Air waybills (AWB) can be printed through Seller Centre upon arrangement of pickup.<br><br>\nYou can schedule pickup with J&T Express via Shopee app or Seller Centre.\nBooking cut-off time for <a href=\"https://seller.shopee.ph/edu/article/3848\" target=\"_blank\">same-day pickup:</a> 10:00 AM<br><br>\nYou can also drop off your parcels at any J&T Express participating branches stated in the <a href=\"http://www.jtexpress.ph/\" target=\"_blank\">J&T Express website.</a><br><br>\nBuyers can return parcels to sellers via integrated <a href=\"https://seller.shopee.ph/edu/article/5735\" target=\"_blank\">J&T Express Drop-off service.</a> This service is available in all participating J&T Express branches nationwide.",
        "mask_channel_id": 4000,
        "seller_logistic_has_configuration": null,
        "size_list": [],
        "support_cross_border": false,
        "volume_limit": {
          "item_max_volume": 0,
          "item_min_volume": 0
        },
        "weight_limit": {
          "item_max_weight": 50,
          "item_min_weight": 0
        },
        "support_pause": true
      },
      {
        "block_seller_cover_shipping_fee": false,
        "cod_enabled": true,
        "enabled": false,
        "fee_type": "SIZE_INPUT",
        "force_enable": false,
        "item_max_dimension": {
          "dimension_sum": 300,
          "height": 150,
          "length": 150,
          "unit": "cm",
          "width": 150
        },
        "logistics_capability": {
          "seller_logistics": false
        },
        "logistics_channel_id": 40025,
        "logistics_channel_name": "Flash Express",
        "logistics_description": "<p>3pl Name: Flash Express Max Dimensions: 150 cm each side Max Actual Weight: 50kg Service Time: Monday to Sunday Pickup period - every day(including weekend and public holiday) 11am to 6pm Deliver period - every day(including weekend and public holiday) 9am to 6pm</p>",
        "mask_channel_id": 4000,
        "seller_logistic_has_configuration": null,
        "size_list": [],
        "support_cross_border": false,
        "volume_limit": {
          "item_max_volume": 0,
          "item_min_volume": 0
        },
        "weight_limit": {
          "item_max_weight": 50,
          "item_min_weight": 0
        }
      },
      {
        "block_seller_cover_shipping_fee": false,
        "cod_enabled": true,
        "enabled": false,
        "fee_type": "SIZE_INPUT",
        "force_enable": false,
        "item_max_dimension": {
          "dimension_sum": 0,
          "height": 150,
          "length": 150,
          "unit": "cm",
          "width": 150
        },
        "logistics_capability": {
          "seller_logistics": false
        },
        "logistics_channel_id": 40032,
        "logistics_channel_name": "YTO Express",
        "logistics_description": "",
        "mask_channel_id": 4002,
        "seller_logistic_has_configuration": null,
        "size_list": [],
        "support_cross_border": false,
        "volume_limit": {
          "item_max_volume": 0,
          "item_min_volume": 0
        },
        "weight_limit": {
          "item_max_weight": 80,
          "item_min_weight": 0
        },
        "support_pause": false
      }
    ]
  }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/logistics/get_channel_list?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
