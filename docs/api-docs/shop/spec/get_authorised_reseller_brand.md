# v2.shop.get_authorised_reseller_brand

method: GET  path: /api/v2/shop/get_authorised_reseller_brand

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  is_authorised_reseller (boolean): <p>This is to indicate whether the shop is authorised reseller.</p>
  total_count (int64): <p>The number of authorised brand linked with the shop.</p>
  more (boolean): <p>This is to indicate whether the authorised brand list is more than one page. If this value is true, you may want to c
  authorised_brand_list (object[]): 
    brand_id (int64): <p>ID of the authorised brand, it may be the same in different regions.</p>
    brand_name (string): <p>Name of the authorised brand.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "b8b833d5a7284dfd80f3fe8b108a1a15",
    "response": {
        "authorised_brand_list": [
            {
                "brand_id": 1,
                "brand_name": "test brand 1"
            },
            {
                "brand_id": 2,
                "brand_name": "test brand 2"
            }
        ],
        "is_authorised_reseller": true,
        "more": false,
        "total_count": 2
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/shop/get_authorised_reseller_brand?access_token=access_token&page_no=1&page_size=10&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
