# v2.global_product.get_shop_publishable_status

method: GET  path: /api/v2/global_product/get_shop_publishable_status

## Request Parameters

- global_item_id (int) REQUIRED
  sample: 3000141126
  desc: <p>Id of global item.<br /></p>
- offset (int) REQUIRED
  sample: 0
  desc: <p>Specifies the starting entry of data to return in the current call. Default is 0. if data is more than one page, the offset can be some entry to st
- page_size (int) REQUIRED
  sample: 10
  desc: <p>the size of one page.Max=100<br /></p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
warning (string): <p>Warning message.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): <p>Detail informations you are querying.<br /></p>
  shop_publishable_status_list (object[]): <p>Detail of publishable shops.<br /></p>
    shop_id (int): <p>Id of publishable shop.<br /></p>
    region (string): <p>Region of published shop.<br /></p>
    shop_publishable_status (boolean): <p>If the shop is publishable, ture means shop is publishable, fals means shop is unpublishable<br /></p>
    unpublishable_reason (string): <p>Return the unpublishable reason. If the shop is publishable, will return empty for this field.<br /></p>
  has_next_page (boolean): <p>This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to c
  next_offset (int): <p>if has_next_page is true, this value need set to next request.offset<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "69aa79bae99af55acb97f3b1f9827441",
    "response": {
        "has_next_page": true,
        "next_offset": 4,
        "shop_publishable_status_list": [
            {
                "region": "MY",
                "shop_id": 221367014,
                "shop_publishable_status": false,
                "unpublishable_reason": "The shop is Affiliate Shop"
            },
            {
                "region": "SG",
                "shop_id": 222113141,
                "shop_publishable_status": false,
                "unpublishable_reason": "Shop is not authorized"
            }
        ]
    },
    "warning": ""
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://open.admin.uat.shopee.io/api/v2/global_product/get_shop_publishable_status?access_token=access_token&global_item_id=3000141126&merchant_id=merchant_id&offset=0&page_size=10&partner_id=partner_id&sign=sign&timestamp=timestamp")
.asString();
```
