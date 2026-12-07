# v2.global_product.get_local_adjustment_rate

method: GET  path: /api/v2/global_product/get_local_adjustment_rate

## Request Parameters

- shop_id (int64) REQUIRED
  desc: <p>The unique identifier of the shop whose adjustment rate is being queried</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  local_adjustment_rate (float): <p>The multiplier used to adjust the cross-border original price to local price</p>

## Response Sample

```json
(none)
```
