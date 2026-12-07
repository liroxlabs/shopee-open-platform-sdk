# v2.product.update_sip_item_price

method: POST  path: /api/v2/product/update_sip_item_price

## Request Parameters

- item_id (int) REQUIRED
  sample: 1000
  desc: ID of item.
- sip_item_price (object[]) REQUIRED
    - model_id (int) REQUIRED
      desc: 0 for no model item.
    - sip_item_price (float) REQUIRED
      desc: SIP item price.

## Response Parameters

error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
warning (string): Warning message.
request_id (string): The identifier for an API request for error tracking.

## Response Sample

```json
{
"error": "",
"message": "",
"warning": "",
"request_id": "aaaaaaa",
}
```
