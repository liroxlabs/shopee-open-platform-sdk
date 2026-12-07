# v2.payment.get_billing_transaction_info

method: POST  path: /api/v2/payment/get_billing_transaction_info

## Request Parameters

- billing_transaction_info_type (int) REQUIRED
  sample: 1
  desc: <p>Billing transaction types: 1: TO_RELEASE, 2:&nbsp;RELEASED</p>
- encrypted_payout_ids (string[]) REQUIRED
  sample: ["10376329180766","637926329180767"]
  desc: <p>encrypted_payout_id get from API: v2.get_payout_info</p><p><br /></p><p><br /></p><p>when&nbsp;encrypted_payout_id provided and billing_transaction
- cursor (string) REQUIRED
  sample: ""
  desc: <p>Specifies the starting entry of data to return in the current call. Default is "". If data is more than one page, the offset can be some entry to s
- page_size (int) REQUIRED
  sample: 100
  desc: <p>Number of pages returned max:100<br /></p>

## Response Parameters

error (string): <p>Error code<br /></p>
message (string): <p>Error message<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  transactions (object): 
    amount (float): <p>each transaction's amount<br /></p>
    currency (string): <p>transaction currency<br /></p>
    order_sn (string): <p>transaction currency<br /></p>
    cost_header (string): <p>transaction belongs to which type<br /></p>
    scenario (string): <p>transaction detailed scenarios<br /></p>
    remark (string): <p>detailed description for this transactions<br /></p>
    level (string): <p>To define this transaction happen at order level or shop level. e.g. shop level adjustment<br /></p>
    billing_transaction_type (string): <p>could be Escrow (Order Income) or Adjustment (for this order)<br /></p>
    billing_transaction_status (string): <p>Will be either "To Release" or "Released".<br /></p>
  more (boolean): 
  next_cursor (string): 

## Response Sample

```json
{
    "response": {
        "transactions": [
            {
                "amount": -594.78,
                "currency": "SGD",
                "order_sn": "230712RFB30UES",
                "cost_header": "Refund Amount",
                "scenario": "Return Refund After Order Completed",
                "remark": "Deduction on return refund requests raised after order is completed",
                "level": "ORDER",
                "billing_transaction_type": "ADJUSTMENT",
                "billing_transaction_status": "RELEASED"
            }
        ],
        "more": false,
        "next_cursor": ""
    },
    "error": "",
    "message": "",
    "request_id": "dec735be0923db4f300912f713010900"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://open.admin.uat.shopee.io/api/v2/payment/get_billing_transaction_info?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"billing_transaction_info_type\": 1,
   \"cursor\": \"\\"\\"\",
   \"encrypted_payout_ids\": [
      \"10376329180766\",
      \"637926329180767\"
   ],
   \"page_size\": 100
}")
.asString();
```
