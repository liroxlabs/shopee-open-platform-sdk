
# v2.order.cancel_order
method: POST
path: /api/v2/order/cancel_order
define: {"content":"<p>Use this api to cancel an order. This action can only be performed before the order has been shipped.</p>","raw_content":[{"name":"paragraph","children":[{"data":"Use this api to cancel an order. This action can only be performed before the order has been shipped."}]}]}
## Request Parameters
- order_sn (string) required=True
  sample: 201020SQQ5K2EP
  desc: Shopee's unique identifier for an order.
- cancel_reason (string) required=True
  sample: OUT_OF_STOCK
  desc: <p>The reason seller want to cancel this order. Applicable values:&nbsp;</p><p>OUT_OF_STOCK</p><p>CUSTOMER_REQUEST</p><p>UNDELIVERABLE_AREA (Note: Only apply for TW and MY)</p><p>COD_NOT_SUPPORTED</p>
- item_list (object[]) required=False
  sample: 
  desc: Required when cancel_reason is OUT_OF_STOCK. 
    - item_id (int32) required=True
      sample: 
      desc: Id of item. 
    - model_id (int64) required=True
      sample: 
      desc: Id of the model that belongs to the same item.
- partial_cancel_item_list (object[]) required=False
  sample: 
  desc: <p>The list of item models and quantities that the seller wants to partially cancel. This field should be provided when the seller intends to cancel only part of the order due to unavailable items while continuing to fulfill the remaining items.</p>
    - item_id (int64) required=True
      sample: 1680783
      desc: <p>The unique identifier of the item to be partially cancelled.</p>
    - model_id (int64) required=True
      sample: 327890123
      desc: <p>The unique identifier of the model to be partially cancelled.</p>
    - order_item_id (int64) required=False
      sample: 
      desc: <p>The identify of order item. For items in one same bundle deal promotion, the order_item_id should share the same id, such as 1,2. For items not in bundle deal promotion, the order_item_id should be the same as item_id.</p>
    - promotion_group_id (int64) required=False
      sample: 
      desc: <p>The identify of product promotion.It's required for add on deal and bundle deal items.<br />For items in one same add on deal or bundle deal promotion, the promotion_group_id should share the same id. For items not in add on deal or bundle deal promotion, the promotion_group_id should be 0. And the data is from promotion_group_id of v2,order.get_order_detail.</p>
    - model_quantity (int64) required=True
      sample: 2
      desc: <p>The quantity of the specified item model to be cancelled.</p>
## Response Parameters
update_time (timestamp): <p>The time when the order is updated.</p>
## Response Sample
```json
{
    "error": "",
    "message": "",
    "request_id": "2ead12d461c34e7c9275c42c2f70fa7d",
    "response": {
        "update_time": 1603184533
    } 
}
```

# v2.order.download_fbs_invoices
method: GET
path: /api/v2/order/download_fbs_invoices
define: This API allows you to download FBS invoices. To use this API, the client must first call v2.order.generate_fbs_invoices to create a new shipping document task, followed by calling v2.order.get_fbs_invoices_result to check the task status. The document can only be downloaded once the task status is "READY."
## Request Parameters
- request_id_list (object) required=False
  sample: 
  desc: <p>list of request id (task identifiers)</p>
    - request_id (int64[]) required=True
      sample: [123,234,345]
      desc: 
## Response Parameters
request_id (int64): 
file_link (string): 
## Response Sample
```json
(none)
```

# v2.order.download_invoice_doc
method: GET
path: /api/v2/order/download_invoice_doc
define: This endpoint only for PH and BR local seller. Seller can download the invoice uploaded before through this endpoint.

## Request Parameters
- order_sn (string) required=True
  sample: 201218V2Y6E59M
  desc: Shopee's unique identifier for an order.
## Response Parameters
## Response Sample
```json
file
```

# v2.order.generate_fbs_invoices
method: GET
path: /api/v2/order/generate_fbs_invoices
define: {"content":"<p>This API creates a task to download a specific tax document (e.g., sales invoice, remessa invoice) for the seller's account, available only after the document is issued by the system as part of the Fulfilled by Shopee (FBS) process.<br>The workflow is as follows: (1) v2.order.generate_fbs_invoices; (2) v2.order.get_fbs_invoices_result; (3) v2.order.download_fbs_invoices.<br>Please note: The download link for the document will expire 30 minutes after being generated.</p>","raw_content":[{"name":"paragraph","children":[{"data":"This API creates a task to download a specific tax document (e.g., sales invoice, remessa invoice) for the seller's account, available only after the document is issued by the system as part of the Fulfilled by Shopee (FBS) process."},{"name":"softBreak"},{"data":"The workflow is as follows: (1) v2.order.generate_fbs_invoices; (2) v2.order.get_fbs_invoices_result; (3) v2.order.download_fbs_invoices."},{"name":"softBreak"},{"data":"Please note: The download link for the document will expire 30 minutes after being generated."}]}]}
## Request Parameters
- batch_download (object) required=False
  sample: 
  desc: 
    - start (int64) required=True
      sample: 20250601
      desc: <p>Format YYYYMMDD</p><p>e.g. 20240101</p>
    - end (int64) required=True
      sample: 20250601
      desc: <p>Format YYYYMMDD</p><p>e.g. 20240101</p>
    - document_type (int32) required=True
      sample: 1
      desc: <p>REMESSA = 1;</p><p>RETURN = 2;</p><p>SYMBOLIC_RETURN = 3;</p><p>SALE = 4;</p><p>ENTRADA = 5;</p><p>SYMBOLIC_REMESSA = 6;</p><p>ALL = 7;</p><p>EXPORT = 8;</p><p>CANCELLATION = 9;</p><p>EXPORT_DEVOLUCAO = 10;</p><p>TRANSFER = 11;</p><p>TRANSFER_REMESSA = 12;</p><p>REVERSE_TRANSFER = 13;</p>
    - file_type (int32) required=True
      sample: 
      desc: <p>1 = xml only</p><p>2 = pdf only</p><p>3 = both</p>
    - document_status (int32) required=False
      sample: 
      desc: <p>1= authorized only</p><p>2= cancelled<br />3= disable invoice</p><p><br /></p><p>Default:&nbsp;If document_status not passed or passed empty, means documents under ALL status (both authorized and cancelled) must be included</p>
    - cnpj (string) required=True
      sample: "00.000.000/0000-00"
      desc: <p>The CNPJ of the seller's branch used to filter the tax documents. Must match one of the CNPJ branches registered for the seller. Multiple selection is not allowed.</p>
## Response Parameters
## Response Sample
```json
(none)
```

# v2.order.get_booking_detail
method: GET
path: /api/v2/order/get_booking_detail
define: Use this api to get booking detail.
## Request Parameters
- booking_sn_list (string) required=True
  sample: 201214JAJXU6G7,201214JASXYXY6
  desc: <p>The set of booking_sn. If there are multiple booking_sn, you need to use English comma to connect them. limit [1,50]<br /></p>
- response_optional_fields (string) required=False
  sample: total_amount
  desc: <p>The response fields you want to get. Please select from the below response parameters. If you input an object field, all the params under it will be included automatically in the response. If there are multiple response fields you want to get, you need to use English comma to connect them. Available values:&nbsp;item_list,cancel_by,cancel_reason,fulfillment_flag,pickup_done_time,shipping_carrier, recipient_address, dropshipper, dropshipper_phone<br /></p>
## Response Parameters
booking_list (object[]): <p>The list of bookings.<br /></p>
  booking_sn (string): <p>Return by default. Shopee's unique identifier for a booking.<br /></p>
  order_sn (string): <p>Shopee's unique identifier for an order. Only return if booking_status is MATCHED.<br /></p>
  region (string): <p>Return by default. The two-digit code representing the region where the booking was made.<br /></p>
  booking_status (string): <p>Return by default.&nbsp;Enumerated type that defines the current status of the booking. Available value:&nbsp;READY_TO_SHIP/PROCESSED/SHIPPED/CANCELLED/MATCHED<br /></p>
  match_status (string): <p>MATCH_PENDING/MATCH_SUCCESSFUL/MATCH_FAILED<br /></p>
  shipping_carrier (string): <p>The logistics service provider&nbsp;that will deliver the booking.<br /></p>
  create_time (timestamp): <p>Return by default. Timestamp that indicates the date and time that the booking was created.<br /></p>
  update_time (timestamp): <p>Return by default. Timestamp that indicates the last time that there was a change in value of booking, such as booking status changed from 'Processed' to 'Shipped'.<br /></p>
  ship_by_date (int64): <p>Return by default. The deadline to ship out the parcel.<br /></p>
  recipient_address (object): <p>This object contains detailed breakdown for the recipient address.<br /></p>
    name (string): <p>Recipient's name for the address.<br /></p>
    phone (string): <p>Recipient's phone number input when booking was placed.<br /></p>
    town (string): <p>The town of the recipient's address. Whether there is a town will depend on the region and/or country.<br /></p>
    district (string): <p>The district of the recipient's address. Whether there is a district will depend on the region and/or country.<br /></p>
    city (string): <p>The city of the recipient's address. Whether there is a city will depend on the region and/or country.<br /></p>
    state (string): <p>The state/province of the recipient's address. Whether there is a state/province will depend on the region and/or country.<br /></p>
    region (string): <p>The two-digit code representing the region of the Recipient.<br /></p>
    zipcode (string): <p>Recipient's postal code.<br /></p>
    full_address (string): <p>The full address of the recipient, including country, state, even street, and etc.<br /></p>
  item_list (object[]): <p>This object contains the detailed breakdown for the result of this API call.<br /></p>
    item_id (int64): <p>Shopee's unique identifier for an item.<br /></p>
    item_name (string): <p>The name of the item.<br /></p>
    item_sku (string): <p>A item SKU (stock keeping unit) is an identifier defined by a seller, sometimes called parent SKU. Item SKU can be assigned to an item in Shopee Listings.<br /></p>
    model_id (int64): <p>ID of the model that belongs to the same item.<br /></p>
    model_name (string): <p>Name of the model that belongs to the same item. A seller can offer models of the same item. For example, the seller could create a fixed-priced listing for a t-shirt design and offer the shirt in different colors and sizes. In this case, each color and size combination is a separate model. Each model can have a different quantity and price.<br /></p>
    model_sku (string): <p>A model SKU (stock keeping unit) is an identifier defined by a seller. It is only intended for the seller's use. Many sellers assign a SKU to an item of a specific type, size, and color, which are models of one item in Shopee Listings.<br /></p>
    model_quantity_purchased (int64): <p>The number of identical items from one listing/item in the same booking.<br /></p>
    weight (float): <p>The weight of the item<br /></p>
    product_location_id (string): <p>The fulfilment warehouse ID(s) of the items in the booking. (Multi-Warehouse sellers only)</p>
    image_info (object): <p>Image info of the product.<br /></p>
      image_url (string): <p>The image url of the product. Default to be variation image, if the model does not have a variation image, will use an item main image instead.<br /></p>
  dropshipper (string): <p>For Indonesia bookings only. The name of the dropshipper.<br /></p>
  dropshipper_phone (string): <p>The phone number of dropshipper, could be empty.<br /></p>
  cancel_by (string): <p>Could be one of buyer, seller, system or Ops.<br /></p>
  cancel_reason (string): <p>Use this field to get reason for buyer, seller, and system cancellation.<br /></p>
  fulfillment_flag (string): <p>Use this field to indicate the booking is fulfilled by shopee or seller. Applicable values:&nbsp;fulfilled_by_shopee, fulfilled_by_cb_seller, fulfilled_by_local_seller.<br /></p>
  pickup_done_time (timestamp): <p>The timestamp when pickup is done.<br /></p>
## Response Sample
```json
{
	"request_id": "a8e1b94f51d64540bf5762abe7783073",
	"error": "common.error_auth",
	"message": "Invalid access_token.",
	"response": {
		"booking_list": [
			{
				"booking_sn": "201214JASXYXY6",
				"order_sn": "201218V2Y6E59M",
				"region": "MY",
				"booking_status": "CANCELLED",
				"match_status": "MATCH_PENDING",
				"shipping_carrier": "Standard Delivery",
				"create_time": 1607930885,
				"update_time": 1608134691,
				"recipient_address": {
					"name": "Max",
					"phone": "3828203",
					"town": "Sara",
					"district": "Dada",
					"city": "Asajaya",
					"state": "Sarawak",
					"region": "MY",
					"zipcode": "40009",
					"full_address": "C-15-14 BLOK C JALAN 30/146, Asajaya, 40009, Sarawak"
				},
				"item_list": [
					{
						"item_name": "backpack",
						"item_sku": "sku",
						"model_name": "-",
						"model_sku": "-",
						"weight": 12,
						"product_location_id": "-",
						"image_info": {
							"image_url": "-"
						}
					}
				],
				"dropshipper": "-",
				"dropshipper_phone": "-",
				"cancel_by": "system",
				"cancel_reason": "BACKEND_LOGISTICS_NOT_STARTED",
				"fulfillment_flag": "fulfilled_by_shopee",
				"pickup_done_time": 0
			}
		]
	},
	"warning": "string[]"
}
```

# v2.order.get_booking_list
method: GET
path: /api/v2/order/get_booking_list
define: Use this api to search bookings. You may also filter them by status, if needed.
## Request Parameters
- time_range_field (string) required=True
  sample: create_time
  desc: <p>The kind of time_from and time_to.&nbsp;Available value: create_time, update_time.<br /></p>
- time_from (int64) required=True
  sample: 1607235072
  desc: <p>The time_from and time_to fields specify a date range for retrieving bookings (based on the time_range_field). The time_from field is the starting date range. The maximum date range that may be specified with the time_from and time_to fields is 15 days.<br /></p>
- time_to (int64) required=True
  sample: 1608271872
  desc: <p>The time_from and time_to fields specify a date range for retrieving bookings (based on the time_range_field). The time_from field is the starting date range. The maximum date range that may be specified with the time_from and time_to fields is 15 days.</p>
- page_size (int32) required=True
  sample: 20
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., per call). This integer value is used to specify the maximum number of entries to return in a single "page" of data.The limit of page_size if between 1 and 100.<br /></p>
- cursor (string) required=False
  sample: ""
  desc: <p>Specifies the starting entry of data to return in the current call. Default is "". If data is more than one page, the offset can be some entry to start next call.<br /></p>
- booking_status (string) required=False
  sample: READY_TO_SHIP
  desc: <p>The booking_status filter for retrieving bookings and each one only every request. Available value: READY_TO_SHIP/PROCESSED/SHIPPED/CANCELLED/MATCHED<br /></p>
## Response Parameters
more (boolean): <p>This is to indicate whether the booking list is more than one page. If this value is true, you may want to continue to check next page to retrieve bookings.<br /></p>
booking_list (object[]): 
  booking_sn (string): <p>Shopee's unique identifier for a booking.<br /></p>
  order_sn (string): <p>Shopee's unique identifier for an order. Only return if booking_status is MATCHED.<br /></p>
  booking_status (string): <p>The booking_status filter for retrieving booking and each one only every request. Available value: READY_TO_SHIP/PROCESSED/SHIPPED/CANCELLED/MATCHED<br /></p>
  next_cursor (string): <p>If more is true, you should pass the next_cursor in the next request as cursor. The value of next_cursor will be empty string when more is false.<br /></p>
## Response Sample
```json
{
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"error": "common.error_auth",
	"message": "Invalid access_token.",
	"response": {
		"more": false,
		"booking_list": [
			{
				"booking_sn": "201218V2Y6E59M",
				"order_sn": "201218V2Y6E59M",
				"booking_status": "READY_TO_SHIP",
				"next_cursor": "20"
			}
		]
	}
}
```

# v2.order.get_buyer_invoice_info
method: POST
path: /api/v2/order/get_buyer_invoice_info
define: {"content":"<p>API to obtain buyer submitted invoice info for VN, TH and PH local sellers only.</p>","raw_content":[{"name":"paragraph","children":[{"data":"API to obtain buyer submitted invoice info for VN, TH and PH local sellers only."}]}]}
## Request Parameters
- queries (object[]) required=yes
  sample: 
  desc: 
    - order_sn (string) required=True
      sample: 220314U0G6UNMN
      desc: <p>Shopee's unique identifier for an order.<br /></p>
## Response Parameters
## Response Sample
```json
{
    "request_id": "a2c45ca2683caf1651ecab5a4d5942ce",
    "error": "",
    "message": "",
    "invoice_info_list": [
        {
            "order_sn": "2209160VNPKXF7",
            "invoice_type": "personal",
            "invoice_detail": {
                "name": "Kevin Yap",
                "email": "testing.just@op.pl",
                "address": "Ordona 7B Warszawa, Warszawa, 01237",
                "phone_number": "",
                "tax_id": "",
                "address_breakdown": {
                    "region": "Poland",
                    "state": "",
                    "city": "Warszawa",
                    "district": "",
                    "town": "Warszawa",
                    "postcode": "01237",
                    "detailed_address": "Ordona 7B Warszawa",
                    "additional_info": "",
                    "full_address": "Ordona 7B Warszawa, Warszawa, 01237"
                }
            },
            "is_requested": false,
            "error": ""
        }
    ]
}
```

# v2.order.get_estimate_cancel_value
method: POST
path: /api/v2/order/get_estimate_cancel_value
define: {"content":"<p>Returns the estimated refund value for a partial order cancellation given the specified items to cancel.</p>","raw_content":[{"name":"paragraph","children":[{"data":"Returns the estimated refund value for a partial order cancellation given the specified items to cancel."}]}]}
## Request Parameters
- order_sn (string) required=True
  sample: 2012300NQJVTYN
  desc: <p>Shopee's unique identifier for an order.</p>
- partial_cancel_item_list (object[]) required=True
  sample: 
  desc: <p>The list of item models and quantities for which the seller wants to estimate the cancellation value before submitting the actual partial cancellation request.</p>
    - item_id (int64) required=True
      sample: 1680783
      desc: <p>The unique identifier of the item to be included in the estimated cancellation value calculation.</p>
    - model_id (int64) required=True
      sample: 327890123
      desc: <p>The unique identifier of the model to be included in the estimated cancellation value calculation.</p>
    - order_item_id (int64) required=False
      sample: 
      desc: <p>The identify of order item. For items in one same bundle deal promotion, the order_item_id should share the same id, such as 1,2. For items not in bundle deal promotion, the order_item_id should be the same as item_id.</p>
    - promotion_group_id (int64) required=False
      sample: 
      desc: <p>The identify of product promotion.It's required for add on deal and bundle deal items.<br />For items in one same add on deal or bundle deal promotion, the promotion_group_id should share the same id. For items not in add on deal or bundle deal promotion, the promotion_group_id should be 0. And the data is from promotion_group_id of v2,order.get_order_detail.</p>
    - model_quantity (int64) required=True
      sample: 2
      desc: <p>The quantity of the specified item model to be included in the estimated cancellation value calculation.</p>
## Response Parameters
cancel_value_price (string): <p>The estimated cancellation value for the selected item quantities. This value is calculated before the actual cancellation is submitted and can be used by sellers to preview the expected cancellation amount and support partial cancellation confirmation.</p>
## Response Sample
```json
{
	"cancel_value_price": "1000"
}
```

# v2.order.get_fbs_invoices_result
method: GET
path: /api/v2/order/get_fbs_invoices_result
define: This API allows you to consult the status of a previously requested batch download for FBS tax documents.
## Request Parameters
- request_id_list (object) required=True
  sample: 
  desc: <p>-</p>
    - request_id (int64[]) required=True
      sample: [123,234,456]
      desc: <p>A list of integers representing the request IDs to be queried.</p>
## Response Parameters
## Response Sample
```json
(none)
```

# v2.order.get_order_detail
method: GET
path: /api/v2/order/get_order_detail
define: {"content":"<p>Use this api to get order detail.</p>","raw_content":[{"name":"paragraph","children":[{"data":"Use this api to get order detail."}]}]}
## Request Parameters
- order_sn_list (string) required=True
  sample: 201214JAJXU6G7,201214JASXYXY6
  desc: The set of order_sn. If there are multiple order_sn, you need to use English comma to connect them. limit [1,50]
- request_order_status_pending (boolean) required=False
  sample: true
  desc: <p>Compatible parameter during migration period, send True will let API support PENDING status and return&nbsp; pending_terms, send False or don’t send will fallback to old logic</p>
- response_optional_fields (string) required=False
  sample: total_amount
  desc: <p>a response fields you want to get. Please select from the below response parameters. If you input an object field, all the params under it will be included automatically in the response. If there are multiple response fields you want to get, you need to use English comma to connect them.  Available values: buyer_user_id,buyer_username,estimated_shipping_fee,recipient_address,actual_shipping_fee ,goods_to_declare,note,note_update_time,item_list,pay_time,dropshipper, dropshipper_phone,split_up,buyer_cancel_reason,cancel_by,cancel_reason,actual_shipping_fee_confirmed,buyer_cpf_id,fulfillment_flag,pickup_done_time,package_list,shipping_carrier,payment_method,total_amount,buyer_username,invoice_data,order_chargeable_weight_gram,return_request_due_date,edt,payment_info,international_label</p>
## Response Parameters
order_list (object[]): The list of orders.
  order_sn (string): Return by default. Shopee's unique identifier for an order.	
  region (string): Return by default. The two-digit code representing the region where the order was made.	
  currency (string): Return by default. The three-digit code representing the currency unit for which the order was paid.	
  cod (boolean): Return by default. This value indicates whether the order was a COD (cash on delivery) order.	
  total_amount (float): The total amount paid by the buyer for the order. This amount includes the total sale price of items, shipping cost beared by buyer; and offset by Shopee promotions if applicable. This value will only return after the buyer has completed payment for the order.	
  pending_terms (string[]): <p>The list of pending terms. Applicable values:</p><p>- SYSTEM_PENDING: Under Shopee internal processing.</p><p>- KYC_PENDING: Under KYC checking (TW CB order only).</p><p>- ARRANGE_SHIPMENT_PENDING: Temporarily held due to 3PL capacity constraints.</p>
  pending_description (string[]): <p>The value of this field is the description of pending reason corresponding with pending terms. Applicable values:&nbsp;</p><p>- For SYSTEM_PENDING: Order is being processed by Shopee.</p><p>- For KYC_PENDING: Order is pending buyer TW KYC pre-authorization.</p><p>- For ARRANGE_SHIPMENT_PENDING: Allocating delivery resources due to high order volume. Label print will be available within 4 days a
  order_status (string): Return by default. Enumerated type that defines the current status of the order.	
  shipping_carrier (string): <p>The logistics service provider that the buyer selected for the order to deliver items.&nbsp;</p><p><br /></p><p>Note: If logistics_channel_id is 90021, 90025 or 90026, service_code will be appended,&nbsp;e.g., Entrega Turbo - M1020.</p>
  payment_method (string): The payment method that the buyer selected to pay for the order. Applicable values: See Data Definition- Payment Methods.	
  estimated_shipping_fee (float): The estimated shipping fee is an estimation calculated by Shopee based on specific logistics courier's standard.	
  message_to_seller (string): Return by default. Message to seller.	
  create_time (timestamp): Return by default. Timestamp that indicates the date and time that the order was created.	
  update_time (timestamp): Return by default. Timestamp that indicates the last time that there was a change in value of order, such as order status changed from 'Paid' to 'Completed'.	
  days_to_ship (int32): Return by default. Shipping preparation time set by the seller when listing item on Shopee.	
  ship_by_date (timestamp): Return by default. The deadline to ship out the parcel.	
  buyer_user_id (int64): <p>The user id of buyer of this order, will be empty if it is a non-integrated order in TW region.</p>
  buyer_username (string): <p>The name of buyer, will be masked as "****" if it is a non-integrated order in TW region.</p>
  recipient_address (object): <p>This object contains detailed breakdown for the recipient address.<br />Different parameters might be masked according to each market and kind of seller.<br /><br />For TW region integrated channel orders will be all masked as "****". More details may refer the announcement.<br /></p>
    name (string): Recipient's name for the address.	
    phone (string): <p>Recipient's phone number input when order was placed.<br />[Only for TW non-integrated channel] Will return "****" when the "virtual_contact_number" is available<br /></p>
    town (string):  The town of the recipient's address. Whether there is a town will depend on the region and/or country.	
    district (string): The district of the recipient's address. Whether there is a district will depend on the region and/or country.	
    city (string): The city of the recipient's address. Whether there is a city will depend on the region and/or country.	
    state (string): The state/province of the recipient's address. Whether there is a state/province will depend on the region and/or country.	
    region (string): The two-digit code representing the region of the Recipient.	
    zipcode (string): Recipient's postal code.	
    full_address (string): The full address of the recipient, including country, state, even street, and etc.	
    geolocation (object): <p>Geolocation info. Only available for logistics_channel_id 90026.</p>
      latitude (float): <p>Latitude.</p>
      longitude (float): <p>Longitude.</p>
  actual_shipping_fee (float): The actual shipping fee of the order if available from external logistics partners.	
  goods_to_declare (boolean): Only work for cross-border order.This value indicates whether the order contains goods that are required to declare at customs. "T" means true and it will mark as "T" on the shipping label; "F" means false and it will mark as "P" on the shipping label. This value is accurate ONLY AFTER the order trackingNo is generated, please capture this value AFTER your retrieve the trackingNo.	
  note (string): The note seller made for own reference.	
  note_update_time (timestamp): Update time for the note.	
  item_list (object[]): This object contains the detailed breakdown for the result of this API call.	
    item_id (int64): Shopee's unique identifier for an item.
    item_name (string): The name of the item.
    item_sku (string):  A item SKU (stock keeping unit) is an identifier defined by a seller, sometimes called parent SKU. Item SKU can be assigned to an item in Shopee Listings.	
    model_id (int64): ID of the model that belongs to the same item.	
    model_name (string): Name of the model that belongs to the same item. A seller can offer models of the same item. For example, the seller could create a fixed-priced listing for a t-shirt design and offer the shirt in different colors and sizes. In this case, each color and size combination is a separate model. Each model can have a different quantity and price.	
    model_sku (string): A model SKU (stock keeping unit) is an identifier defined by a seller. It is only intended for the seller's use. Many sellers assign a SKU to an item of a specific type, size, and color, which are models of one item in Shopee Listings.	
    model_quantity_purchased (int32): The number of identical items purchased at the same time by the same buyer from one listing/item.	
    is_fulfillment_mapping (boolean): <p>Flag indicating whether the item contains any bundle items configured with Fulfillment Mapping (FFM). Returns 'true' if the item uses FFM logic, 'false' otherwise. Field will only be returned if shop is whitelisted.</p>
    bundle_sku_id (string): <p>The unique identifier (SKU ID) of the front-facing Bundle SKU purchased by the buyer on Shopee. Field will only be returned if shop is whitelisted and is_fulfillment_mapping returns true.</p>
    components (object[]): <p>List of underlying Parent SKUs (component level) associated with the mapped Bundle SKU, used by WMS/ERP for physical picking and fulfillment. If is_fulfillment_mapping returns 'false', this array will not be returned. Array will only be returned if shop is whitelisted and is_fulfillment_mapping returns true.</p>
      parent_sku_id (string): <p>The unique identifier (SKU ID) of the underlying physical component item (Parent SKU).</p>
      barcode_upc (string): <p>The physical barcode or UPC of the Parent SKU, used for scanning and inventory picking in the warehouse.</p>
      quantity (int64): <p>The mapping ratio/quantity of this specific Parent SKU required for ONE unit of the Bundle SKU (e.g., if Bundle A contains 2 units of Parent SKU B, quantity = 2)</p>
      warehouse_id (string): <p>The ID of the warehouse where the Parent SKU component is located/stored.</p>
      mapping_type (string): <p>The structure/type of mapping defined for the bundle. Available values:</p><p>1: Group</p><p>2: Lucky bag</p><p>3: Mapping List</p>
    model_original_price (float): The original price of the item in the listing currency.	
    model_discounted_price (float): The after-discount price of the item in the listing currency. If there is no discount, this value will be same as that of model_original_price. In case of bundle deal item, this value will return 0 as by design bundle deal discount will not be breakdown to item/model level. Due to technical restriction, the value will return the price before bundle deal if we don't configure it to 0. Please call G
    wholesale (boolean): This value indicates whether buyer buy the order item in wholesale price.	
    weight (float): The weight of the item	
    add_on_deal (boolean): To indicate if this item belongs to an addon deal.	
    main_item (boolean): To indicate if this item is main item or sub item. True means main item, false means sub item.	
    add_on_deal_id (int64): A unique ID to distinguish groups of items in Cart, and Order. (e.g. AddOnDeal)	
    promotion_type (string): <p>Available type：product_promotion, flash_sale, bundle_deal, add_on_deal_main, add_on_deal_sub.</p><p><br /></p><p>For items which attend multiple promotions will only show one promotion, the order of priority is:&nbsp;</p><p>bundle_deal &gt; add_on_deal_main &gt; add_on_deal_sub &gt; product_promotion &gt;flash_sale</p>
    promotion_id (int64): The ID of the promotion.	
    order_item_id (int64): The identify of order item.
    line_item_id (int64): <p>The identity of order item. In case the order item is a bundle deal, this value will be unique to distinguish the order item</p>
    promotion_group_id (int32): The identify of product promotion.
    image_info (object): Image info of the product.
      image_url (string): The image url of the product. Default to be variation image, if the model does not have a variation image, will use an item main image instead.
    product_location_id (string): The fulfilment warehouse ID(s) of the items in the order. (Multi-Warehouse sellers only)
    is_prescription_item (boolean): <p>To indicate if this item is prescription item. Only for PH, TH, ID local shop.<br /></p>
    error_in_fetching_is_prescription_item (boolean): <p>To indicate if there was an error when validating whether this item is prescription. Default false. If is_prescription_item=false and this field is true, the item's prescription status is uncertain (label service call failed). Only for TH, PH, ID local shop.</p>
    consultation_id (string): <p>An identifier of teleconsultation session which buyer did to order this item. Empty if item is not ordered through teleconsultation session</p>
    is_b2c_owned_item (boolean): <p>determine if item is B2C_shop_item</p><p>It should be `<b>is_b2c_shop_item</b>` but it was a bug from dev. Then now it's <b>is_b2c_owned_item</b></p>
    promotion_list (object[]): 
      promotion_type (string): <p>Indicates the type of item or package level promotion applied to a product. Each item can be associated with at most one item promotion and one package promotion at a time.<br /><br />Item Promotions:</p><p>low_price_promotion</p><p>deep_discount</p><p>platform_sale</p><p>seller_discount</p><p>flash_sale</p><p>wholesale</p><p>welcome_package_free_gift</p><p>brand_flash_sale</p><p>in_shop_flash_
      promotion_id (int64): <p>Represents the unique identifier of a specific promotion applied to an item. Each promotion_id corresponds to a distinct promotion rule or campaign, defined under a particular promotion_type. The value is expressed in a numeric string format.</p>
    hot_listing_item (boolean): <p>[Only for PH,TH,VN,MY,BR,TW] True if the item is hot listing.</p>
    active_qty (int32): <p>The quantity of the item model that remains active in the order and is still expected to be fulfilled.</p>
    cancel_requested_qty (int32): <p>The quantity of the item model that is currently under a cancellation request but has not yet reached the final cancelled status.</p>
    cancelled_qty (int32): <p>The quantity of the item model that has already been successfully cancelled.</p>
    return_requested_qty (int32): <p>The quantity of the item model that is currently under a return/refund request.</p>
    returned_qty (int32): <p>The quantity of the item model that has already been successfully returned through the return/refund process.</p>
    imei_list (string[]): <p>IMEI (International Mobile Equipment Identity) assigned to the item. Only for certain FBS shops.&nbsp; If item does not have IMEl or IMEl parcel is not yet outbound from warehouse, return empty.</p>
  pay_time (timestamp): The time when the order status is updated from UNPAID to PAID. This value is NULL when order is not paid yet.	
  dropshipper (string): For Indonesia orders only. The name of the dropshipper.	
  dropshipper_phone (string): The phone number of dropshipper, could be empty.
  split_up (boolean): To indicate whether this order is split to fullfil order(forder) level. Call GetForderInfo if it's "true".	
  buyer_cancel_reason (string): Cancel reason from buyer, could be empty.
  cancel_by (string): Could be one of buyer, seller, system or Ops.	
  cancel_reason (string): Use this field to get reason for buyer, seller, and system cancellation.	
  actual_shipping_fee_confirmed (boolean): Use this filed to judge whether the actual_shipping_fee is confirmed.	
  buyer_cpf_id (string): Buyer's CPF number for taxation and invoice purposes. Only for Brazil order.	
  fulfillment_flag (string): Use this field to indicate the order is fulfilled by shopee or seller. Applicable values: fulfilled_by_shopee, fulfilled_by_cb_seller, fulfilled_by_local_seller.	
  pickup_done_time (timestamp): The timestamp when pickup is done.
  package_list (object[]): The list of package under an order
    package_number (string): Shopee's unique identifier for the package under an order.
    logistics_status (string): The Shopee logistics status for the order. Applicable values: See Data Definition-LogisticsStatus.
    logistics_channel_id (int64): <p>The identity of logistic channel.</p>
    shipping_carrier (string): <p>The logistics service provider that the buyer selected for the order to deliver items.&nbsp;</p><p><br /></p><p>Note: If logistics_channel_id is 90021, 90025 or 90026, service_code will be appended,&nbsp;e.g., Entrega Turbo - M1020.</p>
    allow_self_design_awb (boolean): <p>To indicate whether the package allows for self-designed AWB, if allow_self_design_awb returns false, it means that the package does not allow for self-designed AWB and only the system-AWB can be used.</p>
    item_list (object[]): The lis of items.
      item_id (int64): Shopee's unique identifier for an item.
      model_id (int64): Shopee's unique identifier for a model.
      model_quantity (int32): <p>The number of identical items/variations purchased at the same time by the same buyer from one listing/item.</p>
      order_item_id (int64): <p>The identify of order item. For items in one same bundle deal promotion, the order_item_id should share the same id, such as 1,2. For items not in bundle deal promotion, the order_item_id should be the same as item_id.<br /></p>
      promotion_group_id (int32): <p>The identify of product promotion.<br /></p>
      product_location_id (string): <p>The warehouse ID of the item.<br /></p>
    parcel_chargeable_weight (int): display weight used to calculate ASF for this parcel
    group_shipment_id (int64): <p>The common identifier for multiple orders combined in the same parcel.<br /></p>
    virtual_contact_number (string): <p>[Only for TW non-integrated channel] The virtual phone number to contact the recipient.<br /></p>
    package_query_number (string): <p>[Only for TW non-integrated channel] The query number used in virtual phone number calls to contact the recipient of this package.<br /></p>
    sorting_group (string): <p>[Only for TW 30029 channel] This field indicate the sorting group value of the package. This field is only available for logistics_channel_id = 30029 and after the package has been arranged for shipment.</p>
  invoice_data (object): The invoice data of the order.
    number (string): The number of the invoice.
    series_number (string): The series number of the invoice.
    access_key (string): The access key of the invoice.
    issue_date (timestamp): The issue date of the invoice.
    total_value (float): The total value of the invoice.
    products_total_value (float): The products total value of the invoice.
    tax_code (string): The tax code for the invoice.
    status (string): <p>The invoice statuses should be:</p><p>- valid (The invoice sent is valid)</p><p>-&nbsp;pending (System is waiting to receive the invoice)</p>
    pending_reason (string): <p>It's the failed reason if status is pending<strong></strong></p>
  checkout_shipping_carrier (string): For non masking order, the logistics service provider that the buyer selected for the order to deliver items.  For masking order, the logistics service type that the buyer selected for the order to deliver items.
  reverse_shipping_fee (float): Shopee charges the reverse shipping fee for the returned order.The value of this field will be non-negative.
  order_chargeable_weight_gram (int): display weight used to calculate ASF for this order
  prescription_check_status (int): <p>Prescription check status. For ID, PH whitelisted sellers, the applicable values:</p><p>0: NONE</p><p>1: PASSED</p><p>2: FAILED</p><p>For TH whitelisted sellers, the applicable values:</p><p>0: NONE</p><p>1: PASSED<strong></strong></p>
  pharmacist_name (string): <p>Name of the Pharmacist for Prescription Order.</p>
  prescription_images (string[]): <p>Return prescription images of this order, only for ID and PH whitelist sellers.</p><p><br /></p><p>Please add the prefix to review:</p><p>for ID:&nbsp;<a href="https://cf.shopee.co.id/file/+prescription_image" target="_blank" style="font-size:14px;">https://cf.shopee.co.id/file/+prescription_image</a></p><p>for PH:<a href="https://cf.shopee.co.id/file/+prescription_image" target="_blank" style=
  prescription_approval_time (timestamp): <p>Time of when the prescription is approved.</p>
  prescription_rejection_time (timestamp): <p>Time of when the prescription is rejected.</p>
  prescription_reject_reason (string): <p>Return the reason why a prescription is rejected. If there is no rejection reason, return empty.Only for ID and PH whitelist sellers</p>
  is_buyer_shop_collection (boolean): <p>To indicate if this order is buyer self collection at store order</p>
  buyer_proof_of_collection (string[]): <p>The image url of the buyer self collection at the store.</p>
  edt_from (timestamp): <p>Earliest estimated delivery date of orders (only available for BR region)<br /></p>
  edt_to (timestamp): <p>Latest estimated delivery time of orders (only available for BR region)<br /></p>
  booking_sn (string): <p>Return by default. Shopee's unique identifier for a booking.</p><p>Only returned for advance fulfilment matched order only.</p>
  advance_package (boolean): <p>Indicate whether order will be fulfilled using advance fulfilment stock or not. If value is true, order will be matched with a booking and seller should not arrange shipment.</p>
  return_request_due_date (timestamp): <p>This field represents the deadline for buyers to initiate returns and refunds after order is completed.</p><p><br /></p><p>The “return_request_due_date” response parameter will be returned if the requested order meets&nbsp;<b>ALL&nbsp;the conditions</b>&nbsp;below:</p><p>- The status of the order is COMPLETED</p><p>- The return refund eligibility of the order is true</p><p><br /></p><p>If you h
  payment_info (object[]): <p>[Only for BR] List of payment information, to follow&nbsp;<a href="https://drive.google.com/file/d/1VfqlbmXr3XR6BkpKOPUbLCgjiqvsBbLd/view?usp=sharing" target="_blank">NT 2025.001</a>&nbsp;(BR government invoice rules).</p>
    payment_method (string): <p>[Only for BR] Payment method used in the order, such as Credit Card, Debit Card, Pix, etc.</p>
    payment_processor_register (string): <p>[Only for BR] CNPJ of the payment processor handling the transaction.</p>
    card_brand (string): <p>[Only for BR] Card brand for credit or debit transactions, such as VISA, MASTER, etc. Empty string for Pix payments.</p>
    transaction_id (string): <p>[Only for BR] Payment authorization code generated by the bank or payment processor to validate the transaction.</p>
    payment_amount (float): <p>[Only for BR] Amount paid by the corresponding payment method.<br /></p>
  hot_listing_order (boolean): <p>[Only for PH,TH,VN,MY,BR,TW] True if the order includes hot listing item.</p>
  is_international (boolean): <p>[Only for BR] Indicate if the order is SIP order. This field will only be returned if international_label is included in response_optional_field in the request.</p>
  can_full_cancel_order (boolean): <p>Indicates whether the order can be full cancelled:&nbsp;</p><p>-&nbsp;If this value is true, seller can cancel the entire order</p><p>- If the value is false, full order cancellation is not available for the order</p>
  can_partial_cancel_order (boolean): <p>Indicates whether the order is eligible for partial cancellation. This value is determined by both the system eligibility check and the buyer’s out-of-stock handling preference.&nbsp;</p><p>- If this value is true, seller can cancel selected out-of-stock item quantities while continuing to fulfill the remaining items.&nbsp;</p><p>- If this value is false, partial cancellation is not allowed.</p
  buyer_preference_for_partial_cancellation (int64): <p>Indicates the buyer’s preference for handling out-of-stock items in the order. Applicable values:</p><p>0 = Ship Available Items Only (The buyer allows the seller to cancel unavailable items and continue shipping the remaining available items)</p><p>1 = Cancel The Entire Order (The buyer does not allow partial cancellation. If any item is unavailable, the seller should cancel the entire order i
  affiliate_sample_type (int32): <p>Indicates that this order is a refundable sample  order. Applicable values:</p><p>0 = Order is not a refundable sample order</p><p>1 = Order is a refundable sample order</p>
## Response Sample
```json
{
{
    "error": "",
    "message": "",
    "request_id": "023c50ace933ba38473a5fb2a7dc8821",
    "response": {
        "order_list": [
            {
                "actual_shipping_fee_confirmed": true,
                "buyer_cancel_reason": "",
                "buyer_cpf_id": null,
                "buyer_user_id": 1170319091,
                "buyer_username": "xt4fdsf96j",
                "cancel_by": "",
                "cancel_reason": "",
                "cod": true,
                "create_time": 1712601591,
                "currency": "VND",
                "days_to_ship": 2,
                "dropshipper": null,
                "dropshipper_phone": null,
                "estimated_shipping_fee": 5000,
                "fulfillment_flag": "fulfilled_by_local_seller",
                "goods_to_declare": false,
                "invoice_data": null,
                "item_list": [
                    {
                        "add_on_deal": false,
                        "add_on_deal_id": 0,
                        "image_info": {
                            "image_url": "https://cf.shopee.vn/file/vn-11134207-7qukw-lf6guphtf6oad3_tn"
                        },
                        "is_b2c_owned_item": false,
                        "is_prescription_item": false,
                        "item_id": 23620853561,
                        "item_name": "🦋giảm giá🦋Kem nở ngực SADOER enlarging breast cream Papaya / Coconut essence 60g Chiết xuất đu đủ, cùi dừa, nở ngực, kem nâng ngực nhanh",
                        "item_sku": "",
                        "main_item": false,
                        "model_discounted_price": 48000,
                        "model_id": 221404189791,
                        "model_name": "60g（Papaya）",
                        "model_original_price": 300000,
                        "model_quantity_purchased": 1,
                        "model_sku": "QAZ-SADOER-05",
                        "order_item_id": 23620853561,
                        "product_location_id": [
                            "VN10XX2UZ"
                        ],
                        "promotion_group_id": 0,
                        "promotion_id": 779222207758537,
                        "promotion_type": "flash_sale",
                        "weight": 0.01,
                        "wholesale": false
                    }
                ],
                "message_to_seller": "",
                "note": "",
                "note_update_time": 0,
                "order_sn": "2404098R48U37H",
                "order_status": "COMPLETED",
                "package_list": [
                    {
                        "group_shipment_id": null,
                        "item_list": [
                            {
                                "item_id": 23620853561,
                                "model_id": 221404189791,
                                "model_quantity": 1,
                                "order_item_id": 23620853561,
                                "product_location_id": "VN10XX2UZ",
                                "promotion_group_id": 0
                            }
                        ],
                        "logistics_status": "LOGISTICS_DELIVERY_DONE",
                        "package_number": "OFG166300791210964",
                        "parcel_chargeable_weight_gram": 10,
                        "shipping_carrier": "5-Day Delivery (SPX)",
                        "logistics_channel_id": 18080
                        "allow_self_design_awb": true,
			"sorting_group": "North"
                    }
                ],
                "pay_time": 1712817766,
                "payment_method": "Cash on Delivery",
                "pickup_done_time": 1712726577,
                "recipient_address": {
                    "city": "Huyện Phước Long",
                    "district": "Xã Phong Thạnh Tây B",
                    "full_address": "Ấp******",
                    "name": "P******n",
                    "phone": "******64",
                    "region": "VN",
                    "state": "Bạc Liêu",
                    "town": "",
                    "zipcode": ""
                },
                "region": "VN",
                "reverse_shipping_fee": 0,
                "ship_by_date": 1712671200,
                "shipping_carrier": "Giao Hàng Nhanh",
                "split_up": false,
                "total_amount": 32119,
                "update_time": 1713139948
            }
        ]
    }
}
```

# v2.order.get_package_detail
method: GET
path: /api/v2/order/get_package_detail
define: {"content":"<p>Use this api to get package detail.<br>&nbsp;</p>","raw_content":[{"name":"paragraph","children":[{"data":"Use this api to get package detail."},{"name":"softBreak"},{"data":" "}]}]}
## Request Parameters
- package_number_list (string) required=True
  sample: OFG1156498731071468,OFG199593509207187
  desc: <p>The set of package_number. If there are multiple package_number, you need to use English comma to connect them. limit [1,50]</p>
## Response Parameters
package_list (object[]): <p>The list of packages.</p>
  order_sn (string): <p>Shopee's unique identifier for an order.</p>
  package_number (string): <p>Shopee's unique identifier for the package under an order.</p>
  fulfillment_status (string): <p>The Shopee fulfillment status for the package. Applicable values: See V2.0 Data Definition - PackageFulfillmentStatus.</p>
  update_time (int64): <p>Timestamp that indicates the last time that there was a change in value of package.</p>
  logistics_channel_id (int64): <p>The identity of logistic channel.</p>
  shipping_carrier (string): <p>The logistics service provider that the buyer selected for the package to deliver items.&nbsp;</p><p><br /></p><p>Note: If logistics_channel_id is 90021, 90025 or 90026, service_code will be appended, e.g., Entrega Turbo - M1020.</p>
  allow_self_design_awb (boolean): <p>To indicate whether the package allows for self-designed AWB, if allow_self_design_awb returns false, it means that the package does not allow for self-designed AWB and only the system-AWB can be used.</p>
  days_to_ship (int64): <p>Shipping preparation time set by the seller when listing item on Shopee.<br /></p>
  ship_by_date (int64): <p>The deadline to ship out the package.</p>
  pending_terms (string[]): <p>The list of pending terms. Applicable values:</p><p>- SYSTEM_PENDING: Under Shopee internal processing.</p><p>- KYC_PENDING: Under KYC checking (TW CB order only).</p><p>- ARRANGE_SHIPMENT_PENDING: Temporarily held due to 3PL capacity constraints.</p>
  pending_description (string[]): <p>The value of this field is the description of pending reason corresponding with pending terms. Applicable values:&nbsp;</p><p>- For SYSTEM_PENDING: Order is being processed by Shopee.</p><p>- For KYC_PENDING: Order is pending buyer TW KYC pre-authorization.</p><p>- For ARRANGE_SHIPMENT_PENDING: Allocating delivery resources due to high order volume. Label print will be available within 4 days a
  tracking_number (string): <p>The tracking number of this package.<br /></p>
  tracking_number_expiration_date (int64): <p>[TW only] Tracking number expiration date</p>
  pickup_done_time (int64): <p>The timestamp when pickup is done.<br /></p>
  is_split_up (boolean): <p>To indicate whether this parcel is split.<br /></p>
  item_list (object[]): <p>The lis of items in the package.</p>
    item_id (int64): <p>Shopee's unique identifier for an item.</p>
    model_id (int64): <p>Shopee's unique identifier for a model.</p>
    item_sku (string): <p>A item SKU (stock keeping unit) is an identifier defined by a seller, sometimes called parent SKU. Item SKU can be assigned to an item in Shopee Listings.<br /></p>
    model_sku (string): <p>ID of the model that belongs to the same item.<br /></p>
    model_quantity (int64): <p>The number of identical items/variations purchased at the same time by the same buyer from one listing/item.</p>
    is_fulfillment_mapping (boolean): <p>Flag indicating whether the item contains any bundle items configured with Fulfillment Mapping (FFM). Returns 'true' if the item uses FFM logic, 'false' otherwise. Field will only be returned if shop is whitelisted.</p>
    bundle_sku_id (string): <p>The unique identifier (SKU ID) of the front-facing Bundle SKU purchased by the buyer on Shopee. Field will only be returned if shop is whitelisted and is_fulfillment_mapping returns true.</p>
    components (object[]): <p>List of underlying Parent SKUs (component level) associated with the mapped Bundle SKU, used by WMS/ERP for physical picking and fulfillment. If is_fulfillment_mapping returns 'false', this array will not be returned. Array will only be returned if shop is whitelisted and is_fulfillment_mapping returns true.</p>
      parent_sku_id (string): <p>The unique identifier (SKU ID) of the underlying physical component item (Parent SKU).</p>
      barcode_upc (string): <p>The physical barcode or UPC of the Parent SKU, used for scanning and inventory picking in the warehouse.</p>
      quantity (int64): <p>The mapping ratio/quantity of this specific Parent SKU required for ONE unit of the Bundle SKU (e.g., if Bundle A contains 2 units of Parent SKU B, quantity = 2)</p>
      warehouse_id (string): <p>The ID of the warehouse where the Parent SKU component is located/stored.</p>
      mapping_type (string): <p>The structure/type of mapping defined for the bundle. Available values:</p><p>1: Group</p><p>2: Lucky bag</p><p>3: Mapping List</p>
    order_item_id (int64): <p>The identify of order item. For items in one same bundle deal promotion, the order_item_id should share the same id, such as 1,2. For items not in bundle deal promotion, the order_item_id should be the same as item_id.</p>
    promotion_group_id (int64): <p>The identify of product promotion.</p>
    product_location_id (string): <p>The warehouse ID of the item.</p>
    consultation_id (string): <p>An identifier of teleconsultation session which buyer did to order this item. Empty if item is not ordered through teleconsultation session</p>
    is_prescription_item (boolean): <p>To indicate if this item is a prescription item. Default false. Only for PH, TH, ID whitelist shops.</p>
    error_in_fetching_is_prescription_item (boolean): <p>To indicate if there was an error when validating whether this item is prescription. Default false. If is_prescription_item=false and this field is true, the item's prescription status is uncertain (label service call failed).&nbsp;Only for PH, TH, ID whitelist shops.</p>
    prescription_check_status (int32): <p>Prescription check status. For ID, PH whitelisted sellers, the applicable values:</p><p>0: NONE</p><p>1: PASSED</p><p>2: FAILED</p><p>For TH whitelisted sellers, the applicable values:</p><p>0: NONE</p><p>1: PASSED</p>
    prescription_reject_reason (string): <p>Return the reason why a prescription is rejected. If no rejection reason, return empty. Only for ID and PH whitelist sellers.</p>
    imei_list (string[]): <p>IMEI (International Mobile Equipment Identity) assigned to the item. Only for certain FBS shops.&nbsp; If item does not have IMEl or IMEl parcel is not yet outbound from warehouse, return empty.</p>
  recipient_address (object): <p>This object contains detailed breakdown for the recipient address.<br />Different parameters might be masked according to each market and kind of seller.<br /><br />For TW region integrated channel orders will be all masked as "****". More details may refer the announcement.</p>
    name (string): <p>Recipient's name for the address.<br /></p>
    phone (string): <p>Recipient's phone number input when order was placed.</p><p>[Only for TW non-integrated channel] Will return "****" when the "virtual_contact_number" is available</p>
    town (string): <p>The town of the recipient's address. Whether there is a town will depend on the region and/or country.<br /></p>
    district (string): <p>The district of the recipient's address. Whether there is a district will depend on the region and/or country.<br /></p>
    city (string): <p>The city of the recipient's address. Whether there is a city will depend on the region and/or country.<br /></p>
    state (string): <p>The state/province of the recipient's address. Whether there is a state/province will depend on the region and/or country.<br /></p>
    region (string): <p>The two-digit code representing the region of the Recipient.<br /></p>
    zipcode (string): <p>Recipient's postal code.<br /></p>
    full_address (string): <p>The full address of the recipient, including country, state, even street, and etc.<br /></p>
    geolocation (object): <p>Geolocation info. Only available for logistics_channel_id 90026.</p>
      latitude (float): <p>Latitude.</p>
      longitude (float): <p>Longitude.</p>
  parcel_chargeable_weight_gram (int64): <p>display weight used to calculate ASF for this parcel<br /></p>
  group_shipment_id (int64): <p>The common identifier for multiple orders combined in the same parcel.<br /></p>
  virtual_contact_number (string): <p>[Only for TW non-integrated channel] The virtual phone number to contact the recipient.<br /></p>
  package_query_number (string): <p>[Only for TW non-integrated channel] The query number used in virtual phone number calls to contact the recipient of this package.<br /></p>
  sorting_group (string): <p>[Only for TW 30029 channel] This field indicate the sorting group value of the package. This field is only available for logistics_channel_id = 30029 and after the package has been arranged for shipment.</p>
  is_shipment_arranged (boolean): <p>Only effective when the package's logistics_status/fulfillment_status is LOGISTICS_READY.&nbsp;</p><p><br /></p><p>This parameter further distinguishes between two scenarios:</p><p>- true: Package shipment has been arranged (Seller has processed shipment, system is generating tracking number, not yet updated to LOGISTICS_REQUEST_CREATED, no duplicate action needed)</p><p>- false: Package awaiti
  status_info_tag (object): <p>Package shipping urgency tag information.</p>
    tag_id (int32): <p>Shipping urgency tag type, applicable values below:</p><p>0: No tag</p><p>1: Will be cancelled within 1 day</p><p>2: Must ship before the specified timestamp</p><p>3: Shipment delayed</p><p>4: Must ship within the current hour</p><p>5: Will be cancelled at the specified timestamp</p>
    timestamp (timestamp): <p>When tag_id is 2 or 5, returns specific timestamp (e.g., cancel time, shipment deadline); otherwise returns 0.</p>
  can_split_order (boolean): <p>This field indicates whether this order can be split into multiple packages for separate shipment.</p><p>- true: Support splitting, can call v2.order.split_order to execute</p><p>- false: Does not support splitting</p>
  can_unsplit_order (boolean): <p>This field indicates whether this order can be unsplit.</p><p>- true: Support unsplitting, can call v2.order.unsplit_order to execute</p><p>- false: Does not support unsplitting</p>
  is_pre_order (boolean): <p>This field indicates whether this order is a pre-order.</p><p>- true: Pre-order</p><p>- false: Non pre-order</p>
  pharmacist_name (string): <p>Name of the Pharmacist for Prescription Order.</p>
  prescription_images (string[]): <p>Return prescription images of this order, only for ID and PH whitelist sellers.</p><p><br /></p><p>Please add the prefix to review:</p><p>for ID:&nbsp;https://cf.shopee.co.id/file/+prescription_image</p><p>for PH: https://cf.shopee.ph/file/+prescription_image</p>
  prescription_approval_time (timestamp): <p>Time of when the prescription is approved.</p>
  prescription_rejection_time (timestamp): <p>Time of when the prescription is rejected.</p>
  is_buyer_shop_collection (boolean): <p>To indicate if this order is buyer self collection at store order.</p>
  buyer_proof_of_collection (string[]): <p>The image url of the proof for buyer self collection at the store.</p>
  preparation_end_time (timestamp): <p>The system-calculated deadline for package preparation. When the package fulfillment_status/logistics_status changes to "LOGISTICS_READY", the system calculates this time based on the "Preparation Time" configured for the logistics channel of this package.&nbsp;</p><p><br /></p><p>Notes:&nbsp;</p><p>1) Only effective for logistics channels that have Auto Call Driver enabled and Preparation Time
  driver_info (object): <p>After the driver is successfully called, the driver's information will be returned.</p><p><br /></p><p>Note: Data availability depends on the specific 3PL provider; certain fields may be omitted due to provider policies, PII restrictions, or data unavailability.</p>
    driver_name (string): <p>Driver Name</p>
    driver_phone (string): <p>Driver phone number</p>
    vehicle_type (string): <p>Delivery vehicle type</p>
    license_plate (string): <p>License plate number</p>
    courier_photo (string): <p>URL of the driver's photo</p>
    eta_start_time (int64): <p>Earliest estimated arrival time at pickup address</p>
    eta_end_time (int64): <p>Latest estimated arrival time at pickup address</p>
    driver_status (string): <p>Driver status. Applicable values:</p><p>- Allocating Driver<br />- Driver assigned<br />- Driver is on the way<br />- Driver is arrived</p><p>-&nbsp;Driver should arrive by {starting_time} - {end_time}</p>
  can_full_cancel_order (boolean): <p>Indicates whether the order can be full cancelled:&nbsp;</p><p>-&nbsp;If this value is true, seller can cancel the entire order</p><p>- If the value is false, full order cancellation is not available for the order</p>
  can_partial_cancel_order (boolean): <p>Indicates whether the order is eligible for partial cancellation. This value is determined by both the system eligibility check and the buyer’s out-of-stock handling preference.&nbsp;</p><p>- If this value is true, seller can cancel selected out-of-stock item quantities while continuing to fulfill the remaining items.&nbsp;</p><p>- If this value is false, partial cancellation is not allowed.</p
  buyer_preference_for_partial_cancellation (int64): <p>Indicates the buyer’s preference for handling out-of-stock items in the order. Applicable values:</p><p>0 = Ship Available Items Only (The buyer allows the seller to cancel unavailable items and continue shipping the remaining available items)</p><p>1 = Cancel The Entire Order (The buyer does not allow partial cancellation. If any item is unavailable, the seller should cancel the entire order i
  invoice_pending (object): 
    status (string): <p>The invoice statuses should be:</p><p>- valid (The invoice sent is valid)</p><p>-&nbsp;pending (System is waiting to receive the invoice)</p>
    pending_reason (string): <p>It's the failed reason if status is pending</p>
  latest_pickup_time_change_source (string): <p>If the pickup time was last updated by seller or system. Not returned if not applicable.</p>
  pickup_time (int64): <p>The pickup start time for this package. Not returned if not applicable.</p>
## Response Sample
```json
{
	"error": "-",
	"message": "-",
	"request_id": "69ee3f61ec6f4e3f85836391e5b78dbc",
	"response": {
		"package_list": [
			{
				"order_sn": "220831EGF1JMXF",
				"package_number": "OFG1156498731071468",
				"fulfillment_status": "LOGISTICS_READY",
				"update_time": 1661950674,
				"logistics_channel_id": 80008,
				"shipping_carrier": "JNE Trucking (JTR) LPS",
				"allow_self_design_awb": true,
				"days_to_ship": 3,
				"ship_by_date": 1662209873,
				"pending_terms": [
					"SYSTEM_PENDING"
				],
				"pending_description": [
					"Order is being processed by Shopee"
				],
				"tracking_number": "-",
				"tracking_number_expiration_date": 0,
				"pickup_done_time": 0,
				"is_split_up": false,
				"item_list": [
					{
						"item_id": 2200149592,
						"model_id": 0,
						"item_sku": "-",
						"model_sku": "-",
						"model_quantity": 1,
						"order_item_id": 2200149592,
						"promotion_group_id": 0,
						"product_location_id": "-",
						"consultation_id": "-"
					}
				],
				"recipient_address": {
					"name": "b***r",
					"phone": "******78",
					"town": "****",
					"district": "****",
					"city": "****",
					"state": "****",
					"region": "****",
					"zipcode": "****",
					"full_address": "******11",
					"geolocation": {
						"latitude": -23.567851,
						"longitude": -46.6912611
					}
				},
				"parcel_chargeable_weight_gram": 0,
				"group_shipment_id": 0,
				"virtual_contact_number": "-",
				"package_query_number": "false",
				"sorting_group": "North",
				"is_shipment_arranged": false,
				"status_info_tag": {
					"tag_id": 0,
					"timestamp": 0
				},
				"can_split_order": false,
				"can_unsplit_order": false,
				"is_pre_order": false,
				"prescription_images": [
					"-"
				],
				"pharmacist_name": "-",
				"prescription_approval_time": 1767679728656,
				"prescription_rejection_time": 1767679728656,
				"is_buyer_shop_collection": true,
				"buyer_proof_of_collection": [
					"-"
				],
				"preparation_end_time": 1772276400,
				"driver_info": {
					"driver_name": "",
					"driver_phone": "",
					"vehicle_type": "",
					"license_plate": "",
					"courier_photo": "",
					"eta_start_time": 0,
					"eta_end_time": 0,
					"driver_status": "Driver is on the way"
				}
			}
		]
	},
	"warning": "-"
}
```

# v2.order.get_pending_buyer_invoice_order_list
method: GET
path: /api/v2/order/get_pending_buyer_invoice_order_list
define: This endpoint only for PH and BR local sellers only. This API is used for seller to retrieve a list of order IDs that are pending invoice upload.
## Request Parameters
- cursor (string) required=False
  sample: ""
  desc: Specifies the starting entry of data to return in the current call. Default is "". If data is more than one page, the offset can be some entry to start next call.
- page_size (int) required=True limits=1-100
  sample: 10
  desc: Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., per call). This integer value is used to specify the maximum number of entries to return in a single "page" of data.The limit of page_size if between 1 and 100.
## Response Parameters
more (boolean): This is to indicate whether the order list is more than one page. If this value is true, you may want to continue to check next page to retrieve orders.
next_cursor (string): If more is true, you should pass the next_cursor in the next request as cursor. The value of next_cursor will be empty string when more is false.
order_list (object[]): 
  order_sn (string): Shopee's unique identifier for an order.
## Response Sample
```json
{
    "request_id":"asdfs",
    "error":"",
    "message":"",
    "response":{
        "more":true,
        "next_cursor":"20",
        "order_list":[
            {"order_sn":"abc"},
            {"order_sn":"bcd"}
        ]
    }
}
```

# v2.order.get_warehouse_filter_config
method: GET
path: /api/v2/order/get_warehouse_filter_config
define: For multi-warehouse shops, return all warehouses with packages that have not been SHIPPED including product_location_id and address_id. Compared to v2.shop.get_warehouse_detail, it covers some edge cases like warehouse that have been unlinked but still retain packages that have not been SHIPPED, and does not cover some cases like single warehouse with default product_location_id and FBS shop.
## Request Parameters
## Response Parameters
warehouse_filters (object[]): 
  warehouse_name (string): <p>The warehouse name filled in when creating the warehouse address.</p>
  warehouse_type (int32): <p>Type of warehouse. Applicable values:</p><p>- 1: Local Warehouse</p><p>- 2: CB Warehouse</p>
  product_location_id (string): <p>Location identifier for stocks. Different location_ids represent that your addresses are in different item stocks.</p>
  address_id (int64): <p>Identity of address.</p>
  address (string): <p>Detail address of your warehouse.</p>
## Response Sample
```json
{
	"error": "",
	"message": "",
	"request_id": "",
	"response": {
		"warehouse_filters": [
			{
				"warehouse_name": "Warehouse1",
				"warehouse_type": 1,
				"product_location_id": "VN001GGYZ",
				"address_id": 200000016,
				"address": "167/2 Đ. Nguyễn Ảnh Thủ"
			}
		]
	}
}
```

# v2.order.handle_buyer_cancellation
method: POST
path: /api/v2/order/handle_buyer_cancellation
define: Use this api to handle buyer's cancellation application.
## Request Parameters
- order_sn (string) required=True
  sample: 201016F6B94MQK
  desc: Shopee's unique identifier for an order.
- operation (string) required=True
  sample: ACCEPT
  desc: The operation you want to handle.Avaiable value: ACCEPT, REJECT
## Response Parameters
update_time (timestamp): The time when the order is updated.
## Response Sample
```json
{
    "request_id": "b937c04e554847789cbf3fe33a0ad5f1",
    "error": "",
    "message": "",
    "response": {
         "update_time": 14981918191
    }
}
```

# v2.order.handle_prescription_check
method: POST
path: /api/v2/order/handle_prescription_check
define: Use this API to approve or reject a prescription
## Request Parameters
- order_sn (string) required=True
  sample: 
  desc: <p>Shopee's unique identifier for an order.<br /></p>
- is_approved (boolean) required=True
  sample: 
  desc: <p>Approve or reject the prescription. Available values: TRUE, FALSE.<br /></p>
- reject_reason_code (int) required=False
  sample: 
  desc: <p>Reject reason code. Available values:&nbsp;<br /></p><p>1 = Invalid Prescription (counterfeit/incorrect format)</p><p>2 = Incorrect Dosage</p><p>3 = No Prescription</p><p>4 = Unclear Image</p><p>5 = Free Text</p>
- items (object[]) required=False
  sample: 
  desc: <p>The list of invalid items that make the prescription get rejected<br /></p>
    - item_id (int) required=True
      sample: 
      desc: <p>Shopee's unique identifier for an item.<br /></p>
    - model_id (int) required=True
      sample: 
      desc: <p>Shopee's unique identifier for a model of an item.<br /></p>
    - group_id (int) required=True
      sample: 
      desc: <p>The identify of product promotion. For items in one same add on deal promotion, the group_id should share the same id. For items not in add on deal promotion, the group_id should be 0. And the data is from group_id of shopee.orders.GetOrderDetails.<br /></p>
- pharmacist_name (string) required=False
  sample: 
  desc: <p>Full name of the pharmacist.&nbsp;Required for PH and ID Prescription Orders.</p>
- free_text (string) required=False
  sample: 
  desc: <p>The reason for rejecting the prescription. Only usable when the reject_reason_code = 5.</p>
## Response Parameters
is_success (boolean): <p>This is to indicate whether the request has been executed successfully.<br /></p>
## Response Sample
```json
{
    "error": "",
    "message": "",
    "response": {
        "is_success": true
    },
    "request_id": "31e9243595ff6f0ddd375106e8d18920"
}
```

# v2.order.search_package_list
method: POST
path: /api/v2/order/search_package_list
define: {"content":"<p>Use this API to search the list of packages that have not been SHIPPED to proceed arranging shipment, and it supports various filters and sort fields.</p>","raw_content":[{"name":"paragraph","children":[{"data":"Use this API to search the list of packages that have not been SHIPPED to proceed arranging shipment, and it supports various filters and sort fields."}]}]}
## Request Parameters
- filter (object) required=False
  sample: 
  desc: 
    - package_status (int32) required=False
      sample: 2
      desc: <p>Use this field to filter the packages of specific status. Applicable values:</p><p>0: All</p><p>1: Pending</p><p>2: ToProcess</p><p>3: Processed</p><p><br /></p><p><font color="#c24f4a">Default value = 2 (ToProcess)</font></p>
    - product_location_ids (string[]) required=False
      sample: ["VN0005EIZ"]
      desc: <p>List of product_location_id. Use this field to filter the packages under specific warehouses.</p>
    - logistics_channel_ids (int32[]) required=False
      sample: [50021]
      desc: <p>List of logistics_channel_id. Use this field to filter the packages under specific logistics channels.</p>
    - fulfillment_type (int32) required=False
      sample: 2
      desc: <p>Use this field to filter the packages fulfilled by shopee or seller. Applicable values:&nbsp;</p><p>0: None (not apply filter)</p><p>1: Shopee</p><p>2: Seller</p><p><br /></p><p><font color="#c24f4a">Default value = 2 (Seller)</font></p>
    - invoice_pending (boolean) required=False
      sample: false
      desc: <p>Use this field to filter the packages under invoice_pending.</p><p><font color="#c24f4a"><br /></font></p><p><font color="#c24f4a">Default value = false</font></p>
    - sorting_group (int32) required=False
      sample: 1
      desc: <p>[Only for TW 30029 channel] Use this field to filter the sorting group of parcel. This field is only available for package with package_status = 3 and logistics_channel_id = 30029. Applicable values:&nbsp;<br />0: All</p><p>1: North<br />2: South</p>
    - order_type (int32) required=False
      sample: 0
      desc: <p>Use this field to filter packages by order type. Applicable values:</p><p>0: All</p><p>1: Regular Order</p><p>2: Instant Order</p><p><br /></p><p><font color="#c24f4a">Default value = 0 (All)</font></p><p><br /></p><p>Note:&nbsp;For VN shops, using 2: Instant Order will return both Instant Delivery and Same-day Delivery packages.</p>
    - is_pre_order (int32) required=False
      sample: 0
      desc: <p>Use this field to filter packages by pre-order status. Applicable values:</p><p>0: All</p><p>1:&nbsp;Pre-Order</p><p>2:&nbsp;Non Pre-Order</p><p><br /></p><p><font color="#c24f4a">Default value = 0 (All)</font></p>
    - shipping_priority (int32) required=False
      sample: 0
      desc: <p>Use this field to filter packages by shipping priority. Applicable values:&nbsp;</p><p><br /></p><p>- For MY/PH/TW/TH shops, and VN Preferred/Preferred Plus/Shopee Mall shops:</p><p>0: All</p><p>1: Overdue</p><p>2: Ship by Today</p><p>3: Ship by Tomorrow</p><p><br /></p><p>- For other shops：<br />0: All<br />1: Overdue<br />2: Within 24h<br />3: Beyond 24h<br /></p><p><br /></p><p><font color="#c24f4a">Default value = 0 (All)</font></p>
- pagination (object) required=True
  sample: 
  desc: 
    - page_size (int32) required=True
      sample: 5
      desc: <p>Each result set is returned as a page of entries. Use the "page_size"  filters to control the maximum number of entries to retrieve per page  (i.e., per call). This integer value is used to specify the maximum  number of entries to return in a single "page" of data.The limit of  page_size if between 1 and 100.</p>
    - cursor (string) required=False
      sample: ""
      desc: <p>Specifies the starting entry of data to return in the current call.  Default is "". If data is more than one page, the offset can be some  entry to start next call.</p>
- sort (object) required=False
  sample: 
  desc: 
    - sort_type (int32) required=False
      sample: 1
      desc: <p>Use this field to specify which field to use to sort the returned package list. Available values:&nbsp;</p><p>1: ShipByDate&nbsp;&nbsp;<br /></p><p>2: CreateDate<br /></p><p>3: ConfirmedDate<br /></p><p><br /></p><p><font color="#c24f4a">Default value = 1 (ShipByDate)</font><br /></p>
    - ascending (boolean) required=False
      sample: false
      desc: <p>Use this field to specify whether the returned package list is sorted in ascending or descending sort_type.</p><p><font color="#c24f4a"><br /></font></p><p><font color="#c24f4a">Default value = true</font></p>
## Response Parameters
packages_list (object[]): 
  order_sn (string): <p>Shopee's unique identifier for an order.</p>
  package_number (string): <p>Shopee's unique identifier for the package under an order</p>
  logistics_channel_id (int32): <p>The identity of logistic channel. </p><p></p>
  product_location_id (string): Just use this field to pass the next step of Mass ArrangeShipment<br />
  sorting_group (string): <p>[Only for TW 30029 channel] This field indicate the sorting group value of the package. This field is only available for logistics_channel_id = 30029 and after the package has been arranged for shipment.</p>
  is_shipment_arranged (boolean): <p>Only effective when the package's logistics_status/fulfillment_status is LOGISTICS_READY.&nbsp;</p><p><br /></p><p>This parameter further distinguishes between two scenarios:</p><p>- true: Package shipment has been arranged (Seller has processed shipment, system is generating tracking number, not yet updated to LOGISTICS_REQUEST_CREATED, no duplicate action needed)</p><p>- false: Package awaiti
pagination (object): 
  total_count (int64): <p>Total orders can be returned with your query<br /></p>
  next_cursor (string): <p>if packages is not empty or length of packages &lt;= page_size. You should pass the next_cursor in the next request as page_sentinel. <br /></p>
  more (boolean): <p>To indicate, it's a the last page or not<br /></p>
sort (object): <p>As same as request param</p>
  sort_type (int32): <p>As same as request param</p><p></p>
  is_asc (boolean): <p>As same as request param</p><p></p>
## Response Sample
```json
{
  "error": "",
  "message": "",
  "response": {
    "packages_list": [
      {
        "order_sn": "250211UJM7EVM7",
        "package_number": "OFG192947720204989",
        "logistics_channel_id": 50021,
        "product_location_id": "VN0005EIZ",
        "sorting_group": "North",
        "is_shipment_arranged": false
      }
    ],
    "pagination": {
      "total_count": 320,
      "next_cursor": "1730437200,184066343203459",
      "more": true
    },
    "sort": {
      "sort_type": 1,
      "is_asc": false
    }
  },
  "warning": "System is experiencing high load and search results might be outdated",
  "request_id": "69ee3f61ec6f4e3f85836391e5b78dbc "
}
```

# v2.order.set_note
method: POST
path: /api/v2/order/set_note
define: Use this api to set note for an order.
## Request Parameters
- order_sn (string) required=True
  sample: 201224EM1FMFG1
  desc: Shopee's unique identifier for an order.
- note (string) required=True
  sample: Thank you
  desc: The note seller add for reference.
## Response Parameters
## Response Sample
```json
{
    "error": "",
    "message": "",
    "request_id": "d66edb8e726d414eb874edda8fa43f4c"
}
```

# v2.order.split_order
method: POST
path: /api/v2/order/split_order
define: Use this api to split an order into multiple packages. Orders that include installation services cannot be split by quantity.
## Request Parameters
- order_sn (string) required=True
  sample: 2012300NQJVTYN
  desc: Shopee's unique identifier for an order.
- package_list (object[]) required=True
  sample: 
  desc: <p>The list of packages that you want to split.&nbsp;</p><p><br /></p><p>Note:&nbsp;</p><p>- Orders that include installation services cannot be split by quantity.</p><p>- When splitting the order, must contain all items in the order in one request.</p><p>- You can split the order into 30 parcels at most in TW and 5 parcels at most in other regions.</p>
    - item_list (object[]) required=True
      sample: 
      desc: <p>The list of items under the same package.</p>
        - item_id (int64) required=True
          sample: 3600140554
          desc: <p>Shopee's unique identifier for an item.</p>
        - model_id (int64) required=True
          sample: 10000605797
          desc: <p>Shopee's unique identifier for a model of an item. For single item without variation, you can set model_id as 0.</p>
        - order_item_id (int) required=False
          sample: 
          desc: The identify of order item. For items in one same bundle deal promotion, the order_item_id should share the same id, such as 1,2. For items not in bundle deal promotion, the order_item_id should be the same as item_id.
        - promotion_group_id (int) required=False
          sample: 
          desc: <p>The identify of product promotion.It's required for add on deal and bundle deal items.<br />For items in one same add on deal or bundle deal promotion, the promotion_group_id should share the same id. For items not in add on deal or bundle deal promotion, the promotion_group_id should be 0. And the data is from promotion_group_id of v2,order.get_order_detail.</p>
        - model_quantity (int32) required=False
          sample: 2
          desc: <p>The number of identical items put in the package, the quantity sum of the same item from each parcel must be the full item quantity of the whole order.</p><p><br /></p><p>This field is only eligible for the shop whitelisted to the unit-level split in SG/TH/TW/MY markets.&nbsp;<br /></p>
## Response Parameters
order_sn (string): Shopee's unique identifier for an order.
package_list (object[]): The list of package under this order you have split.
  package_number (string): Shopee's unique identifier for the package under an order.
  item_list (object[]): The list of items under this package.
    item_id (int64): Shopee's unique identifier for an item.
    model_id (int64): Shopee's unique identifier for a model.
    order_item_id (int): <p>The identify of order item. For items in one same bundle deal promotion, the order_item_id should share the same id, such as 1,2. For items not in bundle deal promotion, the order_item_id should be the same as item_id.</p>
    promotion_group_id (int): <p>The identify of product promotion. For items in one same add on deal promotion, the promotion_group_id should share the same id. For items not in add on deal promotion, the promotion_group_id should be 0. And the data is from group_id of shopee.orders.GetOrderDetails.</p>
    model_quantity (int): <p>The number of identical items put in the package.<br /></p>
## Response Sample
```json
{
    "error": "",
    "message": "",
    "request_id": "e54894ee0160e1e4a52b108b5a845f41:000000c23066d66c:0000000000000000",
    "response": {
        "order_sn": "230914AV5TVWC2",
        "package_list": [
            {
                "item_list": [
                    {
                        "item_id": 101089151,
                        "model_id": 10004405040,
                        "model_quantity": 2,
                        "order_item_id": 1,
                        "promotion_group_id": 0
                    }
                ],
                "package_number": "OFG148375269133791"
            },
            {
                "item_list": [
                    {
                        "item_id": 843019657,
                        "model_id": 0,
                        "model_quantity": 1,
                        "order_item_id": 2,
                        "promotion_group_id": 0
                    }
                ],
                "package_number": "OFG148375269133792"
            },
            {
                "item_list": [
                    {
                        "item_id": 843019657,
                        "model_id": 0,
                        "model_quantity": 1,
                        "order_item_id": 2,
                        "promotion_group_id": 0
                    }
                ],
                "package_number": "OFG148375269133793"
            }
        ]
    }
}
```

# v2.order.unsplit_order
method: POST
path: /api/v2/order/unsplit_order
define: Use this ai to undo split of order. After undo split, the order will have only one package. It can only be used when order status still at READY_TO_SHIP.
## Request Parameters
- order_sn (string) required=True
  sample: 2012312AVA7HVN
  desc: Shopee's unique identifier for an order.
## Response Parameters
## Response Sample
```json
{
    "error": "",
    "message": "",
    "request_id": "a081e75eb44346caa3d11c8bba5143de"
}
```

# v2.order.upload_invoice_doc
method: POST
path: /api/v2/order/upload_invoice_doc
define: This endpoint is for PH and BR local seller. Upload the invoice document

## Request Parameters
- order_sn (string) required=True
  sample: 201218V2Y6E59M
  desc: Shopee's unique identifier for an order.
- file_type (int) required=True limits=[1,2,3]
  sample: 1
  desc: <p>the type of invoice file. 1:pdf 2.jpeg 3.png. 4.xml</p>
- file (file) required=True
  sample: 
  desc: <p>invoice file.&nbsp;File size limit to 1MB.</p>
## Response Parameters
## Response Sample
```json
{
    "request_id":"andc",
    "error":"",
    "message":""
}
```
