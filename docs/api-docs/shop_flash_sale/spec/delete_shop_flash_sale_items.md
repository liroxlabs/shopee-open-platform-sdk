# v2.shop_flash_sale.delete_shop_flash_sale_items

method: POST  path: /api/v2/shop_flash_sale/delete_shop_flash_sale_items

## Request Parameters

- flash_sale_id (int64) REQUIRED
- item_ids (int64[]) REQUIRED
  desc: <p>if you delete a item, will delete all models of the item</p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): 
  failed_items (object[]): 
    item_id (int64): 
    model_id (int64): <p>If the item has no variation, this field will be empty</p>
    err_code (int32): 
    err_msg (string): <p>the reason why the model cannot be added</p>
    unqualified_conditions (object[]): <p>if the model doesn't meet a criteria, will show the detail in this field<br /></p>
      unqualified_code (int32): 
      unqualified_msg (string): 

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "7a4a04778a8a10b5a5a2111c6cc32541",
    "response": {}
}
```
