# v2.logistics.get_mass_shipping_parameter

method: POST  path: /api/v2/logistics/get_mass_shipping_parameter

## Request Parameters

- logistics_channel_id (int64) REQUIRED
  sample: 50021
  desc: <p><font color="#c24f4a">The API can only batch request the shipping parameter for multiple packages under the same product_location_id and same logis
- product_location_id (string) REQUIRED
  sample: "VN0002BIZ"
  desc: <p><font color="#c24f4a">The API can only batch request the shipping parameter for multiple packages under the same product_location_id and same logis
- package_list (object[]) REQUIRED
  desc: <p>The list of packages you want to get shipping parameters. limit [1, 50].</p>
    - package_number (string) REQUIRED
      sample: ["OFG188728166212046"]
      desc: <p>Shopee's unique identifier for the package under an order. You shouldn't fill the field with empty string when there isn't a package number.</p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.&lt;path&gt;&lt;/path&gt;&lt;path&gt;&lt;/path&gt;<br
response (object): 
  info_needed (object): <p>The parameters required based on each specific order to Init. Must use the fields included under info_needed to call 
    dropoff (string[]): <p>Could contain 'branch_id', 'sender_real_name', or 'tracking_no'. If it contains 'branch_id', choose one to Init. If i
    pickup (string[]): <p>Could contain 'address_id' and 'pickup_time_id'. Choose one address_id and its corresponding pickup_time_id to Init. 
    non_integrated (string[]): <p>Could contain 'tracking_no'. If it contains 'tracking_no', should manually input these values in Init API. If it has 
  dropoff (object): <p>Logistics information for dropoff mode package.<br /></p>
    branch_list (object[]): <p>List of available dropoff branches info.<br /></p>
      branch_id (int64): <p>The identity of logistics branch.<br /></p>
      region (string): <p>The region of specify address.<br /></p>
      state (string): <p>The state of specify address.<br /></p>
      city (string): <p>The city of specify address.<br /></p>
      address (string): <p>The address description of specify address.<br /></p>
      zipcode (string): <p>The zipcode of specify address.<br /></p>
      district (string): <p>The district of specify address.<br /></p>
      town (string): <p>The town of specify address.<br /></p>
  pickup (object): <p>Logistics information for pickup mode package.<br /></p>
    address_list (object[]): <p>List of available pickup address info. For Multi-Warehouse sellers, note that changing pickup address from Current ma
      address_id (int64): <p>The identity of address.<br /></p>
      region (string): <p>The region of specify address.<br /></p>
      state (string): <p>The state of specify address.<br /></p>
      city (string): <p>The city of specify address.<br /></p>
      district (string): <p>The district of specify address.</p>
      town (string): <p>The town of specify address.<br /></p>
      address (string): <p>The address description of specify address.<br /></p>
      zipcode (string): <p>The zipcode of specify address.<br /></p>
      address_flag (string[]): <p>The flag of shop address, applicable values: default_address, pickup_address, return_address, current_address (Multi-
      time_slot_list (object[]): <p>List of pickup_time information corresponding to the address_id.<br /></p><p><br /></p><p>Some logistics channels may
        date (timestamp): <p>The date of pickup time. In timestamp.<br /></p>
        time_text (string): <p>The text description of pickup time. Only applicable for certain channels.<br /></p>
        pickup_time_id (string): <p>The identity of pickuptime.<br /></p>
        flags (string[]): <p>This field will have the value <b><font color="#c24f4a">“recommended”</font></b> for the time slot that Shopee sugges
  success_list (object[]): <p>Success package list.</p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.&nbsp;</p>
  fail_list (object[]): <p>Fail package list.</p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.&nbsp;</p>
    fail_reason (string): <p>Reason for failure.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f32bcee492460a0c6f610ab401:01000259bd426768:000000195ef6df10",
    "response": {
        "info_needed": {
            "dropoff": [],
            "pickup": [
                "address_id",
                "pickup_time_id"
            ]
        },
        "dropoff": {
            "branch_list": null
        },
        "pickup": {
            "address_list": [
                {
                    "address": "112 Nguyễn Du",
                    "address_flag": [],
                    "address_id": 200000001,
                    "city": "Quận 1",
                    "district": "Phường Bến Thành",
                    "region": "VN",
                    "state": "TP. Hồ Chí Minh",
                    "time_slot_list": [
                        {
                            "date": 1737018000,
                            "pickup_time_id": "1737018000"
                        },
                        {
                            "date": 1737104400,
                            "pickup_time_id": "1737104400"
                        },
                        {
                            "date": 1737190800,
                            "pickup_time_id": "1737190800"
                        },
                        {
                            "date": 1737277200,
                            "pickup_time_id": "1737277200"
                        },
                        {
                            "date": 1737363600,
                            "pickup_time_id": "1737363600"
                        },
                        {
                            "date": 1737450000,
                            "pickup_time_id": "1737450000"
                        },
                        {
                            "date": 1737536400,
                            "pickup_time_id": "1737536400"
                        },
                        {
                            "date": 1737622800,
                            "pickup_time_id": "1737622800"
                        },
                        {
                            "date": 1737709200,
                            "pickup_time_id": "1737709200"
                        },
                        {
                            "date": 1737795600,
                            "pickup_time_id": "1737795600"
                        },
                        {
                            "date": 1737882000,
                            "pickup_time_id": "1737882000"
                        },
                        {
                            "date": 1737968400,
                            "pickup_time_id": "1737968400"
                        },
                        {
                            "date": 1738054800,
                            "pickup_time_id": "1738054800"
                        }
                    ],
                    "town": "",
                    "zipcode": ""
                },
                {
                    "address": "capital place",
                    "address_flag": [],
                    "address_id": 200000012,
                    "city": "Quận Ba Đình",
                    "district": "Phường Liễu Giai",
                    "region": "VN",
                    "state": "Hà Nội",
                    "time_slot_list": [
                        {
                            "date": 1737018000,
                            "pickup_time_id": "1737018000"
                        },
                        {
                            "date": 1737104400,
                            "pickup_time_id": "1737104400"
                        },
                        {
                            "date": 1737190800,
                            "pickup_time_id": "1737190800"
                        },
                        {
                            "date": 1737277200,
                            "pickup_time_id": "1737277200"
                        },
                        {
                            "date": 1737363600,
                            "pickup_time_id": "1737363600"
                        },
                        {
                            "date": 1737450000,
                            "pickup_time_id": "1737450000"
                        },
                        {
                            "date": 1737536400,
                            "pickup_time_id": "1737536400"
                        },
                        {
                            "date": 1737622800,
                            "pickup_time_id": "1737622800"
                        },
                        {
                            "date": 1737709200,
                            "pickup_time_id": "1737709200"
                        },
                        {
                            "date": 1737795600,
                            "pickup_time_id": "1737795600"
                        },
                        {
                            "date": 1737882000,
                            "pickup_time_id": "1737882000"
                        },
                        {
                            "date": 1737968400,
                            "pickup_time_id": "1737968400"
                        },
                        {
                            "date": 1738054800,
                            "pickup_time_id": "1738054800"
                        }
                    ],
                    "town": "",
                    "zipcode": ""
                },
                {
                    "address": "15 Lê Thánh Tôn",
                    "address_flag": [
                        "current_address"
                    ],
                    "address_id": 200000014,
                    "city": "Quận 1",
                    "district": "Phường Bến Nghé",
                    "region": "VN",
                    "state": "TP. Hồ Chí Minh",
                    "time_slot_list": [
                        {
                            "date": 1737018000,
                            "pickup_time_id": "1737018000"
                        },
                        {
                            "date": 1737104400,
                            "pickup_time_id": "1737104400"
                        },
                        {
                            "date": 1737190800,
                            "pickup_time_id": "1737190800"
                        },
                        {
                            "date": 1737277200,
                            "pickup_time_id": "1737277200"
                        },
                        {
                            "date": 1737363600,
                            "pickup_time_id": "1737363600"
                        },
                        {
                            "date": 1737450000,
                            "pickup_time_id": "1737450000"
                        },
                        {
                            "date": 1737536400,
                            "pickup_time_id": "1737536400"
                        },
                        {
                            "date": 1737622800,
                            "pickup_time_id": "1737622800"
                        },
                        {
                            "date": 1737709200,
                            "pickup_time_id": "1737709200"
                        },
                        {
                            "date": 1737795600,
                            "pickup_time_id": "1737795600"
                        },
                        {
                            "date": 1737882000,
                            "pickup_time_id": "1737882000"
                        },
                        {
                            "date": 1737968400,
                            "pickup_time_id": "1737968400"
                        },
                        {
                            "date": 1738054800,
                            "pickup_time_id": "1738054800"
                        }
                    ],
                    "town": "",
                    "zipcode": ""
                },
                {
                    "address": "167/2 Đ. Nguyễn Ảnh Thủ",
                    "address_flag": [],
                    "address_id": 200000016,
                    "city": "Quận 12",
                    "district": "Phường Trung Mỹ Tây",
                    "region": "VN",
                    "state": "TP. Hồ Chí Minh",
                    "time_slot_list": [
                        {
                            "date": 1737018000,
                            "pickup_time_id": "1737018000"
                        },
                        {
                            "date": 1737104400,
                            "pickup_time_id": "1737104400"
                        },
                        {
                            "date": 1737190800,
                            "pickup_time_id": "1737190800"
                        },
                        {
                            "date": 1737277200,
                            "pickup_time_id": "1737277200"
                        },
                        {
                            "date": 1737363600,
                            "pickup_time_id": "1737363600"
                        },
                        {
                            "date": 1737450000,
                            "pickup_time_id": "1737450000"
                        },
                        {
                            "date": 1737536400,
                            "pickup_time_id": "1737536400"
                        },
                        {
                            "date": 1737622800,
                            "pickup_time_id": "1737622800"
                        },
                        {
                            "date": 1737709200,
                            "pickup_time_id": "1737709200"
                        },
                        {
                            "date": 1737795600,
                            "pickup_time_id": "1737795600"
                        },
                        {
                            "date": 1737882000,
                            "pickup_time_id": "1737882000"
                        },
                        {
                            "date": 1737968400,
                            "pickup_time_id": "1737968400"
                        },
                        {
                            "date": 1738054800,
                            "pickup_time_id": "1738054800"
                        }
                    ],
                    "town": "",
                    "zipcode": ""
                }
            ]
        },
        "success_list": [
            {
                "package_number": "OFG190576613214356"
            }
        ],
        "fail_list": [
            {
                "fail_reason": "Package is not under the specified warehouse",
                "package_number": "OFG188728166212046"
            },
            {
                "fail_reason": "Package is not under the specified warehouse",
                "package_number": "OFG189588735210225"
            }
        ]
    }
}
```
