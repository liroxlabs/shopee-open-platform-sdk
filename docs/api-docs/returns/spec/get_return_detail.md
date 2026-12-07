# v2.returns.get_return_detail

method: GET  path: /api/v2/returns/get_return_detail

## Request Parameters

- return_sn (string) REQUIRED
  sample: 2206150VT13E3MQ
  desc: The serial number of return.

## Response Parameters

request_id (string): The identifier for an API request for error tracking
error (string): error code
message (string): error description
response (object): Amount of the refund.
  image (string[]): Image URLs of return.
  buyer_videos (object[]): 
    thumbnail_url (string): <p>The thumbnail url of video</p>
    video_url (string): <p>The url of video</p>
  reason (string): <p>Indicates the original return reason submitted by the buyer when initiating the return request.</p><p><br /></p><p>Ap
  text_reason (string): Reason that buyer provide.
  reassessed_request_reason (string): <p>Indicates the return reason reassessed by the platform as more suitable.</p><p><br /></p><p>There may be cases where 
  return_sn (string): The serial number of return.
  refund_amount (float): Amount of the refund.
  currency (string): Currency of the return.
  create_time (timestamp): The time of return create.
  update_time (timestamp): The time of modify return.
  status (string): Enumerated type that defines the current status of the return. Applicable values: See Data Definition- ReturnStatus.
  due_date (timestamp): The last time seller deal with this return.
  tracking_number (string): The tracking number assigned by the shipping carrier for item shipment.
  dispute_reason (string[]): The reason of seller dispute return. While the return has been disputed, this field is useful. Applicable values: See Da
  dispute_text_reason (string[]): The reason that seller provide. While the return has been disputed, this field is useful.
  needs_logistics (boolean): Items to be sent back to seller. Can be either integrated/non-integrated.
  amount_before_discount (float): Order price before discount.
  user (object): 
    username (string): <p>Buyer's nickname, will be masked as "****" if it is a non-integrated return in TW region.</p>
    email (string): <p>Buyer's email, will be empty if it is a non-integrated return in TW region.</p>
    portrait (string): <p>Buyer's portrait, will be empty if it is a non-integrated return in TW region.</p>
  item (object[]): 
    model_id (int64): Shopee's unique identifier for a variation of an item.
    name (string): Name of item in local language.
    images (string[]): Image URLs of item.
    amount (int32): Amount of this item.
    item_price (float): The price of item.
    is_add_on_deal (boolean): To indicate if this item belongs to an addon deal.
    is_main_item (boolean): To indicate if this item is main item or sub item. True means main item, false means sub item.
    add_on_deal_id (int64): The unique identity of an addon deal.
    item_id (int64): The id of item.
    item_sku (string): The sku of item.
    variation_sku (string): the variation sku of item
    refund_amount (float): <p>item's refund amount.&nbsp;only for shops whitelisted for Partial Qty RR.</p><p>If not available, refer to item_price
  order_sn (string): Shopee's unique identifier for an order.
  return_ship_due_date (timestamp): The due date for buyer to ship order.
  return_seller_due_date (timestamp): The due date for seller to deal with this return when buyer have shipped order.
  activity (object[]): 
    activity_id (uint64): The id of activity.
    activity_type (string): The type of activity.
    original_price (string): activity's origin price
    discounted_price (string): activity's discount price
    items (object[]): 
      item_id (int64): The id of item.
      variation_id (int64): Shopee's unique identifier for a variation of an item.
      quantity_purchased (int64): item's quantity purchase
      original_price (string): item's origin price
    refund_amount (string): <p>item's refund amount for bundle deal cases, only for shops whitelisted for Partial Qty RR.</p>
  seller_proof (object): 
    seller_proof_status (string): <p>To indicate whether the seller needs to provide evidence when the return status is RETURN_JUDING, RETURN_SELLER_DISPU
    seller_evidence_deadline (timestamp): <p>To indicate the deadline for submitting the evidence.</p>
  seller_compensation (object): 
    seller_compensation_status (string): To indicate whether the seller is eligible for raising a compensation request. See "Data Definition - SellerCompensation
    seller_compensation_due_date (timestamp): To indicate the deadline for requesting the compensation
    compensation_amount (float): To indicate the compensation amount that the agent decided
    compensation_amount_list (object): 
      compensation_type (string): <p>To indicate the type of return-related compensation</p><p>Applicable values: See Data Definition - Compensation Type<
      compensation_amount (float): 
  negotiation (object): 
    negotiation_status (string): To indicate whether the seller can negotiate with the buyer. See "Data Definition - NegotiationStatus"
    latest_solution (string): To indicate what is the offer solution. See "Data Definition - ReturnSolution"
    latest_offer_amount (float): To indicate the refund amount in the latest offer solution
    latest_offer_creator (string): To indicate which party made the latest offer
    counter_limit (int32): To indicate the remaining counter limit
    offer_due_date (timestamp): To indicate offer_due_date
  logistics_status (string): <p>To indicate the reverse logistics status. See "Data Definition - LogisticsStatus".</p><p><br /></p><p>Note:&nbsp;</p>
  reverse_logistics_status (string): <p>To indicate the latest reverse logistic status of a return, referring to the current status of the buyer shipping the
  return_pickup_address (object): To indicate the buyer's pickup address
    address (string): <p>To indicate receiver's address</p>
    name (string): <p>To indicate receiver's name<br /></p>
    phone (string): <p>To indicate receiver's phone<br />[Only for TW non-integrated channel] Will return "****" when the "virtual_contact_n
    town (string): <p>To indicate receiver's town</p>
    district (string): <p>To indicate receiver's district<br /></p>
    city (string): <p>To indicate receiver's city</p>
    state (string): <p>To indicate receiver's state</p>
    region (string): <p>To indicate receiver's region</p>
    zipcode (string): <p>To indicate receiver's zip code<br /></p>
  virtual_contact_number (string): <p>[Only for TW non-integrated channel] The virtual phone number to contact the recipient.</p>
  package_query_number (string): <p>[Only for TW non-integrated channel] The query number used in virtual phone number calls to contact the recipient of 
  return_address (object): 
    whs_id (string): <p>To indicate the warehouse id where item will be returned to.&nbsp;<br /></p><p><br /></p><p>Return warehouse address 
  return_refund_type (string): <p>To indicate whether the return is RRBOC (Return/Refund request raised before Order Complete) or RRAOC&nbsp;(Return/Re
  return_solution (int32): <p>To indicate the most updated solution of the Return/Refund request (NOTE: this is not the solution during negotiation
  is_seller_arrange (boolean): <p>To indicate whether the return_sn is using the “Seller Arrange” return method. This would only be True for TW and BR.
  is_shipping_proof_mandatory (boolean): <p>To indicate whether uploading shipping proof is mandatory for seller to confirm "Arrange Pickup" when is_seller_arran
  has_uploaded_shipping_proof (boolean): <p>To indicate whether seller has already uploaded shipping proof for this return.</p>
  is_reverse_logistics_channel_integrated (boolean): <p>To indicate whether the reverse logistic channel type selected is integrated or non-integrated.</p>
  reverse_logistics_channel_name (string): <p>To indicate reverse logistic carrier name.</p>
  return_refund_request_type (int32): <p>To indicate the type of return refund request, whether it is a Normal RR request, an In-transit RR request, and a Ret
  validation_type (string): <p>To indicate whether seller or warehouse will expect to receive the return parcel from buyer and validate the conditio
  is_arrived_at_warehouse (int32): <p><b>[Only for validation_type =&nbsp;warehouse_validation]</b> Indicates the parcel’s check-in status at the warehouse
  follow_up_action_list (object[]): <p><b>[Only for validation_type =&nbsp;warehouse_validation]</b> Warehouse handling actions for each item in the parcel.
    item_id (int64): <p>Unique identifier of the item.</p>
    model_id (int64): <p>Unique identifier of the model under the item.</p>
    qty (int32): <p>Quantity of items or models under the same current status.</p>
    current_status (int32): <p>Current status for the item/model within the warehouse.</p><p><br /></p><p>Applicable values:</p><p>1：Dispose</p><p>2
    related_order_sn_list (string[]): <p>List of order_sn generated from the Resell process. Returned only when current_status = 4 (Resell Outbound).</p><p><b
    resell_failed_next_step (string): <p>Next step after a Resell failure. Returned only when current_status = 5 (Resell Failed).</p><p><br /></p><p>Note: Sin
  is_partial_quantity_return (boolean): <p>To indicate whether the return includes items with partial quantities.</p>
  is_refund_amount_adjusted (boolean): <p>To indicate whether the actual refund amount is less than the maximum allowable refund.</p>
  shipping_fee_responsibility (string): <p><b>[Only for Local BR Sellers]&nbsp;</b>To indicate the party responsible for the applicable shipping fees before acc
  shipping_fee_responsibility_reason (string): <p><b>[Only for Local BR Sellers]&nbsp;</b>To indicate the reason corresponding to the Shipping Fee Responsibility. Appl

## Response Sample

```json
{
	"request_id": "d52ca43b277a4f9292fb8be658bfd33d",
	"error": "-",
	"message": "-",
	"response": {
		"image": [
			"https://cf.shopee.sg/file/166f23cbfb31bd882f51cfe7f90d3826"
		],
		"buyer_videos": [
			{
				"thumbnail_url": "https://down-ws-sg.img.susercontent.com/sg-11110158-23040-t1taxpkdkgpvf7",
				"video_url": "https://play-ws.vod.shopee.com/api/v4/11110158/mms/sg-11110158-6jrnk-lf6a3juz7hw96f.ori.mp4"
			}
		],
		"reason": "NOT_RECEIPT",
		"text_reason": "not received",
		"return_sn": "2206140TA5PM808",
		"refund_amount": 13.97,
		"currency": "SGD",
		"create_time": 1655205084,
		"update_time": 1655219544,
		"status": "ACCEPTED",
		"due_date": 1655377883,
		"tracking_number": "RNSHS00177569",
		"dispute_reason": 2,
		"dispute_text_reason": "\"reason\"",
		"needs_logistics": false,
		"amount_before_discount": 13.99,
		"user": {
			"username": "gwlsg01",
			"email": "********oo@shopee.com",
			"portrait": "https://cf.shopee.sg/file/166f23cbfb31bd882f51cfe7f90d3826"
		},
		"item": [
			{
				"model_id": 2001586745,
				"name": "[Self collection point] Orange macaron",
				"images": [
					"https://cf.shopee.sg/file/4ecbb6fa567e42c1b1e02993ad53df12"
				],
				"amount": 1,
				"item_price": 10,
				"is_add_on_deal": false,
				"is_main_item": false,
				"add_on_deal_id": 0,
				"item_id": 2700126223,
				"item_sku": "USB",
				"variation_sku": "RED",
				"refund_amount": 12.34
			}
		],
		"order_sn": "220614T9XV8JTN",
		"return_ship_due_date": 1655438205,
		"return_seller_due_date": 1655438205,
		"activity": [
			{
				"activity_id": 123456789,
				"activity_type": "BUNDLE",
				"original_price": "12.34",
				"discounted_price": "12.34",
				"items": [
					{
						"item_id": 12345678,
						"variation_id": 12345678,
						"quantity_purchased": 2,
						"original_price": "12.34"
					}
				],
				"refund_amount": 12.34
			}
		],
		"seller_proof": {
			"seller_proof_status": "PENDING",
			"seller_evidence_deadline": 1655438336
		},
		"seller_compensation": {
			"seller_compensation_status": "PENDING_REQUEST",
			"seller_compensation_due_date": 1655438336,
			"compensation_amount": 100
		},
		"negotiation": {
			"negotiation_status": "PENDING_RESPOND",
			"latest_solution": "RETURN_REFUND",
			"latest_offer_amount": 12.34,
			"latest_offer_creator": "username",
			"counter_limit": 0,
			"offer_due_date": 1655438336
		},
		"logistics_status": "LOGISTICS_REQUEST_CREATED",
		"reverse_logistic_status": "LOGISTICS_REQUEST_CREATED",
		"return_pickup_address": {
			"address": "BLOCK 106, HENDERSON CRESCENT",
			"name": "name",
			"phone": "6512345678",
			"town": "Batino",
			"district": "Calamba City",
			"city": "Laguna",
			"state": "South Luzon",
			"region": "SG",
			"zipcode": "150106"
		},
		"virtual_contact_number": "0928000886",
		"package_query_number": "66668888",
		"return_address": {
			"whs_id": "SGC"
		},
		"return_refund_type": "RRAOC",
		"return_solution": 0,
		"is_seller_arrange": true,
		"is_shipping_proof_mandatory": true,
		"has_uploaded_shipping_proof": false,
		"is_reverse_logistics_channel_integrated": false,
		"reverse_logistic_channel_name": "test_reverse_logistic_channel_name",
		"return_refund_request_type": 0,
		"validation_type": "seller_validation",
		"is_arrived_at_warehouse": 3,
		"follow_up_action_list": [
			{
				"item_id": 2700126223,
				"model_id": 2000458802,
				"qty": 2,
				"current_status": 2,
				"related_order_sn_list": [],
				"resell_failed_next_step": ""
			}
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/returns/get_return_detail?access_token=access_token&partner_id=partner_id&return_sn=2206150VT13E3MQ&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
