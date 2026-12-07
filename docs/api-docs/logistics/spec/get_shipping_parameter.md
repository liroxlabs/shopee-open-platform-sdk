# v2.logistics.get_shipping_parameter

method: GET  path: /api/v2/logistics/get_shipping_parameter

## Request Parameters

- order_sn (string) REQUIRED
  sample: 201214JASXYXY6
  desc: Shopee's unique identifier for an order.
- package_number (string) REQUIRED
  sample: OFG134731496217591
  desc: <p>Shopee's unique identifier for the package under an order. You should't fill the field with empty string when there is't a package number.<br /></p

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  info_needed (object): The parameters required based on each specific order to Init. Must use the fields included under info_needed to call Ini
    dropoff (string[]): Could contain 'branch_id', 'sender_real_name' or 'tracking_no'. If it contains 'branch_id', choose one to Init. If it co
    pickup (string[]): <p>Could contain 'address_id' and 'pickup_time_id'. Choose one address_id and its corresponding pickup_time_id to Init. 
    non_integrated (string[]): Could contain 'tracking_no'. If it contains 'tracking_no', should manually input these values in Init API. If it has emp
  dropoff (object): Logistics information for dropoff mode order.
    branch_list (object[]): List of available dropoff branches info.
      branch_id (int): The identity of logistics branch.
      region (string): The region of specify address.
      state (string): The state of specify address.
      city (string): The city of specify address.
      address (string): The address description of specify address.
      zipcode (string): The zipcode of specify address.
      district (string): The district of specify address.
      town (string): The town of specify address.
    slug_list (object[]): List of available TW 3PL drop-off partners.
      slug (string): The identity of slug.
      slug_name (string): The name of slug.
  pickup (object): Logistics information for pickup mode order.
    address_list (object[]): List of available pickup address info.
      address_id (int64): The identity of address.
      region (string): The region of specify address.
      state (string): The state of specify address.
      city (string): The city of specify address.
      district (string): The district of specify address.
      town (string): The town of specify address.
      address (string): The address description of specify address.
      zipcode (string): The zipcode of specify address.
      address_flag (string[]): <p>The flag of shop address, applicable values: default_address, pickup_address, return_address, current_address(only fo
      time_slot_list (object[]): <p>List of pickup_time information corresponding to the address_id.</p><p><br /></p><p>Some logistics channels may not r
        date (timestamp): The date of pickup time. In timestamp.
        time_text (string): The text description of pickup time. Only applicable for certain channels.
        pickup_time_id (string): The identity of pickuptime.
        flags (string[]): <p>This field will have the value <font color="#c24f4a"><b>“recommended”</b></font> for the time slot that Shopee sugges

## Response Sample

```json
{
    "error": "",
    "message": "",
    "response": {
        "info_needed": {
            "dropoff": [],
            "pickup": [
                "address_id",
                "pickup_time_id"
            ]
        },
        "dropoff": null,
        "pickup": {
            "address_list": [
                {
                    "address_id": 123,
                    "region": "SG",
                    "state": "",
                    "city": "",
                    "district": "",
                    "town": "",
                    "address": "",
                    "zipcode": "40009",
                    "address_flag": [
                        "default_address",
                        "pickup_address",
                        "return_address"
                    ],
                    "time_slot_list": null
                },
                {
                    "address_id": 234,
                    "region": "SG",
                    "state": "",
                    "city": "",
                    "district": "",
                    "town": "",
                    "address": "hhh, #34",
                    "zipcode": "xxx",
                    "address_flag": [],
                    "time_slot_list": null
                }
            ]
        }
    },
    "request_id": "2880a5a28510424eaa3288fd941fae2c"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/logistics/get_shipping_parameter?access_token=access_token&timestamp=timestamp&sign=sign&shop_id=shop_id&partner_id=partner_id&order_sn=201214JASXYXY6")
.asString();
```
