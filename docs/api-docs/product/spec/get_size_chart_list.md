# v2.product.get_size_chart_list 

method: GET  path: /api/v2/product/get_size_chart_list

## Request Parameters

- category_id (string) REQUIRED
  sample: 100087
  desc: <p>category id under this shop<br /></p>
- page_size (string) REQUIRED
  sample: 10
  desc: <p>the size of one page.&nbsp;Max=50.<br /></p>
- cursor (string) REQUIRED
  sample: 1683255510
  desc: <p>Specifies the starting entry of data to return in the current call. Default is "". If data is more than one page, the cursor can be some entry to s

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
warning (string): <p>Warning message.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  size_chart_list (object[]): 
    size_chart_id (string): <p>ID of new size chart<br /></p>
  total_count (string): <p>total number of new size chart under requested category_id<br /></p>
  next_cursor (string): <p>if next_cursor has value, this value need set to next request.cursor<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "8a7d65b766b436dd2422f48cef581020:02000076382d9b5f:010000e448da4e30",
    "response": {
        "next_cursor": "",
        "size_chart_list": [
            {
                "size_chart_id": 700024641
            },
            {
                "size_chart_id": 700024613
            },
            {
                "size_chart_id": 700024605
            }
        ],
        "total_count": 3
    },
    "warning": ""
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://open.admin.uat.shopee.io/api/v2/product/get_size_chart_list?access_token=access_token&category_id=100087&cursor=1683255510&page_size=10&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
