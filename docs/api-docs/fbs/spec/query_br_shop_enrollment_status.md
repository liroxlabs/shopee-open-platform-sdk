# v2.fbs.query_br_shop_enrollment_status

method: GET  path: /api/v2/fbs/query_br_shop_enrollment_status

## Request Parameters


## Response Parameters

message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
response (object): 
  shop_id (int64): <p>Shopee's unique identifier for a shop</p>
  enrollment_status (int32): <p>1: enable enrollment</p><p>2: disable enrollment</p><p>3: already enrollment</p>
  enable_enrollment_time (int64): <p>The time of this shop able to enroll FBS.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>

## Response Sample

```json
(none)
```
