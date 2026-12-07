# v2.bundle_deal.get_bundle_deal_item

method: GET  path: /api/v2/bundle_deal/get_bundle_deal_item

## Request Parameters

- bundle_deal_id (int32) REQUIRED
  sample: 113891
  desc: Shopee's unique identifier for a bundle deal activity.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking
response (object): 
  item_list (object[]): The list of bundle deal item
    item_id (int64): Shopee's unique identifier for a bundle deal activity.
    status (int32): The status of items：enable = 1，disable =0
  total_count (int32): The number of  items in this bundle deal

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "2cda1f9c9b44449aedbc11d93dced242",
    "response": {
        "item_list": [
        {
            "item_id": 13567304112,
            "status": 1
        }
        ],
        "total_count"： 1
    }
}
```

## Request Sample (Java)

```java
{
    "bundle_deal_id": 113891
}
```
