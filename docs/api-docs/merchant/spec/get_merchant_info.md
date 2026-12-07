# v2.merchant.get_merchant_info

method: GET  path: /api/v2/merchant/get_merchant_info

## Request Parameters


## Response Parameters

merchant_name (string): Name of the merchant.
auth_time (timestamp): The timestamp when the merchant was authorized to the partner.
expire_time (timestamp): Use this field to indicate the expiration date for merchant authorization.
request_id (string): The identifier for an API request for error tracking.
merchant_currency (string): <p>The three-digit code representing the currency unit used for the item in this merchant. If currency haven't been sett
merchant_region (string): <p>Region of the merchant. Including KR, HK and CN.<br /></p>
is_upgraded_cbsc (boolean): <p>Use this filed to indicate whether this merchant is upgraded to cbsc.<br /></p>

## Response Sample

```json
{
    "merchant_name": "CNSC Company 7",
    "is_cnsc": true,
    "request_id": "4022b2fcf376045bba533b504e02476a",
    "auth_time": 1650624369,
    "expire_time": 1682179199,
    "merchant_currency": "CNY",
    "merchant_region": "CN",
    "is_upgraded_cbsc": true,
    "error": "",
    "message": ""
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/merchant/get_merchant_info?access_token=access_token&merchant_id=merchant_id&partner_id=partner_id&sign=sign&timestamp=timestamp")
.asString();
```
