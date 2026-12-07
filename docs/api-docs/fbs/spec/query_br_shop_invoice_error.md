# v2.fbs.query_br_shop_invoice_error

method: GET  path: /api/v2/fbs/query_br_shop_invoice_error

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>max: 100</p>

## Response Parameters

message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
response (object): 
  total (int64): 
  list (object[]): 
    shop_id (int64): <p>Shopee's unique identifier for a shop.</p>
    biz_request_type (int32): <p>1: Inbound</p><p>2: Return From Warehouse</p><p>3:&nbsp;Sales order invoice</p><p>4: Move Transfer</p><p>5：IA</p>
    biz_request_id (string): <p>Return by default. The business FBS request order ID.</p>
    fail_reason (string): <p>Invoice issuance failed reason.</p>
    fail_type (int32): <p>1: sku tax info error</p><p>2: seller tax info error</p>
    invoice_deadline_time (int64): <p>The expired time of this failed invoice. If expired, then this request order would be cancelled.</p>
    shop_sku_list (object[]): 
      shop_item_id (int64): <p>ID of item</p>
      shop_model_id (int64): <p>ID of model</p>
      shop_item_name (string): <p>Name of item</p>
      shop_model_name (string): <p>Name of model</p>
      fail_reason (string): <p>Invoice issuance failed reason.</p>
    invoice_id (string): <p>Invoice ID</p>
    reminder_desc (string): <p>remind seller if this block issue is not solved , it will block the shop or item</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>

## Response Sample

```json
(none)
```
