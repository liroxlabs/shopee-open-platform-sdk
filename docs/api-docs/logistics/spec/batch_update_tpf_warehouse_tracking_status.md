# v2.logistics.batch_update_tpf_warehouse_tracking_status

method: POST  path: /api/v2/logistics/batch_update_tpf_warehouse_tracking_status

## Request Parameters

- tpf_name (string) REQUIRED
  sample: Shopee 3PF
  desc: <p>The name of 3PF Warehouse Vendor. Prohibit pure numbers and excessive abbreviations. Standardize naming for easy business recognition. Input priori
- tpf_tracking_status (string) REQUIRED
  sample: 3pf_warehouse_outbound_done
  desc: <p>The 3PF tracking status for the timestamp. All statuses are in lower case.&nbsp;</p><p>List of status:&nbsp;</p><p>- 3pf_warehouse_order_created</p
- package_list (object[]) REQUIRED
    - order_sn (string) REQUIRED
      sample: 2003160SXK2A3T
      desc: <p>Shopee's unique identifier for an order.</p>
    - package_number (string) REQUIRED
      sample: OFG38027870177402
      desc: <p>Shopee's unique identifier for the package under an order.</p>
    - update_time (int64) REQUIRED
      sample: 1610000000
      desc: <p>This is to indicate timestamp of the 3PF tracking status.</p><p>Timestamp should be within order create time and order pick up by 3PL time.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  success_list (object[]): <p>Update success order list.</p>
    order_sn (string): <p>Shopee's unique identifier for an order.</p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.</p>
  fail_list (object[]): <p>Update fail order list.</p>
    order_sn (string): <p>Shopee's unique identifier for an order.</p>
    package_number (string): <p>Shopee's unique identifier for the package under an order.</p>
    fail_error (string): <p>Reason for failure.</p>
    fail_message (string): <p>Reason for failure.</p>

## Response Sample

```json
{
	"request_id": "e3e3e7f32b90e1a2b73dc8ca69586501",
	"error": "-",
	"message": "success",
	"response": [
		{
			"success_list": [
				{
					"order_sn": "2003160SXK2A3T",
					"package_number": "OFG38027870177402"
				}
			],
			"fail_list": [
				{
					"order_sn": "201214JASXYXY6",
					"package_number": "OFG134731496217591",
					"fail_error": "common.error_server",
					"fail_message": "Something wrong. Please try later."
				}
			]
		}
	]
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/batch_update_tpf_warehouse_tracking_status?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"package_list\": [
      {
         \"order_sn\": \"2003160SXK2A3T\",
         \"package_number\": \"OFG38027870177402\",
         \"update_time\": 1610000000
      },
      {
         \"order_sn\": \"201214JASXYXY6\",
         \"package_number\": \"OFG134731496217591\",
         \"update_time\": 1610000000
      }
   ],
   \"tpf_name\": \"Shopee 3PF\",
   \"tpf_tracking_status\": \"3pf_warehouse_outbound_done\"
}")
.asString();
```
