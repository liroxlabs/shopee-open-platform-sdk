# v2.product.search_item

method: GET  path: /api/v2/product/search_item

## Request Parameters

- offset (string) REQUIRED
  sample: 0
  desc: Specifies the starting entry of data to return in the current call. Default is empty. if data is more than one page, the offset can be some entry to s
- page_size (int) REQUIRED limits= [1,100]
  sample: 10
  desc: the size of one page.
- item_name (string) REQUIRED
  sample: apple
  desc: name of item.
- attribute_status (int) REQUIRED
  sample: 2
  desc: 1:get item lack of requires attribute.   2:get item lack of optional attribute.
- item_sku (string) REQUIRED
  sample: sku
  desc: <p>sku. If you search for item_sku and item_name at the same time, only the results that match item_sku will be returned. If you search for item_sku a
- item_status (string[]) REQUIRED
  sample: ["NORMAL"]
  desc: <p>NORMAL/BANNED/UNLIST/<b><font color="#c24f4a">REVIEWING/SELLER_DELETE/SHOPEE_DELETE</font></b></p><p>If you want to search multiple status, please 
- deboost_only (boolean) REQUIRED
  sample: true
  desc: <p>If deboost_only is true, then API will return items whose deboost is true, if deboost_only is empty or false, then API will return items whose debo

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Indicate waring details if hit waring. Empty if no waring happened.
request_id (string): The identifier for an API request for error tracking
response (object): 
  item_id_list (int[]): List of  item ID.
  total_count (int): Total num of items match condation.
  next_offset (string): If has_next_page is true, this value need set to next request.offset

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "6faac36a4a3242aabad2941e3acd7297",
    "response": {
        "item_id_list": [
           653211,564331
        ],
        "next_offset":"xsszxjcdeahx",
        "total_count": 100,
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/search_item?access_token=access_token&attribute_status=2&item_name=apple&offset=0&page_size=10&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
