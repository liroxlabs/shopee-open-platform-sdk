# v2.public.get_shops_by_partner

method: GET  path: /api/v2/public/get_shops_by_partner

## Request Parameters

- page_size (int) REQUIRED limits=100
  sample: 1
  desc: Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., per
- page_no (int) REQUIRED
  sample: 1
  desc: Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to star

## Response Parameters

authed_shop_list (object[]): A list of shops authorized to the partner.
  region (string): Shop's area
  shop_id (int): Shop id
  auth_time (timestamp): The timestamp when the shop was authorized to the partner.
  expire_time (timestamp): Use this field to indicate the expiration date for shop authorization.
  sip_affi_shop_list (object[]): SIP affiliate shops info list
    region (string): Affiliate Shop's area
    affi_shop_id (int): Affiliate shop's id
request_id (string): The identifier for an API request for error tracking.
more (boolean): This is to indicate whether the list is more than one page. If this value is true, you may want to continue to check nex

## Response Sample

```json
 {"authed_shop_list":[{"shop_id":123,"region":"TW","sip_affi_shops":[{"affi_shop_id":261373,"region":"MY"},{"affi_shop_id":261374,"region":"ID"},{"affi_shop_id":261375,"region":"TH"},{"affi_shop_id":261376,"region":"PH"},{"affi_shop_id":261377,"region":"SG"},{"affi_shop_id":261378,"region":"VN"}],"auth_time":1610533441,"expire_time":1642069441}],"request_id":"0b8f39a76e6ada92247b416c768363ee","more":false}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/public/get_shops_by_partner?page_no=1&page_size=1&partner_id=partner_id&sign=sign&timestamp=timestamp")
.asString();
```
