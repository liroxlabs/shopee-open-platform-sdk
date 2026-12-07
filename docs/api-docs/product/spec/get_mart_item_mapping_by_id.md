# v2.product.get_mart_item_mapping_by_id

method: POST  path: /api/v2/product/get_mart_item_mapping_by_id

## Request Parameters

- mart_item_id (int64) REQUIRED
  desc: <p>The item ID of the item in the Mart shop.</p>
- outlet_shop_id_list (int64[]) REQUIRED
  desc: <p>A list of outlet shop IDs used to filter the mapping results.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  item_mapping_list (object[]): <p>A list of item mapping records between the Mart item and its corresponding outlet items.</p>
    mart_item_id (int64): <p>The item ID of the item in the Mart shop.</p>
    outlet_item_id (int64): <p>The item ID of the corresponding item in the outlet shop.</p>
    model_mapping (object[]): <p>The mapping relationship between Mart models and outlet models under the mapped items.</p>
      mart_model_id (int64): <p>The model ID of the product in the Mart shop.</p>
      outlet_model_id (int64): <p>The model ID of the corresponding product in the outlet shop.</p>

## Response Sample

```json
(none)
```
