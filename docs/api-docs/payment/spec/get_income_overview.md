# v2.payment.get_income_overview

method: GET  path: /api/v2/payment/get_income_overview

## Request Parameters

- income_status (int32) REQUIRED
  sample: 1
  desc: <p><b><u>Status of Seller Income payout (Enum - Desc)</u></b></p><p><br /></p><p><b><u>Local Shop</u></b></p><p>1 -Released</p><p>2 - Pending</p><p><b

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  latest_payout_date (string): <p>The latest payout date for the released income. Format: YYYY-MM-DD. Only for CN shops.</p>
  total_income (object): <p>Object containing total income components.</p>
    pending_amount (float): <p>Total amount pending release (Local: orders before ESCROW_PAID; CB: orders before ESCROW_PAYOUT).</p><p>&lt;path&gt;&
    to_release_amount (float): <p>Amount queued for release in the next payout cycle (CB only). Not applicable for Local shops.</p><p>&lt;path&gt;&lt;/
    released_amount (float): <p>Total amount successfully released to the seller.</p><p>&lt;path&gt;&lt;/path&gt;<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f34151e704736b612a6b9ae101",
    "total_income": {
        "pending_amount": 4010,
        "released_amount": 1545
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/payment/get_income_overview?access_token=access_token&income_status=1&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
