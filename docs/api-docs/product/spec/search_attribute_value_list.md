# v2.product.search_attribute_value_list

method: POST  path: /api/v2/product/search_attribute_value_list

## Request Parameters

- attribute_id (int32) REQUIRED
- value_name (string) REQUIRED
  desc: <p>search the keywords of the attributes value</p>
- cursor (int64) REQUIRED
- limit (int64) REQUIRED
  sample: 100
  desc: <p>The range is 1 to 100</p>

## Response Parameters

error (string): 
msg (string): 
warning (string): 
request_id (string): 
debug_message (string): 
response (object): 
  value_list (object[]): 
    value_id (int64): <p>The ID of the predefined attributes value.</p>
    value_name (string): <p>The name of the predefined attributes value.</p>
  page_info (object): 
    cursor (int64): 
    has_next (boolean): 

## Response Sample

```json
(none)
```
