# v2.logistics.update_channel

method: POST  path: /api/v2/logistics/update_channel

## Request Parameters

- logistics_channel_id (int64) REQUIRED
  sample: 14623
  desc: The identity of logistic channel.
- enabled (boolean) REQUIRED
  sample: true
  desc: Whether to enable this logistic channel.
- cod_enabled (boolean) REQUIRED
  sample: true
  desc: Whether to enable COD for this logistic channel. Only COD supported channels are applicable.
- auto_call_driver_setting (object) REQUIRED
    - auto_call_driver_enabled (boolean) REQUIRED
      sample: true
      desc: <p>Whether to enable Auto Call Driver for this logistic channel.</p>
    - preparation_time (int32) REQUIRED
      sample: 10
      desc: <p>Used to set the Preparation Time for this channel, in minutes. Required when auto_call_driver_enabled = true.</p><p><br />Note: Please ensure the p

## Response Parameters

request_id (string): The identifier of the API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  shop_id (int64): Shopee's unique identifier for a shop.
  enabled (boolean): Whether this logistic channel is enabled.
  cod_enabled (boolean): Whether COD is enabled for this channel.
  logistics_channel_id (int64): The identity of logistic channel.
  updated_channels (object[]): <p>List of channels that are updated in the operation (inclusive of dependent logistics channels)<br /></p>
    channel_id (int64): <p>Logistics channel ID<br /></p>
    channel_display_name (string): <p>Logistics channel name<br /></p>
    unsupport_warehouse (object[]): <p>List details of unsupported warehouses<br /></p>
      warehouse_id (int64): <p>Unsupported warehouse ID<br /></p>
      warehouse_name (string): <p>Unsupported warehouse name<br /></p>
  is_multi_warehouse (boolean): 
  auto_call_driver_setting (object): 
    auto_call_driver_enabled (boolean): <p>Indicate whether Auto Call Driver is currently enabled for this channel.</p>
    preparation_time (int32): <p>The current valid preparation time for this channel, in minutes.</p>

## Response Sample

```json
{
	"request_id": "df17f35abb4244938b22a675211dc99c",
	"error": "error_auth",
	"message": "Invalid access_token.",
	"response": {
		"shop_id": 123123,
		"enabled": true,
		"cod_enabled": false,
		"logistics_channel_id": 14623,
                "is_multi_warehouse": true,
		"update_channels": [{
			"channel_id": 1000,
			"channel_display_name": "",
			"unsupport_warehouse": [{
				"warehouse_id": 1,
				"warehouse_name": "abc"
			}]
		}]
	}

}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/update_channel?shop_id=shop_id&partner_id=partner_id&sign=sign&access_token=access_token&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"cod_enabled\": true,
   \"enabled\": true,
   \"logistics_channel_id\": 14623,
   \"preferred\": true
}")
.asString();
```
