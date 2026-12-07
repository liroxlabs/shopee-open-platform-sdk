# v2.logistics.get_address_list

method: GET  path: /api/v2/logistics/get_address_list

## Request Parameters


## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  show_pickup_address (boolean): Show pickup address or not.
  address_list (object[]): The address list of you shop
    address_id (int64): The identity of address.
    region (string): The region of specify address.
    state (string): The state of specify address.
    city (string): The city of specify address.
    address (string): The address description of specify address.
    zipcode (string): The zipcode of specify address.
    district (string): The district of specify address.
    town (string): The town of specify address.
    address_type (string[]): <p>The flag of shop address.Available values: DEFAULT_ADDRESS, PICK_UP_ADDRESS, RETURN_ADDRESS, INBOUND_PICKUP_ADDRESS.<

## Response Sample

```json
{
    "error": "",
    "message": "",
    "response": {
        "show_pickup_address": false,
        "address_list": [
            {
                "address_id": 1173,
                "region": "TH",
                "state": "จังหวัดกาฬสินธุ์",
                "city": "อำเภอห้วยผึ้ง",
                "address": "unit 1, building 2",
                "zipcode": "46240",
                "district": "",
                "town": "",
                "address_type": []
            },
            {
                "address_id": 1191,
                "region": "TH",
                "state": "จังหวัดชลบุรี",
                "city": "อำเภอเกาะสีชัง",
                "address": "unit 123",
                "zipcode": "20120",
                "district": "",
                "town": "",
                "address_type": [
                    "PICK_UP_ADDRESS",
                    "RETURN_ADDRESS"
                ]
            },
            {
                "address_id": 1238,
                "region": "TH",
                "state": "จังหวัดชลบุรี",
                "city": "อำเภอพานทอง",
                "address": "2312312313",
                "zipcode": "12323",
                "district": "",
                "town": "",
                "address_type": []
            }
        ]
    },
    "request_id": "675015f4f59943a39f2f69c22da431f8"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/logistics/get_address_list?partner_id=partner_id&sign=sign&access_token=access_token&timestamp=timestamp&shop_id=shop_id")
.asString();
```
