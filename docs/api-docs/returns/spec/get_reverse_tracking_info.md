# v2.returns.get_reverse_tracking_info

method: GET  path: /api/v2/returns/get_reverse_tracking_info

## Request Parameters

- return_sn (string) REQUIRED
  sample: 2206150VT13E3MQ
  desc: <p>Shopee's unique identifier for a return/refund request (serial number of return).</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  return_sn (string): <p>Shopee's unique identifier for a return/refund request (serial number of return).<br /></p>
  return_refund_request_type (int32): <p>To indicate the type of return refund request, whether it is a Normal RR request, an In-transit RR request, and a Ret
  validation_type (string): <p>To indicate whether seller or warehouse will expect to receive the return parcel from buyer and validate the conditio
  reverse_logistics_status (string): <p>To indicate the latest reverse logistic status of a return, referring to the current status of the buyer shipping the
  reverse_logistics_update_time (timestamp): <p>The last update time of the reverse logistics status including Normal RR, In-transit RR, and Return-on-the-Spot.</p><
  estimated_delivery_date_max (timestamp): <p>The maximum estimated delivery date for the reverse logistics. This is calculated by Shopee Logistics Services once b
  estimated_delivery_date_min (timestamp): <p>The minimum estimated delivery date for the reverse logistics.&nbsp;This is calculated by Shopee Logistics Services o
  collection_pin_code (string): <p>The collection Pin Code to enter for seller to collect parcel in collection point or locker.</p><p><br /></p><p>Note:
  tracking_number (string): <p>The tracking number for the reverse logistics&nbsp;(the logistics tracking number provided when the buyer ships the i
  tracking_info (object[]): <p>The detailed tracking information list for the reverse logistics.<b></b></p><p><b><br /></b></p><p>Note:&nbsp;</p><p>
    update_time (timestamp): <p>The timestamps when reverse logistics info has been updated for Normal RR, pushed from third party logistics provider
    tracking_description (string): <p>The description of reverse logistics tracking info&nbsp;for Normal RR, pushed by third party logistics provider to Sh
    epop_image_list (string[]): <p>Image URLs of electronic proof of pickup (ePOP) after return parcel has been picked up from the buyer for Normal RR.<
    epod_image_list (string[]): <p>Image URLs of electronic proof of delivery (ePOD) after return parcel has been delivered to the seller for Normal RR.
  post_return_logistics_status (string): <p>Post-return logistics status, referring to the current status of the warehouse shipping the return parcel back to the
  post_return_logistics_update_time (timestamp): <p>The last update time of the post-return logistics status where warehouse sends return parcel from warehouse to seller
  rts_tracking_number (string): <p>The tracking number for the post-return logistics (the logistics tracking number used when the warehouse ships the pa
  post_return_logistics_tracking_info (object[]): <p>Only&nbsp;available for <b>Normal RR with return_solution = 0 (Return and Refund)</b> and <b>validation_type = wareho
    update_time (timestamp): <p>The timestamps when reverse logistics info has been updated for Normal RR from warehouse to seller, pushed from third
    tracking_description (string): <p>The description of reverse logistics tracking info&nbsp;for Normal RR from warehouse to seller, pushed by third party
    epop_image_list (string[]): <p>Image URLs of electronic proof of pickup (ePOP) after return parcel has been picked up from the warehouse for Normal 
    epod_image_list (string[]): <p>Image URLs of electronic proof of delivery (ePOD) after return parcel has been delivered to the seller for Normal RR 

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "d52ca43b277a4f9292fb8be658bfd33d",
	"response": {
		"return_sn": "2206150VT13E3MQ",
		"return_refund_request_type": 0,
		"validation_type": "seller_validation",
		"reverse_logistics_status": "LOGISTICS_REQUEST_CREATED",
		"reverse_logistics_update_time": 1740728119,
		"estimated_delivery_date_max": "1740728121",
		"estimated_delivery_date_min": "1740626000",
		"tracking_number": "MY257829361436J",
		"tracking_info": [
			{
				"update_time": 1740728119,
				"tracking_description": "Parcel has been picked up by our logistics partner",
				"epop_image_list": [
					"https://cf.shopee.sg/file/4ecbb6fa567e42c1b1e02993ad53df12"
				],
				"epod_image_list": [
					"https://cf.shopee.sg/file/4ecbb6fa567e42c1b1e02993ad53df12"
				]
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/returns/get_reverse_tracking_info?access_token=access_token&partner_id=partner_id&return_sn=2206150VT13E3MQ&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
