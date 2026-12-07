# v2.ams.get_validation_list

method: GET  path: /api/v2/ams/get_validation_list

## Request Parameters


## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  validation_list (object[]): 
    validation_id (string): <p>Unique identifier of the billing entry.</p>
    payment_method (int32): <p>Payment method. Applicable values:</p><p>1 = Online</p><p>2 = Offline</p>
    validation_month (int32): <p>Billing month in the format YYYYMM (e.g., 202405).</p>
    campaign_source (string): <p>Source of campaign setup. Applicable values:</p><p>ShopeeManaged</p><p>Seller</p>
    online_bill (object): <p>Billing details when payment method is Online.</p>
      total_amount (float): <p>Total commission amount for the billing month.</p>
      bill_status (int32): <p>Billing Status. Applicable values:</p><p>1 = Pending<br />2 = Completed</p><p>3 = In process</p><p>4 = To pay via pay
      deducted_amount (float): <p>Commission amount already deducted.</p>
      ams_credit_deducted_amount (float): <p>Commission amount paid using AMS Credits</p>
      pending_amount (int64): <p>Commission amount pending deduction.</p>
    offline_bills (object[]): <p>List of billing details when payment method is Offline, grouped by order placement month.<br /></p>
      order_place_month (int32): <p>Order placement month in the format YYYYMM.</p>
      total_amount (float): <p>Total commission amount = commission_amount_after_tax + ams_credit_deducted_amount.</p>
      commission_amount (float): <p>Offline commission amount before tax.</p>
      commission_amount_after_tax (float): <p>Offline commission amount including tax.</p>
      ams_credit_deducted_amount (float): <p>Commission amount already paid using AMS Credits.</p>

## Response Sample

```json
{
	"error": "",
	"message": "",
	"request_id": "b937c04e554847789cbf3fe33a0ad5f1",
	"response": {
		"validation_list": [
			{
				"validation_id": "363636002508",
				"payment_method": 1,
				"validation_month": 202508,
				"campaign_source": "ShopeeManaged",
				"online_bill": {
					"total_amount": 300,
					"bill_status": 2,
					"deducted_amount": 300,
					"ams_credit_deducted_amount": 200,
					"pending_amount": 0
				},
				"offline_bills": [
					{
						"order_place_month": 202507,
						"total_amount": 420.5,
						"commission_amount": 200,
						"commission_amount_after_tax": 220,
						"ams_credit_deducted_amount": 200.5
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
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/ams/get_validation_list?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
