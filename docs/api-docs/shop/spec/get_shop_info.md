# v2.shop.get_shop_info

method: GET  path: /api/v2/shop/get_shop_info

## Request Parameters


## Response Parameters

shop_name (string): Name of the shop.
region (string): Shop's area.
status (string): <p>Applicable status: <b>BANNED</b>, <b>FROZEN</b>, <b>NORMAL</b>.</p>
sip_affi_shops (object[]): SIP affiliate shops info list.If you request for SIP primary shop,this field will be returned, if you request for SIP af
  affi_shop_id (int64): Affiliate shop's id.
  region (string): Affiliate Shop's area.
is_cb (boolean): Use this filed to indicate whether the shop is a cross-border shop.
request_id (string): The identifier for an API request for error tracking.
auth_time (timestamp): The timestamp when the shop was authorized to the partner.
expire_time (timestamp): Use this field to indicate the expiration date for shop authorization.
is_sip (boolean): This filed will return "true" when SIP primary shop or affiliate shop calls
is_upgraded_cbsc (boolean): <p>Use this filed to indicate whether this merchant is upgraded to CBSC, including CNSC and KRSC.<br /></p>
merchant_id (int64): <p>Shopee’s unique identifier for a merchant. If the shop won't under any merchant, then the value will be null.<br /></
shop_fulfillment_flag (string): <p>Use this field to indicate the fulfillment type of current shop, the applicable values:&nbsp;</p><p><b><br /></b></p>
is_main_shop (boolean): <p>Identifies if the current shop is a Local Shop linked to Cross Border Direct Shop.</p>
is_direct_shop (boolean): <p>Identifies if the current shop is a Cross Border Direct Shop.</p>
linked_main_shop_id (int64): <p>Returns the Shop ID of the Local Shop linked to the Cross Border Direct Shop.</p>
linked_direct_shop_list (object[]): <p>Returns the list of Cross Border Direct Shops linked to the Local Shop.</p>
  direct_shop_id (int64): <p>Shop ID of the Cross Border Direct Shop.</p>
  direct_shop_region (string): <p>Shop Region of the Cross Border Direct Shop.</p>
is_one_awb (boolean): <p>Use this filed to indicate if the shop is in 1-AWB whitelist.&nbsp;</p><p><br /></p><p>If is_one_awb return true, ple
is_mart_shop (boolean): <p>Indicates whether the current shop is a Mart Shop.<br /></p>
is_outlet_shop (boolean): <p>Indicates whether the current shop is an Outlet Shop.<br /></p>
mart_shop_id (int64): <p>(Only returned when requesting an Outlet Shop) Refers to the Mart Shop ID this Outlet belongs to.<br /></p>
outlet_shop_info_list (object[]): <p>(Only returned when requesting a Mart Shop) List of Outlet Shop IDs under this Mart Shop.<br /></p>
  outlet_shop_id (int64): <p>Shop ID of the Outlet Shop.</p>
mart_outlet_structure_type (string): <p>(Only returned when requesting a Mart or Outlet Shop)<br /></p><p><span style="font-size:14px;">Indicates the structu

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f3314a5c09fbf56b4649990b01",
    "auth_time": 1741944925,
    "expire_time": 1773503999,
    "shop_name": "mysipuat",
    "region": "MY",
    "status": "NORMAL",
    "shop_fulfillment_flag": "Others",
    "is_cb": false,
    "is_upgraded_cbsc": false,
    "merchant_id": null,
    "is_sip": true,
    "sip_affi_shops": [

    ],
    "is_main_shop": true,
    "is_direct_shop": false,
    "linked_direct_shop_list": [
        {
            "direct_shop_id": 223009454,
            "direct_shop_region": "SG"
        }
    ],
    "linked_main_shop_id": 0
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/shop/get_shop_info?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
