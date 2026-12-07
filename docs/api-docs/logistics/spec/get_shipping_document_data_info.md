# v2.logistics.get_shipping_document_data_info

method: POST  path: /api/v2/logistics/get_shipping_document_data_info

## Request Parameters

- order_sn (string) REQUIRED
  sample: 201224EM1FMFG1
  desc: <p>Shopee's unique identifier for an order.<br /></p>
- package_number (string) REQUIRED
  sample: 9087129345
  desc: <p>Shopee's unique identifier for the package under an order. You shouldn't fill the field with empty string when there isn't a package number.<br /><
- recipient_address_info (object[]) REQUIRED
  desc: <p>recipient address to query as image</p>
    - key (string) REQUIRED
      sample: name
      desc: <p>fields to query in the recipient address, should be <b>name</b>, <b>phone</b>, <b>full_address,&nbsp;</b><span style="font-size:14px;"><b>town</b>,
    - style (object) REQUIRED
      desc: <p>image style</p>
        - text_style (string[]) REQUIRED
          sample: ["bold", "italic"]
          desc: <p>supports bold and italic<br /></p>
        - font_size (int32) REQUIRED
          sample: 12
          desc: <p>supports 1 - 108</p>
        - text_color (string) REQUIRED
          sample: #39c5bb
          desc: <p>color string like "#AbCd12"</p>
        - image_width (float) REQUIRED
          sample: 3.0
          desc: <p>supports 0.1-30, in centimeters</p>
        - h_align (string) REQUIRED
          sample: center
          desc: <p>text horizontal align, supports left, center and right.</p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): <p>Detail informations you are querying.<br /></p><p><br /></p><p>Note: For parcels that support pre-shipment printing, 
  recipient_address_info (object): 
    key (string): <p>queried field in recipient address</p>
    image (string): <p>&nbsp;base64 encoded png data string</p>
  shipping_document_info (object): 
    cod (boolean): <p>This value indicates whether the order was a COD (cash on delivery) order.<br /></p>
    cod_amount (string): <p>Use this field to indicate cod amount.<br /></p>
    order_weight (int32): <p>Use this field to indicate order weight when calculate the shipping fee. The unit of weigh is gram.<br /></p>
    logistics_channel_id (int32): <p>The identity of logistic channel.<br /></p>
    shipping_carrier (string): <p>The logistics service provider that the buyer selected for the order to deliver items.<br /></p>
    service_code (string): <p>Only work for cross-border order. This code is required at some sorting hub. Please ensure the service_code is INCLUD
    first_mile_name (string): <p>Only work for cross-border order.The name of the carrier ships cross country or region.<br /></p>
    last_mile_name (string): <p>Only work for cross-border order.The name of the carrier delivers the parcels in local country or region.<br /></p>
    goods_to_declare (boolean): <p>Only work for cross-border order.This value indicates whether the order contains goods that are required to declare a
    lane_code (string): <p>Only work for cross-border order. The string use for waybill printing. The format is "S - region_code and lane_number
    warehouse_address (string): <p>Only work for cross-border order in some special shop. The address info of the warehouse.<br /></p>
    warehouse_id (string): <p>Only work for cross-border order in some special shop. The ID of the warehouse.<br /></p>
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
    third_party_logistic_info (object): <p>Only used for TW sellers.<br /></p>
      service_description (string): <p>Use this field to indicate the order category.<br /></p>
      barcode (string): <p>The manufacturer barcode.<br /></p>
      purchase_time (string): <p>The purchase_time of the store.<br /></p>
      return_time (string): <p>The return_time of the store.<br /></p>
      manufacturers_name (string): <p>The name of manufacturers.<br /></p>
      manufacturers_website (string): <p>The website of manufacturers.<br /></p>
      recipient_area (string): <p>The identification of recipient area.<br /></p>
      route_step (string): <p>The route code of the waybill.<br /></p>
      suda5_code (string): <p>The tally code of the waybill.<br /></p>
      large_logistics_id (string): <p>The code of large logistics.<br /></p>
      parent_id (string): <p>The parent code of the waybill.<br /></p>
      return_cycle (string): <p>Use this field to indicate the return cycle.<br /></p>
      return_mode (string): <p>Use this field to indicate the return mode.<br /></p>
      prompt (string): <p>The reminder of stork work.<br /></p>
      order_sn (string): <p>Shopee's unique identifier for an order.<br /></p>
      qrcode (string): <p>The QR code of the waybill.<br /></p>
      ec_supplier_name (string): <p>The supplier name of channel.<br /></p>
      ec_bar_code16 (string): <p>Use this field to indicate the first barcode.<br /></p>
      equipment_id (string): <p>The device code.<br /></p>
      eshop_id (string): <p>The child code for B2C Family-mart.<br /></p>
      ec_bar_code9 (string): <p>Use this field to indicate the pick barcode.<br /></p>
      pelican_tracking_no (string): <p>The tracking number of Shopee Delivery.<br /></p>
      print_date (string): <p>The date of printing the wayBill.<br /></p>
      pzip (string): <p>The sort code of the order.<br /></p>
      pzip_c (string): <p>The barcode of the sort code.<br /></p>
      deliver_area_txt (string): <p>The code of the delivery area.<br /></p>
      deliver_date_ymd (string): <p>Expected delivery date of the order.<br /></p>
      sd_driver_code (string): <p>Lorry driver code of the order.<br /></p>
      md_driver_code (string): <p>Motorcycle driver code of the order.<br /></p>
      putorder_stackzone_code (string): <p>Stacking area of the order.<br /></p>
      customer_code (string): <p>The customer code of Shopee.<br /></p>
      deliver_router (string): <p>Use this field to indicate the delivery router.<br /></p>
      store_type (string): <p>Use this field to indicate the store type.<br /></p>
      pick_router (string): <p>Use this field to indicate the pick router.<br /></p>
      barcode_dc (string): <p>The main logistic barcode of the waybill.<br /></p>
      ec_order_number (string): <p>Use this field to indicate the logistics order number.<br /></p>
      barcode_pr (string): <p>The sorting barcode of the waybill.<br /></p>
      first_pick_barcode (string): <p>The first pick barcode of the waybill.<br /></p>
      second_pick_barcode (string): <p>The second pick barcode of the waybill.<br /></p>
      is_cod_bool (string): <p>Use this field to indicate the service type.<br /></p>
      receiver_name (string): <p>Use this field to indicate the receiver name.<br /></p>
      rcv_store_name (string): <p>Use this field to indicate the receiver store name.<br /></p>
      branch_code (string): <p>Use this field indicates destination service point code.<br /></p>
      branch_name (string): <p>Use this field indicates destination service point name.<br /></p>
      last_third_digits_recipient_phone (string): <p>Use this field indicates buyer phone number (last 3 digits).<br /></p>
      last_third_digits_sender_phone (string): <p>Use this field indicates seller phone number (last 3 digits).<br /></p>
      barcode_no1 (string): <p>First barcode no. sacnned when seller drop off<br /></p>
      barcode_no2 (string): <p>Second barcode no. sacnned when seller drop off<br /></p>
      print_datetime (string): <p>AWB Print date and time<br /></p>
      ok_mid_type (string): <p>Middle type used in OK Mart SOC<br /></p>
      ok_aisle_no (string): <p>Aisle no. used in OK Mart SOC<br /></p>
      ok_grid_no (string): <p>Grid no used in OK Mart SOC<br /></p>
      ok_tracking_number (string): <p>The tracking number of OK Mart.</p>
      barcode_no3 (string): <p>OK SOC received no.<br /></p>
      ship_type (string): <p>Ship type used by OK Mart<br /></p>
      area (string): <p>The area of the collect OK branch used for OK sorting<br /></p>
      barcode_no4 (string): <p>First barcode no. sacnned when buyer collect<br /></p>
      barcode_no5 (string): <p>Second barcode no. sacnned when buyer collect<br /></p>
      tw_last_three_digits_buyer_phone (string): <p>[Only for local TW orders]&nbsp;Last 3 digits of buyer's phone number, apply for channel_id: 30005, 30006, 30007,3001
      tw_store_name (string): <p>[Only for TW channel_id:30005 ]&nbsp;Store name for 7-ELEVEN orders.<br /></p>
      tw_store_number (string): <p>[Only for TW channel_id:30005 ]Store number for 7-ELEVEN orders.<br /></p>
      buyer_prefer_delivery_time (object): <p>[Only for TW channel:30017]&nbsp;The time buyer prefers to receive the packages.<br /></p>
        slot_id (string): <p>The slot which buyer choose<br /></p>
        start_time (string): <p>The start time of a day buyer prefer to receive the packages<br /></p>
        end_time (string): <p>The end time of a day buyer prefer to receive the packages.<br /></p>
        description (string): <p>The detailed instructions of the package delivering.<br /></p>
    tracking_number (string): <p>The tracking number assigned by the shipping carrier for item shipment.<br /></p>
    shopee_tracking_number (string): <p>First mile tracking NO. for CrossBoard BR seller can be used to self-design CB Brazil AWB.<br /></p>
    last_mile_tracking_number (string): <p>The last-mile tracking number. Only for Cross Board BR seller.<br /></p>
    pickup_hub (string): <p>The name of pickup hub.<br /></p>
    delivery_hub (string): <p>The name of delivery hub.<br /></p>
    deliver_area (string): <p>Zone name.<br /></p>
    ec_order_no (string): <p>The name of ec order.<br /></p>
    create_date_ymd_sl (string): <p>The date of create shipment order.<br /></p>
    manufacturers_name (string): <p>The name of manufacturer.<br /></p>
    manufacturers_website (string): <p>The website of manufacturer.<br /></p>
    is_lm_dg_bool (int32): <p>Use this field to indicate order contains dangerous goods or not.</p><p>0: Non-dangerous good</p><p>1: Dangerous good
    preferred_delivery_option (int32): <p>Use this field to indicate delivery address is residential or office address.<br /></p><p>0: not configured</p><p>1: 
    spx_sub_district (string): <p>The sub-district of recipient's address.<br /></p>
    spx_receive_station (object): <p>The spx receive station.<br /></p>
      spx_first_receive_station (string): <p>The first pickup station.<br /></p>
    zone (string): <p>The zone of this order.<br /></p>
    zone_code (string): <p>Delivery Sub Zone.<br /></p>
    destination_base_code (string): <p>Distribution Center Code.<br /></p>
    last_third_digits_buyer_phone (string): <p>Use this field indicates buyer phone number (last 3 digits). For non-TW local sellers<br /></p>
    parcel_size (string): <p>corresponding locker sizing for self-collection locker channels [only available for specific logistic channels: 14800
    sod (boolean): <p>this value indicates whether the buyer select "scan on delivery" payment channel at checkout.<br /></p>
    buyer_cpf_id (string): <p>Buyer's CPF number for taxation and invoice purposes. Only for Brazil order.<br /></p>
    mutual_check (int32): <p>only apply for ID/VN shops.</p><p>mutual_check indicates whether the parcel is eligible for Return-on-the-Spot (RoS) 
    dely_fri_label (string): <p>Probability of Successful Friday Delivery.</p><p>The value of L(low), M(medium), H(high) represent the chances of suc
    dely_sat_label (string): <p>Probability of Successful Saturday Delivery<br /></p><p>The value of L(low), M(medium), H(high) represent the chances
    dely_sun_label (string): <p>Probability of Successful Sunday Delivery.<br /></p><p>The value of L(low), M(medium), H(high) represent the chances 
    pickup_code (string): <p>For drivers to quickly identify parcel to be picked up.&nbsp;Only returned for ID and TH local orders which use insta
    sorting_group (string): <p>[Only for TW 30029 channel]&nbsp;This field indicate the sorting group value of the package. Available values:&nbsp;<
    unpackaged_sku_id (string): <p>[Only for TW 30029 channel] Please refer to this number instead of tracking number for this this channel. This field 
    unpackaged_sku_id_qrcode (string): <p>[Only for TW 30029 channel] Please refer to this field to generate the QR code for the shipping document for this cha
    high_value (boolean): <p>This value indicates whether the order is considered a “high value” item and requires special handling by the logisti
    dg_specific_type (int32): <p>Currently only applicable for&nbsp;Brazil, Indonesia, Vietnam, Philippines.</p><p>For orders with Dangerous Goods, th
    hotspot_id (string): <p>This ID is used by 3PL to determine parcel routing. For regions other than Malaysia and Thailand, this field will alw
    weekend1_delivery_success_label (string): <p>This value indicates whether an order has a high / medium / low delivery success rate on each weekend (e.g. sat and s
    weekend2_delivery_success_label (string): <p><br />This value indicates whether an order has a high / medium / low delivery success rate on each weekend (e.g. sat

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
			"cod": true,
			"cod_amount": "185",
			"order_weight": 500,
			"logistics_channel_id": 28016,
			"shipping_carrier": "Standard Delivery",
			"service_code": "SHP",
			"first_mile_name": "MYF3",
			"last_mile_name": "MYL1",
			"goods_to_declare": true,
			"lane_code": "S-MY03",
			"warehouse_address": "China Guangdong Shenzhen 1/F, Building 8,Tangtou industrial District ,Shiyan street ,baoan district",
			"warehouse_id": "TWS01",
			"recipient_sort_code": {
				"first_recipient_sort_code": "B-151-ATP-ATP-010",
				"second_recipient_sort_code": " ",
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
			"third_party_logistic_info": {
				"service_description": "-",
				"barcode": "-",
				"purchase_time": "-",
				"return_time": "-",
				"manufacturers_name": "-",
				"manufacturers_website": "-",
				"recipient_area": "-",
				"route_step": "-",
				"suda5_code": "-",
				"large_logistics_id": "-",
				"parent_id": "-",
				"return_cycle": "-",
				"return_mode": "-",
				"prompt": "-",
				"order_sn": "-",
				"qrcode": "-",
				"ec_supplier_name": "-",
				"ec_bar_code16": "-",
				"equipment_id": "-",
				"eshop_id": "-",
				"ec_bar_code9": "-",
				"pelican_tracking_no": "-",
				"print_date": "-",
				"pzip": "-",
				"pzip_c": "-",
				"deliver_area_txt": "-",
				"deliver_date_ymd": "-",
				"sd_driver_code": "-",
				"md_driver_code": "-",
				"putorder_stackzone_code": "-",
				"customer_code": "-",
				"deliver_router": "-",
				"store_type": "-",
				"pick_router": "-",
				"barcode_dc": "-",
				"ec_order_number": "-",
				"barcode_pr": "-",
				"first_pick_barcode": "-",
				"second_pick_barcode": "-",
				"is_cod_bool": "-",
				"receiver_name": "-",
				"rcv_store_name": "-",
				"branch_code": "-",
				"branch_name": "-",
				"last_third_digits_recipient_phone": "-",
				"last_third_digits_sender_phone": "-",
				"barcode_no1": "-",
				"barcode_no2": "-",
				"print_datetime": "-",
				"ok_mid_type": "-",
				"ok_aisle_no": "-",
				"ok_grid_no": "-",
				"ok_tracking_number": "-",
				"barcode_no3": "-",
				"ship_type": "-",
				"area": "-",
				"barcode_no4": "-",
				"barcode_no5": "-",
				"tw_last_three_digits_buyer_phone": "678",
				"tw_store_name": "聯合門市",
				"tw_store_number": "214559",
				"buyer_prefer_delivery_time": {
					"slot_id": "4",
					"start_time": "10:00",
					"end_time": "17:00",
					"description": "住家：本人收货"
				}
			},
			"tracking_number": "MY200448706479IT",
			"shopee_tracking_number": "MY200448706479IT",
			"last_mile_tracking_number": "-",
			"pickup_hub": "-",
			"delivery_hub": "-",
			"deliver_area": "SAN ROQUE 009",
			"ec_order_no": "-",
			"create_date_ymd_sl": "2022/12/05",
			"manufacturers_name": "-",
			"manufacturers_website": "-",
			"is_lm_dg_bool": 0,
			"preferred_delivery_option": 1,
			"spx_sub_district": "-",
			"spx_receive_station": {
				"spx_first_receive_station": "-"
			},
			"zone": "-",
			"zone_code": "-",
			"destination_base_code": "-",
			"last_third_digits_buyer_phone": "-",
			"parcel_size": "-",
			"sod": false,
			"buyer_cpf_id": "-",
			"mutual_check": 1,
			"dely_fri_label": "L",
			"dely_sat_label": "M",
			"dely_sun_label": "H",
			"pickup_code": "-",
			"sorting_group": "-",
			"unpackaged_sku_id": "-",
			"unpackaged_sku_id_qrcode": "-",
			"high_value": true,
			"dg_specific_type": 1,
			"hotspot_id": "HS-BSC-01",
			"weekend1_delivery_success_label": "H",
			"weekend2_delivery_success_label": "M"
		}
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/get_shipping_document_data_info?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"order_sn\": \"201224EM1FMFG1\",
   \"package_number\": \"9087129345\",
   \"recipient_address_info\": [
      {
         \"key\": \"name\",
         \"style\": {
            \"font_size\": 12,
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
