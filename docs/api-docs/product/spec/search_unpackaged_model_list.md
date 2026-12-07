# v2.product.search_unpackaged_model_list

method: POST  path: /api/v2/product/search_unpackaged_model_list

## Request Parameters

- page_size (int32) REQUIRED
  sample: 2
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- cursor (string) REQUIRED
  desc: <p>Specifies the starting entry of data to return in the current call. Default is "". If data is more than one page, the cursor can be some entry to s
- item_id (int64) REQUIRED
  desc: <p>Shopee's unique identifier for an item.</p>
- item_name (string) REQUIRED
  sample: JIT
  desc: <p>Name of the item.</p>
- model_id (int64) REQUIRED
  desc: <p>Shopee's unique identifier for a model under item.</p>
- unpackaged_sku_id (string) REQUIRED
  desc: <p>Unpackaged SKU ID of the model.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  total_count (int32): <p>Total number of models that match the condition.</p>
  next_cursor (string): <p>Pass the next_cursor in the next request as cursor to get the next page data.</p>
  model_list (object[]): <p>List of models that match the condition.</p>
    item_id (int64): <p>Shopee's unique identifier for an item.</p>
    item_name (string): <p>Name of the item.</p>
    model_id (int64): <p>Shopee's unique identifier for a model under item.&nbsp;0 for no model item.</p>
    unpackaged_sku_id (string): <p>Unpackaged SKU ID of the model.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f3385f4c70a0cb5b51a64a1001:020000d4bb579ca4:0100035fc1c9bf17",
    "response": {
        "total_count": 13,
        "next_cursor": "1742200912,14254207168",
        "model_list": [
            {
                "item_id": 844078646,
                "item_name": "JIT Item 1",
                "model_id": 14254207169,
                "unpackaged_sku_id": "844078646_14254207169"
            },
            {
                "item_id": 844078646,
                "item_name": "JIT Item 1",
                "unpackaged_sku_id": "844078646_14254207168",
                "model_id": 14254207168
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/product/search_unpackaged_model_list?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"page_size\": 2,
   \"item_name\": \"JIT\"
}")
.asString();
```
