# v2.public.get_merchants_by_partner

method: GET  path: /api/v2/public/get_merchants_by_partner

## Request Parameters

- page_size (int) REQUIRED limits=100
  sample: 1
  desc: Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., per
- page_no (int) REQUIRED
  sample: 1
  desc: Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to star

## Response Parameters

authed_merchant_list (object[]): A list of merchants authorized to the partner.
  region (string): Merchant's area
  merchant_id (int): Shopee's unique identifier for a merchant.
  auth_time (timestamp): The timestamp when the merchant was authorized to the partner.
  expire_time (timestamp): Use this field to indicate the expiration date for merchant authorization.
request_id (string): The identifier for an API request for error tracking.
more (boolean): This is to indicate whether the list is more than one page. If this value is true, you may want to continue to check nex
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.

## Response Sample

```json
{"authed_merchant_list":[{"region":"KR","merchant_id":1,"auth_time":123,"expire_time":12312}],"request_id":"asdas","more":true}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/public/get_merchants_by_partner?page_no=1&page_size=1&partner_id=partner_id&sign=sign&timestamp=timestamp")
.asString();
```
