# v2.shop.get_warehouse_detail

method: GET  path: /api/v2/shop/get_warehouse_detail

## Request Parameters

- warehouse_type (int32) REQUIRED
  sample: 1
  desc: <p>Type of warehouse. Applicable values:&nbsp;</p><p>- 1: Pickup Warehouse</p><p>- 2: Return Warehouse</p><p><br /></p><p>Default value is 1 (Pickup W

## Response Parameters

error (string): <p>The error key if there's error.<br /></p>
message (string): <p>Messages about the error and it's cause if there're errors. It will be just return the updated information if there's
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object[]): 
  warehouse_id (int64): <p>Warehouse address identifier. It should be unique for every warehouse address<br /></p>
  warehouse_name (string): <p>The warehouse name filled in when creating the warehouse address</p>
  warehouse_type (int32): <p>Type of warehouse. Applicable values:&nbsp;</p><p>- 1: Pickup Warehouse</p><p>- 2: Return Warehouse</p>
  location_id (string): <p>Location identifier for stocks. Different location_ids represent that your addresses are in different item stocks</p>
  address_id (int64): <p>Identity of address<br /></p>
  region (string): <p>Region of your warehouse address</p>
  state (string): <p>State of your warehouse address<br /></p>
  city (string): <p>City of your warehouse address<br /></p>
  address (string): <p>Detail address of your warehouse address</p>
  zipcode (string): <p>Zipcode of your warehouse address<br /></p>
  district (string): <p>Distinct of your warehouse address<br /></p>
  town (string): <p>Town of your warehouse address<br /></p>
  state_code (string): <p>State code of your warehouse address<br /></p>
  holiday_mode_state (int32): <p>The holiday mode state of your address.<br />0: not in holiday mode</p><p>1: holiday mode active</p><p>2: holiday mod

## Response Sample

```json
{
	"request_id": "16488d76e337c606s5504f26",
	"error": "warehouse.error_not_in_whitelist",
	"message": "Your shop is not in multi-warehouse whitelist.",
	"response": [
		{
			"warehouse_id": 6,
			"warehouse_name": "warehouse1",
                        "warehouse_type": 1,
			"location_id": "IDZ",
                        "address_id": 118454205,
			"region": "ID",
			"state": "ACEH",
			"city": "KAB. ACEH UTARA",
			"district": "Mato Grosso",
			"town": "Av Maria H A dos Santos",
			"address": "Parque Sagrada Família",
			"zipcode": "24379",
			"state_code": "12345",
			"holiday_mode_state": 0
		}
	]
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/shop/get_warehouse_detail?shop_id=shop_id&partner_id=partner_id&access_token=access_token&timestamp=timestamp&region=ID&sign=sign")
.asString();
```
