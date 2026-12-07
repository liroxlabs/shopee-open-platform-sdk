# v2.payment.get_escrow_detail_batch

method: POST  path: /api/v2/payment/get_escrow_detail_batch

## Request Parameters

- order_sn_list (string[]) REQUIRED
  desc: <p>Shopee's unique identifier for an order.</p><p>limit [1,50]&nbsp;<br /></p><p>The number of recommended requests ranges from 1 to 20 orders.</p>

## Response Parameters

response (object[]): 
  escrow_detail (object): <p>The escrow detail for one order</p>
    order_sn (string): <p>Shopee's unique identifier for an order.</p><p>&lt;path&gt;&lt;/path&gt;<br /></p>
    buyer_user_name (string): <p>The username of buyer.</p><p>&lt;path&gt;&lt;/path&gt;<br /></p>
    return_order_sn_list (string[]): <p>The list of the serial number of return.</p><p>&lt;path&gt;&lt;/path&gt;<br /></p>
    order_income (object): 
      escrow_amount (float): <p>The total amount that the seller is expected to receive for the order and will change before order is completed.&nbsp
      order_original_price (float): <p>The original price of the item before ANY promotion/discount in the listing currency. It returns the subtotal of that
      original_price (float): <p>The original price of the item before ANY promotion/discount in the listing currency. It returns the subtotal of that
      order_selling_price (float): <p>This field value = sum of item unit price.selling price comes from the sum up of each item's unit price. For non-bund
      bcrs_deposit (float): <p>The deposit fee paid by buyer of $0.10 per container as part of the SG Beverage Container Return Scheme mandated by t
      order_seller_discount (float): <p>The total discount seller provided for this order. It returns the subtotal of that specific item if quantity exceeds 
      seller_discount (float): <p>Final sum of each item seller discount of a specific order. (Only display for non cb sip affiliate shop. )<br /></p>
      order_discounted_price (float): <p>The total discounted price for this order. It returns the subtotal of that specific item if quantity exceeds 1. (Only
      shopee_discount (float): <p>Final sum of each item Shopee discount of a specific order. This amount will return remaining rebate value (i.e. rema
      voucher_from_seller (float): <p>Final value of voucher provided by Seller for the order. (Only display for non cb sip affiliate shop. )<br /></p>
      voucher_from_shopee (float): <p>Final value of voucher provided by Shopee for the order. (Only display for non cb sip affiliate shop. )<br /></p>
      voucher_from_external_party (float): <p>Final value of voucher provided by External Party for the order. (Only display for non cb sip affiliate shop.)</p>
      coins (float): <p>This value indicates the total amount offset when the buyer consumed Shopee Coins upon checkout. (Only display for no
      cross_border_tax (float): <p>Amount incurred by Buyer for purchasing items outside of home country. Amount may change after Return Refund. (Only d
      payment_promotion (float): <p>The amount offset via payment promotion. (Only display for non cb sip affiliate shop. )<br /></p>
      commission_fee (float): <p>The commission fee charged by Shopee platform if applicable.</p><p>For CB SIP affiliate shop:&nbsp;commission_fee=com
      service_fee (float): <p>Amount charged by Shopee to seller for additional services.</p><p>For CB SIP affiliate shop:&nbsp;service_fee=service
      seller_transaction_fee (float): <p>Tansaction fee paid by seller for the order. (Only display for non cb sip affiliate shop. )<br /></p>
      seller_lost_compensation (float): <p>Compensation to seller in case of lost parcel. (Only display for non cb sip affiliate shop. )<br /></p>
      seller_coin_cash_back (float): <p>Value of coins provided by Seller for purchasing with his or her store for the order. (Only display for non cb sip af
      escrow_tax (float): <p>Cross-border tax imposed by the Indonesian government on sellers. (Only display for non cb sip affiliate shop. )<br /
      final_shipping_fee (float): <p>Final adjusted amount that seller has to bear as part of escrow. This amount could be negative or positive. (Only dis
      actual_shipping_fee (float): <p>The final shipping cost of order and it is positive. For Non-integrated logistics channel is 0. (Only display for non
      shopee_shipping_rebate (float): <p>The platform shipping subsidy to the seller. (Only display for non cb sip affiliate shop. )<br /></p>
      shipping_fee_sst (float): <p>The Service Tax charged on Seller Paid Shipping Fee for forward shipping, based on Malaysia SST regulations&nbsp;for 
      shipping_fee_discount_from_pl (float): <p>The discount of shipping fee from 3PL. Currently only applicable to ID. (Only display for non cb sip affiliate shop. 
      seller_shipping_discount (float): <p>The shipping discount defined by seller. (Only display for non cb sip affiliate shop. )<br /></p>
      estimated_shipping_fee (float): <p>The estimated shipping fee is an estimation calculated by Shopee based on specific logistics courier's standard. (Onl
      seller_voucher_code (float): <p>The list of voucher code provided by seller. (Only display for non cb sip affiliate shop. )<br /></p>
      drc_adjustable_refund (float): <p>The adjustable refund amount from Shopee Dispute Resolution Center.<br /></p>
      refund_amount_to_buyer (float): <p>Amount returned to Seller in the event of Partial Return.<br /></p>
      cost_of_goods_sold (float): <p>Final amount paid by the buyer for the items in a specific order. (Only display for non cb sip affiliate shop. )<br /
      original_cost_of_goods_sold (float): <p>Amount paid by the buyer for the items in a specific order. (Only display for non cb sip affiliate shop. )<br /></p>
      original_shopee_discount (float): <p>Sum of each item Shopee discount of a specific order. This amount will return initial rebate value (i.e. remaining Sh
      items (object[]): <p>This object contains the detailed breakdown for all the items in this order, including regular items(non-activity) an
        item_id (int64): <p>ID of item<br /></p>
        item_name (string): <p>Name of item<br /></p>
        item_sku (string): <p>A item SKU (stock keeping unit) is an identifier defined by a seller, sometimes called parent SKU. Item SKU can be as
        model_id (int64): <p>ID of the model that belongs to the same item.<br /></p>
        model_name (string): <p>Name of the model that belongs to the same item. A seller can offer variations of the same item. For example, the sel
        model_sku (string): <p>A model SKU (stock keeping unit) is an identifier defined by a seller. It is only intended for the seller's use. Many
        line_item_id (int64): <p>The identity of order item. In case the order item is a bundle deal, this value will be unique to distinguish the ord
        original_price (float): <p>The original price of the item before ANY promotion/discount in the listing currency. It returns the subtotal of that
        original_price_pri (float): <p>The agreed settlement price of items used as settlement basis, amount is in the primary currency. (Only display for C
        selling_price (float): <p>For non-bundle deal case, this value will be same like item original_price; For bundle deal case, this value will be 
        discounted_price (float): <p>The after-discount price of the item in the listing currency. It returns the subtotal of that specific item if quanti
        bcrs_deposit (float): <p>The deposit fee paid by buyer of $0.10 per container as part of the SG Beverage Container Return Scheme mandated by t
        seller_discount (float): <p>The discount provided by seller for this item<br /></p>
        shopee_discount (float): <p>The discount provided by Shopee for this item<br /></p>
        discount_from_coin (float): <p>The offset of this item when the buyer consumed Shopee Coins upon checkout. In case of bundle deal item, this value w
        discount_from_voucher_shopee (float): <p>The offset of this item when the buyer use Shopee voucher.&nbsp;</p>
        discount_from_voucher_seller (float): <p>The offset of this item when the buyer use seller-specific voucher.</p>
        activity_type (string): <p>The type of the item, default is "". If the item is a bundle item the value is "bundle_deal", and if a add on deal it
        activity_id (uint64): <p>If bundle_deal the is id of bundle deal, if add_on_deal this is id of add on deal.</p>
        is_main_item (boolean): <p>Meaning a main or sub item for add_on_deal.<br /></p>
        quantity_purchased (int32): <p>This value indicates the number of identical items purchased at the same time by the same buyer from one listing/item
        is_b2c_shop_item (boolean): <p>Indicates whether this is a B2C owned item.<br /></p>
        ams_commission_fee (float): <p>The amount of affiliate commission fee. Applicable for items sold via the Affiliate Program.<br /></p>
        is_kit (boolean): <p>Indicates if this item is a kit. (Only for BR Local Sellers)</p>
        kit_items (object): <p>Only applicable to BR local sellers</p>
          original_product_id (float): <p>The merchant item identifier of the product within the kit&nbsp;(Only for BR Local Sellers)</p>
          original_model_id (float): <p>The merchant product model of the item within the kit&nbsp;(Only for BR Local Sellers)</p>
          total_qty (float): <p>The quantity of this specific component within the kit.&nbsp;(Only for BR Local Sellers)</p>
          original_price (float): <p>The price of the item when it is listed as a standalone item.</p>
          proportional_price (float): <p>The price of the item when it is listed within the kit (i.e. proportionally distributed)&nbsp;(Only for BR Local Sell
        promotion_list (object[]): 
          promotion_type (string): <p>Indicates the type of item- or package-level promotion applied to a product. Each item can be associated with at most
          promotion_id (uint64): <p>Represents the unique identifier of a specific promotion applied to an item. Each promotion_id corresponds to a disti
      escrow_amount_pri (float): <p>The total amount in the prim currency that the seller is expected to receive for the order and will change before ord
      buyer_total_amount_pri (float): <p>The total amount that paid by buyer in the primary currency. (Only display for cb sip affiliate order. )</p>
      original_price_pri (float): <p>The original price of the item before ANY promotion/discount in the primary currency. It returns the subtotal of that
      seller_return_refund_pri (float): <p>Amount returned to Seller in the event of Partial Return in the primary currency. (Only display for cb sip affiliate 
      commission_fee_pri (float): <p>The commission fee charged by Shopee platform if applicable in the primary currency. (Only display for cb sip affilia
      service_fee_pri (float): <p>Amount charged by Shopee to seller for additional services in the primary currency. (Only display for cb sip affiliat
      drc_adjustable_refund_pri (float): <p>The adjustable refund amount from Shopee Dispute Resolution Center in the primary currency&nbsp;after proration. (Onl
      pri_currency (string): <p>The currency of the country or region where the shop that real seller operates. (Only display for cb sip affiliate sh
      aff_currency (string): <p>The currency of the country or region where shop opened in. (Only display for cb sip affiliate shop. )</p>
      exchange_rate (float): <p>Exchange rate from primary shop currency to affiliate shop currency.<br /></p>
      reverse_shipping_fee (float): <p>Shopee charges the reverse shipping fee for the returned order.The value of this field will be non-negative.<br /></p
      reverse_shipping_fee_sst (float): <p>The Service Tax charged on Reverse Shipping Fee for reverse shipping, based on Malaysia SST regulations&nbsp;for ship
      final_product_protection (float): <p>The total amount of product protection purchased during placing an order.&nbsp;</p>
      credit_card_promotion (float): <p>This value indicate the offset via credit card promotion.<br /></p>
      credit_card_transaction_fee (float): <p>This value indicate the total transaction fee.</p><p>credit_card_transaction_fee=buyer_transaction_fee+seller_transac
      final_product_vat_tax (float): <p>Value-added Tax is required for online purchases based on EU Value-added Tax regulations . (Only display for non cb s
      final_shipping_vat_tax (float): <p>Value-added Tax for product price is required for online purchases based on EU Value-added Tax regulations. (Only app
      campaign_fee (float): <p>The campaign fee charged by Shopee platform. Only available for some local Indonesian shops.<br /></p>
      sip_subsidy (float): <p>The SIP subsidy amount is the difference between the item settlement price set by seller and item price actually paid
      sip_subsidy_pri (float): <p>The SIP subsidy amount is the difference between the item settlement price set by seller and item price actually paid
      rsf_seller_protection_fee_claim_amount (float): <p>The insurance claim amount if seller opt in to insurance program. this covers Reverse shipping Fee in the case of RR.
      rsf_seller_protection_fee_premium_amount (float): <p>Amount charged by Shopee to seller for additional services. Only apply for PH local orders.<br /></p>
      final_escrow_product_gst (float): <p>Goods and Service Tax for product price is required for imported goods (overseas orders) based on Singapore GST regul
      final_escrow_shipping_gst (float): <p>Goods and Service Tax for shipping fee is required for imported goods (overseas orders) based on Singapore GST regula
      delivery_seller_protection_fee_premium_amount (float): <p>[Currently apply to ID &amp; local orders only] An insurance premium charged to seller at the time parcel is picked u
      order_ams_commission_fee (float): <p>The amount of affiliate commission fee for this order. Applicable for orders sold via the Affiliate Program.<br /></p
      buyer_payment_method (float): <p>The payment method buyer used when do the order checkout.<br /></p>
      instalment_plan (float): <p>The instalment plan buyer chosen when do the order checkout. Only applicable when payment method support instalment.<
      sales_tax_on_lvg (float): <p>Sales Tax on Low Value Goods (LVG) is required for imported goods (overseas orders) based on Malaysia SST regulations
      withholding_tax (float): <p>Only for PH and ID local shops.<br /><br /></p><p><b>PH:&nbsp;</b>According to regulations issued by Bureau of Intern
      overseas_return_service_fee (float): <p>This is overseas return service fee charged to sellers who register ORS program.(Only applicable for non cb sip affil
      prorated_coins_value_offset_return_items (float): <p>This is the prorated value from cash equivalent of coin offset due to adjustable RR.This field will only be updated w
      prorated_shopee_voucher_offset_return_items (float): <p>This is the prorated refund value from shopee voucher discount due to adjustable RR.This field will only be updated w
      prorated_seller_voucher_offset_return_items (float): <p>This is the prorated refund value from seller voucher discount due to adjustable RR.This field will only be updated w
      prorated_payment_channel_promo_bank_offset_return_items (float): <p>This is the prorated value from bank payment channel promo due to adjustable RR.This field will only be updated when 
      prorated_payment_channel_promo_shopee_offset_return_items (float): <p>This is the prorated value from shopee payment channel promo due to adjustable RR.This field will only be updated whe
      fsf_seller_protection_fee_claim_amount (float): <p>The claim amount given to seller if seller opt in to shipping fee service program. this covers Forward Shipping Fee c
      shipping_seller_protection_fee_amount (float): <p>Service fee charged to seller in MY,ID,PH,BR Local (as per Jun 2024) due to additional program purchased<br /></p>
      final_return_to_seller_shipping_fee (float): <p>The amount of fee charged to seller (if any) for the failed delivery order&nbsp;</p>
      vat_on_imported_goods (float): <p>7% VAT is charged for imported goods entering Thailand<br /></p>
      withholding_vat_tax (float): <p>By VN law, E-commerce platforms need to Withhold VAT tax applicable to all VN business household and VN individual se
      withholding_pit_tax (float): <p>By VN law, E-commerce platforms need to Withhold Personal Income Tax applicable to all VN business household and VN i
      withholding_cit_tax (float): <p>By VN law, E-commerce platforms need to Withhold Personal Income Tax applicable to corporate sellers selling in VN re
      tax_registration_code (string): <p>For VN Withholding Tax. This is the Tax Registration Number (TRN) from Seller Info (Business information) of the sell
      seller_order_processing_fee (float): <p>Order Processing Fee is the amount charged to sellers for every order created.</p>
      buyer_paid_packaging_fee (float): <p>The fee charged to the buyer for packaging materials.</p>
      trade_in_bonus_seller (float): <p>The discount provided by Seller/Retailers for buyers who opt for trade-in.</p>
      fbs_fee (float): <p>Fulfilled by Shopee (FBS) Fee applied to this order, covering costs such as handling and storage and packaging. Only 
      net_commission_fee (float): <p>The respective fee amounts after the proportional rebate deduction.The total net commission fee applied to the order,
      net_service_fee (float): <p>The respective fee amounts after the proportional rebate deduction.The total net service fee applied to the order, ca
      net_commission_fee_info_list (object): <p>Returns a breakdown of the net commission fees.</p><p>-only for BR local sellers.</p>
        rule_id (float): <p>The unique identifier of the commission rule applied to calculate the net commission fee.</p>
        fee_amount (float): <p>The net commission fee amount calculated based on the corresponding commission rule.</p>
        rule_display_name (string): <p>The display name of the commission rule for reference and readability.</p>
      net_service_fee_info_list (object): <p>Returns a breakdown of the net service fees.</p><p>-only for BR local sellers.</p>
        rule_id (float): <p>The unique identifier of the service fee rule applied to calculate the net service fee.</p>
        fee_amount (float): <p>The net service fee amount calculated based on the corresponding service fee rule.</p>
        rule_display_name (string): <p>The display name of the service fee rule for reference and readability.</p>
        category (string): <p>The category of the service fee, indicating the type of service the fee is charged for.</p>
      seller_product_rebate (object): <p>The shopee rebate borne by seller.</p><p>-only for BR local sellers.</p>
        amount (float): <p>This is the portion of Shopee rebate borne by seller.</p>
        commission_fee_offset (float): <p>This is the offset to gross commission fee, reducing it to the net value.</p>
        service_fee_offset (float): <p>This is the offset to gross service fee, reducing it to the net value.</p>
      pix_discount (float): <p>[BR only]Final sum of pix discount of a specific order. (Only display for non cb sip affiliate shop.)</p>
      prorated_pix_discount_offset_return_items (float): <p>[BR only]This is the prorated value from pix discount due to adjustable RR. This field will only be updated when ther
      ads_escrow_top_up_fee_or_technical_support_fee (float): <p>Includes both ads escrow top up fee (auto escrow top up to your ads balance) and technical support fee (charged by Sh
      pay_per_sale (float): <p>Pay per Sale Ads Fee = Completed Order Sales attributed to ads / Target ROI</p>
      th_import_duty (float): <p>[TH only] Import Duty collected for imported goods entering Thailand</p>
      remaining_voucher (float): <p>[Only for BR local shop]Represents the portion of Shopee voucher that is not consumed after fee offset.</p>
    buyer_payment_info (object): <p>The buyer payment info at order checkout moment. (snapshot value)</p>
      buyer_payment_method (string): <p>The payment method used by buyer.</p>
      buyer_service_fee (string): <p>An additional service fee charged by shopee to Buyer at checkout. currently only applicable to ID region.<br />it is 
      buyer_tax_amount (float): <p>The tax amount paid by buyer.</p><p>currently this is a custom tax charged to CB orders in TW,CL,MX</p>
      buyer_total_amount (float): <p>The total amount paid by buyer at checkout moment.<br /></p>
      shopeevip_subtotal (float): <p>The subscription fee paid by buyer for ShopeeVIP.</p>
      bcrs_discount (float): <p>The deposit fee paid by buyer of $0.10 per container as part of the SG Beverage Container Return Scheme mandated by t
      credit_card_promotion (float): <p>The promotion provided by credit card.<br />it is an initial value (will not be updated after RR/cancellation)<br /><
      icms_tax_amount (float): <p>The icms tax paid by buyer. this is only applicable to BR region.<br />it is an initial value (will not be updated af
      import_tax_amount (float): <p>The import tax paid by buyer.&nbsp;<br />it is an initial value (will not be updated after RR/cancellation)<br /></p>
      initial_buyer_txn_fee (float): <p>Transaction fee paid by buyer for the order. (Only display for non cb sip affiliate shop. ).&nbsp;Most regions would 
      insurance_premium (float): <p>The insurance premium paid by buyer. Currently only applicable to some regions like ID &amp; BR</p><p>it is an initia
      iof_tax_amount (float): <p>The iof tax paid by buyer. this is only applicable for BR region.</p><p>it is an initial value (will not be updated a
      is_paid_by_credit_card (boolean): <p>Whether this order is paid by credit card. it's related to payment channel used at checkout<br /></p>
      merchant_subtotal (float): <p>The total item price paid by buyer at checkout.</p><p>it is an initial value and will not be updated after RR/cancell
      seller_voucher (float): <p>The voucher provided by seller to offset some value needs to be paid by buyer.</p><p>it is an initial value (will not
      shipping_fee (float): <p>The shipping fee paid by buyer. (Only display for non cb sip affiliate shop.&nbsp;<br /></p><p>it is an initial value
      shipping_fee_sst_amount (float): <p>The shipping fee sst paid by buyer. Currently apply to MY region only&nbsp;</p><p>it is an initial value (will not be
      shopee_voucher (float): <p>The voucher provided by Shopee to offset the amount need to be paid by buyer.</p><p>it is an initial value (will not 
      shopee_coins_redeemed (float): <p>This is an amount of coin used by buyer at checkout to offset some amount to be paid.&nbsp;</p><p>it is an initial va
      buyer_paid_packaging_fee (float): <p>The fee charged to the buyer for packaging materials.</p>
      trade_in_bonus (float): <p>The total amount of all trade-in bonuses applied to a transaction. This value is the summation of the bonuses contrib
      bulky_handling_fee (float): <p>A fee charged to the buyer for the special handling and transportation required for items that exceed a specified wei
      discount_pix (float): <p>The discount provided by PIX&nbsp;(Only applicable for BR region)</p>
      bcrs_deposit (float): <p>The deposit fee paid by buyer of $0.10 per container as part of the SG Beverage Container Return Scheme mandated by t
      ads_voucher_discount (float): <p>The voucher provided by Ads team to offset the amount need to be paid by buyer.</p><p>it is an initial value (will no
      buyer_instant_fee (float): <p>The subscription fee paid by buyer for instant</p><p>(Only for BR Local Shops)</p>
    sspl_fee (float): <p>Fee charged to sellers participating in the Special SPayLater (SSPL) programme. If there is a RR/Cancellation, this f
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): Error code
message (string): Error message

## Response Sample

```json
{
	"response": [
		{
			"escrow_detail": {
				"order_sn": "-",
				"buyer_user_name": "-",
				"return_order_sn_list": [
					"-"
				],
				"order_income": {
					"escrow_amount": 0.1,
					"order_original_price": 0.1,
					"original_price": 0.1,
					"order_selling_price": 0.1,
					"bcrs_deposit": 0.1,
					"order_seller_discount": 0.1,
					"seller_discount": 0.1,
					"order_discounted_price": 0.1,
					"shopee_discount": 0.1,
					"voucher_from_seller": 0.1,
					"voucher_from_shopee": 0.1,
					"voucher_from_external_party": 0.1,
					"coins": 0.1,
					"cross_border_tax": 0.1,
					"payment_promotion": 0.1,
					"commission_fee": 0.1,
					"service_fee": 0.1,
					"seller_transaction_fee": 0.1,
					"seller_lost_compensation": 0.1,
					"seller_coin_cash_back": 0.1,
					"escrow_tax": 0.1,
					"final_shipping_fee": 0.1,
					"actual_shipping_fee": 0.1,
					"shopee_shipping_rebate": 0.1,
					"shipping_fee_sst": 0.1,
					"shipping_fee_discount_from_pl": 0.1,
					"seller_shipping_discount": 0.1,
					"estimated_shipping_fee": 0.1,
					"seller_voucher_code": 0.1,
					"drc_adjustable_refund": 0.1,
					"refund_amount_to_buyer": 0.1,
					"cost_of_goods_sold": 0.1,
					"original_cost_of_goods_sold": 0.1,
					"original_shopee_discount": 0.1,
					"items": [
						{
							"item_id": 0,
							"item_name": "-",
							"item_sku": "-",
							"model_id": 0,
							"model_name": "-",
							"model_sku": "-",
							"line_item_id": 2600144043,
							"original_price": 0.1,
							"original_price_pri": 0.1,
							"selling_price": 0.1,
							"discounted_price": 0.1,
							"bcrs_deposit": 0.1,
							"seller_discount": 0.1,
							"shopee_discount": 0.1,
							"discount_from_coin": 0.1,
							"discount_from_voucher_shopee": 0.1,
							"discount_from_voucher_seller": 0.1,
							"activity_type": "-",
							"activity_id": 0,
							"is_main_item": true,
							"quantity_purchased": 0,
							"is_b2c_shop_item": true,
							"ams_commission_fee": 0.1,
							"is_kit": true,
							"kit_items": {
								"original_product_id": 0.1,
								"original_model_id": 0.1,
								"total_qty": 0.1,
								"original_price": 0.1,
								"proportional_price": 0.1
							},
							"promotion_list": [
								{
									"promotion_type": "seller_discount",
									"promotion_id": 871828283
								}
							]
						}
					],
					"escrow_amount_pri": 0.1,
					"buyer_total_amount_pri": 0.1,
					"original_price_pri": 0.1,
					"seller_return_refund_pri": 0.1,
					"commission_fee_pri": 0.1,
					"service_fee_pri": 0.1,
					"drc_adjustable_refund_pri": 0.1,
					"pri_currency": "-",
					"aff_currency": "-",
					"exchange_rate": 0.1,
					"reverse_shipping_fee": 0.1,
					"reverse_shipping_fee_sst": 0.1,
					"final_product_protection": 0.1,
					"credit_card_promotion": 0.1,
					"credit_card_transaction_fee": 0.1,
					"final_product_vat_tax": 0.1,
					"final_shipping_vat_tax": 0.1,
					"campaign_fee": 0.1,
					"sip_subsidy": 0.1,
					"sip_subsidy_pri": 0.1,
					"rsf_seller_protection_fee_claim_amount": 0.1,
					"rsf_seller_protection_fee_premium_amount": 0.1,
					"final_escrow_product_gst": 0.1,
					"final_escrow_shipping_gst": 0.1,
					"delivery_seller_protection_fee_premium_amount": 0.1,
					"order_ams_commission_fee": 0.1,
					"buyer_payment_method": 0.1,
					"instalment_plan": 0.1,
					"sales_tax_on_lvg": 0.1,
					"withholding_tax": 0.1,
					"overseas_return_service_fee": 0.1,
					"prorated_coins_value_offset_return_items": 0.1,
					"prorated_shopee_voucher_offset_return_items": 0.1,
					"prorated_seller_voucher_offset_return_items": 0.1,
					"prorated_payment_channel_promo_bank_offset_return_items": 0.1,
					"prorated_payment_channel_promo_shopee_offset_return_items": 0.1,
					"fsf_seller_protection_fee_claim_amount": 0.1,
					"shipping_seller_protection_fee_amount": 0.1,
					"final_return_to_seller_shipping_fee": 0.1,
					"vat_on_imported_goods": 0.1,
					"withholding_vat_tax": 1,
					"withholding_pit_tax": 2,
					"withholding_cit_tax": 3,
					"tax_registration_code": "8881234567-888",
					"seller_order_processing_fee": 3,
					"buyer_paid_packaging_fee": 0.1,
					"trade_in_bonus_seller": 0.1,
					"fbs_fee": 0.1,
					"net_commission_fee": 0.1,
					"net_service_fee": 0.1,
					"net_commission_fee_info_list": {
						"rule_id": 0.1,
						"fee_amount": 0.1,
						"rule_display_name": "-"
					},
					"net_service_fee_info_list": {
						"rule_id": 0.1,
						"fee_amount": 0.1,
						"rule_display_name": "-",
						"category": "-"
					},
					"seller_product_rebate": {
						"amount": 0.1,
						"commission_fee_offset": 0.1,
						"service_fee_offset": 0.1
					},
					"pix_discount": 0.1,
					"prorated_pix_discount_offset_return_items": 0.1,
					"ads_escrow_top_up_fee_or_technical_support_fee": 0.1,
					"th_import_duty": 0.1,
					"remaining_voucher": 10
				},
				"buyer_payment_info": {
					"buyer_payment_method": "-",
					"buyer_service_fee": "-",
					"buyer_tax_amount": 0.1,
					"buyer_total_amount": 0.1,
					"shopeevip_subtotal": 0.1,
					"bcrs_discount": 0.1,
					"credit_card_promotion": 0.1,
					"icms_tax_amount": 0.1,
					"import_tax_amount": 0.1,
					"initial_buyer_txn_fee": 0.1,
					"insurance_premium": 0.1,
					"iof_tax_amount": 0.1,
					"is_paid_by_credit_card": true,
					"merchant_subtotal": 0.1,
					"seller_voucher": 0.1,
					"shipping_fee": 0.1,
					"shipping_fee_sst_amount": 0.1,
					"shopee_voucher": 0.1,
					"shopee_coins_redeemed": 0.1,
					"buyer_paid_packaging_fee": 0.1,
					"trade_in_bonus": 0.1,
					"bulky_handling_fee": 0.1,
					"discount_pix": 0.1,
					"bcrs_deposit": 0.1,
					"ads_voucher_discount": 0.1,
					"buyer_instant_fee": 0.1
				}
			}
		}
	],
	"request_id": "c19642ca9935aa8a693c243e816fea41",
	"error": "-",
	"message": "-"
}
```
