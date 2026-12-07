# v2.logistics.get_booking_shipping_document_data_info

method: POST  path: /api/v2/logistics/get_booking_shipping_document_data_info

## Request Parameters

- booking_sn (string) REQUIRED
  sample: 201201E81SYYKE
  desc: <p>Shopee's unique identifier for a booking.<br /></p>
- recipient_address_info (object[]) REQUIRED
  desc: <p>recipient address to query as image<br /></p>
    - key (string) REQUIRED
      sample: name
      desc: <p>fields to query in the recipient address, should be&nbsp;name,&nbsp;phone,&nbsp;full_address,&nbsp;town,&nbsp;district,&nbsp;city,&nbsp;state,&nbsp
    - style (object) REQUIRED
      desc: <p>image style<br /></p>
        - text_style (string[]) REQUIRED
          sample: ["bold", "italic"]
          desc: <p>supports bold and italic<br /></p>
        - font_size (int64) REQUIRED
          sample: 12
          desc: <p>supports 1 - 108<br /></p>
        - text_color (string) REQUIRED
          sample: #39c5bb
          desc: <p>color string like "#AbCd12"<br /></p>
        - image_width (float) REQUIRED
          sample: 3.0
          desc: <p>supports 0.1-30, in centimeters<br /></p>
        - h_align (string) REQUIRED
          sample: center
          desc: <p>text horizontal align, supports left, center and right.<br /></p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): <p>Detail informations you are querying.<br /></p>
  recipient_address_info (object): 
    key (string): <p>queried field in recipient address<br /></p>
    image (string): <p>base64 encoded png data string<br /></p>
  shipping_document_info (object): 
    booking_weight (int64): <p>Use this field to indicate booking weight when calculate the shipping fee. The unit of weigh is gram.<br /></p>
    logistics_channel_id (int64): <p>The identity of logistic channel.<br /></p>
    shipping_carrier (string): <p>The logistics service provider for the booking.<br /></p>
    recipient_sort_code (object): <p>The sort_code of recipient.<br /></p>
      first_recipient_sort_code (string): <p>The first-level sort_code of recipient.<br /></p>
      second_recipient_sort_code (string): <p>The second-level sort_code of recipient.<br /></p>
      third_recipient_sort_code (string): <p>The third-level sort_code of recipient.<br /></p>
    sender_sort_code (object): <p>The sort_code of sender.<br /></p>
      first_sender_sort_code (string): <p>The first-level sort_code of sender.<br /></p>
      second_sender_sort_code (string): <p>The second-level sort_code of sender.<br /></p>
      third_sender_sort_code (string): <p>The third-level sort_code of sender.<br /></p>
    return_sort_code (object): <p>The sort code for 3PL doing RTS.<br /></p>
      return_first_sort_code (string): <p>The first-level sort code for 3PL doing RTS.<br /></p>
    tracking_number (string): <p>The tracking number assigned by the shipping carrier for item shipment.<br /></p>
    pickup_hub (string): <p>The name of pickup hub.<br /></p>
    delivery_hub (string): <p>The name of delivery hub.<br /></p>
    deliver_area (string): <p>Zone name.<br /></p>
    ec_booking_no (string): <p>The name of ec booing.<br /></p>
    create_date_ymd_sl (string): <p>The date of create shipment booking.<br /></p>
    manufacturers_name (string): <p>The name of manufacturer.<br /></p>
    manufacturers_website (string): <p>The website of manufacturer.<br /></p>
    is_lm_dg_bool (int64): <p>Use this field to indicate order contains dangerous goods or not.</p><p>0: Non-dangerous good</p><p>1: Dangerous good
    spx_sub_district (string): <p>The sub-district of recipient's address.<br /></p>
    spx_receive_station (object): <p>The spx receive station.<br /></p>
      spx_first_receive_station (string): <p>The first pickup station.<br /></p>
    zone (string): <p>The zone of this booking.<br /></p>
    zone_code (string): <p>Delivery Sub Zone.<br /></p>
    destination_base_code (string): <p>Distribution Center Code.<br /></p>
    dg_specific_type (int32): <p>Currently only applicable for&nbsp;Brazil, Indonesia, Vietnam, Philippines.</p><p>For orders with Dangerous Goods, th

## Response Sample

```json
{
	"request_id": "862fc4d77de74edf9bf045c7650f1988",
	"error": "error_auth",
	"message": "Invalid access_token.",
	"response": {
		"recipient_address_info": {
			"key": "name",
			"image": "data:image/png;base64,/9j/4AAQSkZJRgABAgEASABIAAD/……"
		},
		"shipping_document_info": {
			"booking_weight": 500,
			"logistics_channel_id": 28016,
			"shipping_carrier": "Standard Delivery",
			"recipient_sort_code": {
				"first_recipient_sort_code": "B-151-ATP-ATP-010",
				"second_recipient_sort_code": "-",
				"third_recipient_sort_code": "SAN ROQUE 009"
			},
			"sender_sort_code": {
				"first_sender_sort_code": "-",
				"second_sender_sort_code": "-",
				"third_sender_sort_code": "-"
			},
			"return_sort_code": {
				"return_first_sort_code": "RTS-FM-MAN"
			},
			"tracking_number": "MY200448706479IT",
			"pickup_hub": "-",
			"delivery_hub": "-",
			"deliver_area": "SAN ROQUE 009",
			"ec_booking_no": "-",
			"create_date_ymd_sl": "2022/12/05",
			"manufacturers_name": "-",
			"manufacturers_website": "-",
			"is_lm_dg_bool": 0,
			"spx_sub_district": "-",
			"spx_receive_station": {
				"spx_first_receive_station": "-"
			},
			"zone": "-",
			"zone_code": "-",
			"destination_base_code": "-",
			"dg_specific_type": 0
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://open.admin.uat.shopee.io/api/v2/logistics/get_booking_shipping_document_data_info?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"booking_sn\": \"201201E81SYYKE\",
   \"recipient_address_info\": [
      {
         \"key\": \"name\",
         \"style\": {
            \"h_align\": \"center\",
            \"image_width\": 3,
            \"text_color\": \"#39c5bb\",
            \"text_style\": [
               \"bold\",
               \"italic\"
            ]
         }
      }
   ]
}")
.asString();
```
