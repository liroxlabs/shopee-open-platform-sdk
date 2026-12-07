# v2.returns.get_return_list

method: GET  path: /api/v2/returns/get_return_list

## Request Parameters

- page_no (int64) REQUIRED
  sample: 1
  desc: Specifies the starting entry of data to return in the current call. Default is 0. if data is more than one page, the offset can be some entry to start
- page_size (int64) REQUIRED
  sample: 10
  desc: if many items are available to retrieve, you may need to call GetReturnList multiple times to retrieve all the data. Each result set is returned as a 
- create_time_from (timestamp) REQUIRED
  sample: 1655392442
  desc: The create_time_from and create_time_to fields specify a date range for retrieving orders (based on the order create time). The create_time_from field
- create_time_to (timestamp) REQUIRED
  sample: 1655392542
  desc: The create_time_from and create_time_to fields specify a date range for retrieving orders (based on the order create time). The create_time_from field
- update_time_from (timestamp) REQUIRED
  sample: 1655392442
  desc: <p>The update_time_from and update_time_to fields specify a date range for retrieving orders (based on the last return updated time). The update_time_
- update_time_to (timestamp) REQUIRED
  sample: 1655392542
  desc: <p>The update_time_from and update_time_to fields specify a date range for retrieving orders (based on the last return updated time). The update_time_
- status (string) REQUIRED
  sample: REQUESTED
  desc: This is for filtering return request by return status. See "Data Definition - ReturnStatus"
- negotiation_status (string) REQUIRED
  sample: TERMINATED
  desc: This is for filtering return request by counter status. See "Data Definition - NegotiationStatus"
- seller_proof_status (string) REQUIRED
  sample: PENDING
  desc: <p>This is for filtering return request by proof status. See "Data Definition - SellerProofStatus"</p>
- seller_compensation_status (string) REQUIRED
  sample: NOT_REQUIRED
  desc: This is for filtering return request by compensation status. See "Data Definition - SellerCompensationStatus"

## Response Parameters

request_id (string): The identifier for an API request for error tracking
error (string): error code
message (string): error description
response (object): Amount of the refund.
  more (boolean): Whether has next page
  return (object[]): 
    image (string[]): Image URLs of return.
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
      email (string): <p>Buyer's email, will be empty if it is a non-integrated return in TW region.<br /></p>
      portrait (string): <p>Buyer's portrait, will be empty if it is a non-integrated return in TW region.</p>
    item (object[]): 
      model_id (int64): Shopee's unique identifier for a variation of an item.
      name (string): Name of item in local language.
      images (string[]): Image URLs of item.
      amount (int64): Amount of this item.
      item_price (float): The price of item.
      is_add_on_deal (boolean): To indicate if this item belongs to an addon deal.
      is_main_item (boolean): To indicate if this item is main item or sub item. True means main item, false means sub item.
      add_on_deal_id (int64): The unique identity of an addon deal.
      item_id (int64): The id of item.
      item_sku (string): The sku of item.
      variation_sku (string): The variation sku of item
    order_sn (string): Shopee's unique identifier for an order.
    return_ship_due_date (timestamp): The due date for buyer to ship order.
    return_seller_due_date (timestamp): The due date for seller to deal with this return when buyer have shipped order.
    negotiation_status (string): Counter status. See "Data Definition - NegotiationStatus"
    seller_proof_status (string): <p>Proof status. See "Data Definition - SellerProofStatus"</p>
    seller_compensation_status (string): Compensation status. See "Data Definition - SellerCompensationStatus"
    return_refund_type (string): <p>To indicate whether the return is RRBOC (Return/Refund request raised before Order Complete) or RRAOC&nbsp;(Return/Re
    return_solution (int32): <p>To indicate the most updated solution of the Return/Refund request (NOTE: this is not the solution during negotiation
    is_seller_arrange (boolean): <p>To indicate whether the return_sn is using the “Seller Arrange” return method. This would only be True for TW and BR.
    is_shipping_proof_mandatory (boolean): <p>To indicate whether uploading shipping proof is mandatory for seller to confirm "Arrange Pickup" when is_seller_arran
    return_refund_request_type (int32): <p>To indicate the type of return refund request, whether it is a Normal RR request, an In-transit RR request, and a Ret
    validation_type (string): <p>To indicate whether seller or warehouse will expect to receive the return parcel from buyer and validate the conditio
    is_arrived_at_warehouse (int32): <p><b>[Only for validation_type =&nbsp;warehouse_validation]</b> Indicates the parcel’s check-in status at the warehouse
    follow_up_action_list (object[]): <p><b>[Only for validation_type =&nbsp;warehouse_validation]</b>&nbsp;Warehouse handling actions for each item in the pa
      item_id (int64): <p>Unique identifier of the item.</p>
      model_id (int64): <p>Unique identifier of the model under the item.</p>
      qty (int32): <p>Quantity of items or models under the same current status.</p>
      current_status (int32): <p>Current status for the item/model within the warehouse.</p><p><br /></p><p>Applicable values:</p><p>1：Dispose</p><p>2
      related_order_sn_list (string[]): <p>List of order_sn generated from the Resell process. Returned only when current_status = 4 (Resell Outbound).</p><p><b
      resell_failed_next_step (string): <p>Next step after a Resell failure. Returned only when current_status = 5 (Resell Failed).</p><p><br /></p><p>Note: Sin
    is_partial_quantity_return (boolean): <p>To indicate whether the return includes items with partial quantities.</p>
    is_refund_amount_adjusted (boolean): <p>To indicate whether the actual refund amount is less than the maximum allowable refund.</p>
    shipping_fee_responsibility (string): <p><b>[Only for Local BR Sellers]</b>&nbsp;To indicate the party responsible for the applicable shipping fees before acc

## Response Sample

```json
{
	"request_id": "33e099960cdf420393ca5d5c35016f6d",
	"error": "-",
	"message": "-",
	"response": {
		"more": true,
		"return": [
			{
				"image": [
					"https://cf.shopee.sg/file/166f23cbfb31bd882f51cfe7f90d3826"
				],
				"reason": "PHYSICAL_DMG",
				"text_reason": "return reason",
				"return_sn": "200203171852695",
				"refund_amount": 1409,
				"currency": "SGD",
				"create_time": 1580721513,
				"update_time": 1580729377,
				"status": "CANCELLED",
				"due_date": 1580721513,
				"tracking_number": "RNSHS00177569",
				"dispute_reason": [
					"UNKNOWN"
				],
				"dispute_text_reason": [
					"reason"
				],
				"needs_logistics": true,
				"amount_before_discount": 1409,
				"user": {
					"username": "abcdefg",
					"email": "***********r1@shopee.com",
					"portrait": "https://cf.shopee.sg/file/166f23cbfb31bd882f51cfe7f90d3826"
				},
				"item": [
					{
						"model_id": 0,
						"name": "agsabdmnambd",
						"images": [
							"https://cf.shopee.sg/file/166f23cbfb31bd882f51cfe7f90d3826"
						],
						"amount": 1,
						"item_price": 1409.9,
						"is_add_on_deal": false,
						"is_main_item": false,
						"add_on_deal_id": 0,
						"item_id": 2147533133,
						"item_sku": "USB",
						"variation_sku": "RED"
					}
				],
				"order_sn": "200203C6W0AR27",
				"return_ship_due_date": 1655438336,
				"return_seller_due_date": 1655438336,
				"negotiation_status": "PENDING_RESPOND",
				"seller_proof_status": "PENDING",
				"seller_compensation_status": "PENDING_REQUEST",
				"return_refund_type": "RRAOC",
				"return_solution": 0,
				"is_seller_arrange": false,
				"is_shipping_proof_mandatory": false,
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
		]
	}
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/returns/get_return_list?access_token=access_token&create_time_from=1655392442&create_time_to=1655392542&negotiation_status=TERMINATED&page_no=1&page_size=10&partner_id=partner_id&seller_compensation_status=NOT_REQUIRED&seller_proof_status=PENDING&shop_id=shop_id&sign=sign&status=REQUESTED&timestamp=timestamp&update_time_from=1655392442&update_time_to=1655392542")
.asString();
```
