# v2.account_health.get_listings_with_issues

method: GET  path: /api/v2/account_health/get_listings_with_issues

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  listing_list (object[]): <p>Listing with issues.</p>
    item_id (int64): <p>Item ID.</p>
    reason (int32): <p>Reason of this item. Applicable values:&nbsp;</p><p>1: Prohibited</p><p>2: Counterfeit</p><p>3: Spam</p><p>4: Inappro
  total_count (int32): <p>Total number of listing with issues.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f32549047c2083b6f047624c01:0100020ab84cd22c:0000007ad1030734",
    "response": {
        "listing_list": [
            {
                "item_id": 100963774,
                "reason": 1
            },
            {
                "item_id": 100920076,
                "reason": 2
            },
            {
                "item_id": 100920056,
                "reason": 3
            },
            {
                "item_id": 100920055,
                "reason": 4
            },
            {
                "item_id": 100902880,
                "reason": 5
            },
            {
                "item_id": 100816024,
                "reason": 6
            },
            {
                "item_id": 100816023,
                "reason": 7
            }
        ],
        "total_count": 7
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/account_health/get_listings_with_issues?access_token=access_token&page_no=1&page_size=10&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
