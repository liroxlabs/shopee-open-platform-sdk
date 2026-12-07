# v2.merchant.get_merchant_warehouse_location_list

method: GET  path: /api/v2/merchant/get_merchant_warehouse_location_list

## Request Parameters


## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>The error key if there's error.<br /></p>
message (string): <p>Messages about the error and it's cause if there're errors.&nbsp;<br /></p>
response (object[]): 
  location_id (string): <p>Location identifier for stocks. Different location_ids represent that your addresses are in different item stocks<br 
  warehouse_name (string): <p>The warehouse name filled in when creating the warehouse address<br /></p>

## Response Sample

```json
{
    "error": null,
    "message": null,
    "request_id": "7131251eb8519f10dd18e03167a42d71",
    "response": [
        {
            "location_id": "CNZ",
            "warehouse_name": "warehouse1"
        }
    ]
}
```
