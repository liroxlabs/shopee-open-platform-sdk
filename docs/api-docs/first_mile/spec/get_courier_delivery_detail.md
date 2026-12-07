# v2.first_mile.get_courier_delivery_detail

method: GET  path: /api/v2/first_mile/get_courier_delivery_detail

## Request Parameters

- binding_id (string) REQUIRED
  sample: DCN249237197572VU
  desc: <p>Binding ID</p>
- cursor (string) REQUIRED
  sample: ""
  desc: <p>Specifies the starting entry of data to return in the current call. Default is "". If data is more than one page, the offset can be some entry to s
- page_size (int64) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  binding_id (string): <p>Binding ID<br /></p>
  first_mile_tracking_number (string): <p>The first mile tracking number.<br /></p>
  status (string): <p>The logistics status for first-mile tracking number. Status could be:<br />CANCELED<br />CANCELING<br />DELIVERED<br 
  declare_date (string): <p>The specified delivery date.</p>
  more (boolean): <p>This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to c
  next_cursor (string): <p>If more is true, you should pass the next_cursor in the next request as cursor. The value of next_cursor will be empt
  order_list (object[]): 
    order_sn (string): <p>Shopee's unique identifier for an order.<br /></p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.<br /></p>
    sls_tracking_number (string): <p>The tracking number of SLS for orders/forders.<br /></p>
    pick_up_done (boolean): <p>Use this filed to indicate whether the order has been picked up by carrier.<br /></p>
    arrived_transit_warehouse (boolean): <p>Use this filed to indicate whether the order has arrived at transit warehouse.<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "317a860d2521de21d4bc5741129c0b00:04000077b1103060:030002321ac1f301",
    "response": {
        "binding_id": "DCN249237197572VU",
        "declare_date": "2024-10-18",
        "first_mile_tracking_number": "ZJS1729224232",
        "more": false,
        "next_cursor": "",
        "order_list": [
            {
                "arrived_transit_warehouse": false,
                "order_sn": "2410106R6X5Q85",
                "package_number": "OFG182232162204802",
                "pick_up_done": false,
                "sls_tracking_number": "SG246207786489JU"
            },
            {
                "arrived_transit_warehouse": false,
                "order_sn": "2410106R64DKEU",
                "package_number": "OFG182232134204369",
                "pick_up_done": false,
                "sls_tracking_number": "SG247643248250PU"
            }
        ],
        "status": "ORDER_RECEIVED"
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/first_mile/get_courier_delivery_detail?access_token=access_token&binding_id=DCN249237197572VU&cursor=%22%22&page_size=10&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
