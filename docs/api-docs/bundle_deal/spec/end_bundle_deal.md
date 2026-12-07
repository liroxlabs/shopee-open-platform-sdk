# v2.bundle_deal.end_bundle_deal

method: POST  path: /api/v2/bundle_deal/end_bundle_deal

## Request Parameters

- bundle_deal_id (int32) REQUIRED
  sample: 11111
  desc: Shopee's unique identifier for a bundle deal activity.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
request_id (string): The identifier of the API request for error tracking
response (object): Detail informations you are querying.
  bundle_deal_id (int32): Shopee's unique identifier for a bundle deal activity.

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "401185ecbb1f8dc1fabf4f96bbaa0884",
    "response": {
       "bundle_deal_id": 11111
    }
}
```
