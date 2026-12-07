# v2.merchant.get_shop_list_by_merchant

method: GET  path: /api/v2/merchant/get_shop_list_by_merchant

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to star
- page_size (int32) REQUIRED
  sample: 100
  desc: Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., per

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
shop_list (object[]): list of shop authorized to the partner and bound to the merchant.
  shop_id (int64): Shopee's unique identifier for a shop.
  sip_affi_shops (object[]): List of SIP affiliate shops.Only primary shop will return this parameter
    affi_shop_id (int64): Affiliate shop's id.
more (boolean): This is to indicate whether the list is more than one page. If this value is true, you may want to continue to check nex

## Response Sample

```json
{
    "request_id": "nGwxMqhTRqgbpfmNlbvgcTZEenLPmyyo",
    "is_cnsc": true,
    "shop_list": [
        {
            "shop_id": 601306294
        }
    ],
    "more": false
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/merchant/get_shop_list_by_merchant?access_token=access_token&merchant_id=merchant_id&page_no=1&page_size=100&partner_id=partner_id&sign=sign&timestamp=timestamp")
.asString();
```
