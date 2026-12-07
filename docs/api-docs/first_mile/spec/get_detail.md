# v2.first_mile.get_detail

method: GET  path: /api/v2/first_mile/get_detail

## Request Parameters

- first_mile_tracking_number (string) REQUIRED
  sample: CNF731738838434210105
  desc: The first mile tracking number.
- cursor (string) REQUIRED
  sample: ""
  desc: Specifies the starting entry of data to return in the current call. Default is "". If data is more than one page, the offset can be some entry to star

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  logistics_channel_id (int): The identity of logistic channel.
  first_mile_tracking_number (string): The first-mile tracking number.
  shipment_method (string): The shipment method for bound orders, should be pickup or dropoff.
  status (string): <p>The logistics status for first-mile tracking number. Status could be: NOT_AVAILABLE,ORDER_CREATED,PICKED_UP,DELIVERED
  declare_date (string): The specified delivery date.
  more (boolean): This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to chec
  order_list (object[]): The list of order.
    order_sn (string): Shopee's unique identifier for an order.
    package_number (string): Shopee's unique identifier for the package under an order.
    sls_tracking_number (string): The tracking number of SLS for orders/forders.
    pick_up_done (boolean): Use this filed to indicate whether the order has been picked up by carrier.
    arrived_transit_warehouse (boolean): Use this filed to indicate whether the order has arrived at transit warehouse.
  next_cursor (string): If more is true, you should pass the next_cursor in the next request as cursor. The value of next_cursor will be empty s

## Response Sample

```json
{
    "request_id": "KJRsHFgoobrFfXkoglPDnfKbjXxtRrRX",
    "error": "",
    "message": "",
    "response": {
        "first_mile_tracking_number": "CNF731738838434210105",
        "shipment_method": "pickup",
        "logistics_channel_id": 813,
        "status": "PICKED_UP",
        "declare_date": "2020-05-19",
        "order_list": [
            {
                "order_sn": "20012328KKGVR0",
                "package_number": "25333320394471234567",
                "sls_tracking_number": "TW211342705212345",
                "pick_up_done": false,
                "arrived_transit_warehouse": false
            }
        ],
        "more": false,
        "next_cursor": ""
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/first_mile/get_detail?access_token=access_token&cursor=%22%22&first_mile_tracking_number=CNF731738838434210105&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
