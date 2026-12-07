# v2.product.update_price

method: POST  path: /api/v2/product/update_price

## Request Parameters

- item_id (int64) REQUIRED
  sample: 1000
  desc: ID of item.
- price_list (object[]) REQUIRED
  desc: Length should be between 1 to 50.
    - model_id (int64) REQUIRED
      desc: 0 for no model item.
    - original_price (float) REQUIRED
      desc: <p>Original price for this model.</p><p><b><font color="#c24f4a">For CO local VAT responsible seller：</font></b>Please remember the price you set in h

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.
response (object): 
  failure_list (object[]): Fail model list.
    model_id (int64): ID of model.
    failed_reason (string): Reason for failure.
  success_list (object[]): Success model list.
    model_id (int64): ID of model.
    original_price (float): Original price for model.

## Response Sample

```json
{
"error": "",
"message": "",
"warning": "",
"request_id": "aaaaaaa",
"response": {
"failure_list": [{
"model_id": 3456,
"failed_reason": "fail"
}],
"success_list": [{
"model_id": 0,
"original_price": 11.11
}]
}
}
```
