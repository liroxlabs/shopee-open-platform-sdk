# v2.first_mile.get_transit_warehouse_list

method: GET  path: /api/v2/first_mile/get_transit_warehouse_list

## Request Parameters

- region (string) REQUIRED
  sample: CN
  desc: <p>Use this field to specify the region you want to ship parcel. Available value:&nbsp;CN.</p>
- shipment_method (string) REQUIRED
  sample: pickup
  desc: <p>Use this field to specify the shipment method you want to ship parcel. Available value:&nbsp;pickup, dropoff, self_deliver, courier_delivery.</p><p

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  transit_warehouse_list (object[]): 
    warehouse_id (string): <p>The identity of transit warehouse.<br /></p>
    warehouse_name_en (string): <p>The name of transit warehouse in English.<br /></p>
    warehouse_name_cn (string): <p>The name of transit warehouse in Chinese.<br /></p>
    warehouse_type (int32): <p>Warehouse type:&nbsp;</p><p>0 = normal warehouse</p><p>1 = vendor warehouse</p><p><br /></p><p>Note: Only when shipme

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "317a860d2481e13608bce6ecdedcbf00:040000072c02e6ec:0300023fec684eac",
    "response": {
        "transit_warehouse_list": [
            {
                "warehouse_id": "ECP03",
                "warehouse_name_en": "Shopee Quanzhou Transit Warehouse",
                "warehouse_name_cn": "Shopee泉州仓",
                "warehouse_type": 0
            },
            {
                "warehouse_id": "ECP04",
                "warehouse_name_en": "Shopee Yiwu Transit Warehouse",
                "warehouse_name_cn": "Shopee义乌仓",
                "warehouse_type": 0
            },
            {
                "warehouse_id": "TWGZ",
                "warehouse_name_en": "Shopee Guangzhou Transit Warehouse",
                "warehouse_name_cn": "Shopee广州仓",
                "warehouse_type": 0
            },
            {
                "warehouse_id": "TWHZ",
                "warehouse_name_en": "Shopee Huizhou Transit Warehouse",
                "warehouse_name_cn": "Shopee惠州仓",
                "warehouse_type": 0
            },
            {
                "warehouse_id": "TWJN",
                "warehouse_name_en": "Shopee North china Front TWS",
                "warehouse_name_cn": "Shopee华北前置仓",
                "warehouse_type": 0
            },
            {
                "warehouse_id": "TWNN",
                "warehouse_name_en": "Shopee Nanning Transit Warehouse",
                "warehouse_name_cn": "Shopee南宁仓",
                "warehouse_type": 0
            },
            {
                "warehouse_id": "TWNS",
                "warehouse_name_en": "Shopee Nanning Transit Warehouse",
                "warehouse_name_cn": "Shopee南宁仓",
                "warehouse_type": 0
            },
            {
                "warehouse_id": "TWS01",
                "warehouse_name_en": "Shopee Shenzhen Transit Warehouse",
                "warehouse_name_cn": "Shopee深圳仓",
                "warehouse_type": 0
            },
            {
                "warehouse_id": "TWS02",
                "warehouse_name_en": "Shopee HongKong Transit Warehouse",
                "warehouse_name_cn": "Shopee香港仓",
                "warehouse_type": 0
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/first_mile/get_transit_warehouse_list?access_token=access_token&partner_id=partner_id&region=CN&shipment_method=pickup&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
