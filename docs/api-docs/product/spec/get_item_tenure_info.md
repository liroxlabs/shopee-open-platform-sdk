# v2.product.get_item_tenure_info

method: POST  path: /api/v2/product/get_item_tenure_info

## Request Parameters

- item_id (int64) REQUIRED
  sample: 123456
  desc: <p>Need fill in item_id, if not fill in item_id or item_id = 0, will only return shop tenure info.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.</p>
request_id (string): <p>The identifier for an API request for error tracking</p>
response (object): 
  tenure_setting (object[]): 
    toggle_status (boolean): <p>Indicate item current open tenure or not, false means not open tenure, true means open tenure.</p>
    tenure_key (int32): <p>Indicate item current tenure.</p>
  metadata (object[]): 
    allow_item_managment (boolean): <p>Indicate whether item can change tenrue (shop-level setting).</p>
    sspl_possible_tenures (int32[]): <p>Indicate which tenure item can set (shop-level setting).</p>
    can_change_tenures (boolean): 

## Response Sample

```json
{
  "error": "",
  "message": "",
  "warning": "",
  "request_id": "6b0dcb3e7c2f4a3d9fbc8a52c42a36c1",
  "response": {
    "tenure_setting": {
      "toggle_status": true,
      "tenure_key": 12
    },
    "metadata": {
      "allow_item_management": true,
      "sspl_possible_tenures": [3, 6, 12],
      "can_change_tenures": true
    }
  }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/product/get_item_tenure_info?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"item_id\": 123456
}")
.asString();
```
