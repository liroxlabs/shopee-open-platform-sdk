# v2.global_product.delete_global_item

method: POST  path: /api/v2/global_product/delete_global_item

## Request Parameters

- global_item_id (int) REQUIRED
  sample: 2800146127
  desc: The id of global item to delete.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier of the API request for error tracking.
response (object): 
  failure_delete_item (object[]): If delete failed, this field shows the details.
    shop_id (int): The id of shop corresponding to the related item failed to delete.
    item_id (int): The id of related item failed to delete.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "98eae35efff24dd0974c21a847127184",
    "response": {
        "failure_delete_item": [
            {
                "shop_id": 14599,
                "item_id": 20001863
            }
        ]
    }
}

```
