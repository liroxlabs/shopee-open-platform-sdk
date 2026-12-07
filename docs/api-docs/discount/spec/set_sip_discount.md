# v2.discount.set_sip_discount

method: POST  path: /api/v2/discount/set_sip_discount

## Request Parameters

- region (string) REQUIRED
  sample: TH
  desc: <p>The region of SIP affiliate shop that needs to set discount.</p>
- sip_discount_rate (int32) REQUIRED
  sample: 15
  desc: <p>The overall market discount rate that will apply to all items for SIP affiliate shop in current region.</p>

## Response Parameters

error (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  region (string): <p>The region of SIP affiliate shop.<br /></p>
  status (string): <p>The status of discount for SIP affiliate shop in current region, can be upcoming/ongoing, excluding expired discounts
  sip_discount_rate (int32): <p>The discount rate set for SIP affiliate shop in current region.<br /></p>
  start_time (timestamp): <p>The start time of discount for SIP affiliate shop in current region,&nbsp;in UNIX seconds.</p><p><br /></p><p>Note: T
  end_time (timestamp): <p>The end time of discount for SIP affiliate shop in current region,&nbsp;in UNIX seconds.<br /></p><p><br /></p><p>Not
  create_time (timestamp): <p>The create time of discount for SIP affiliate shop in current region,&nbsp;in UNIX seconds.<br /></p>
  update_time (timestamp): <p>The latest update time of discount for SIP affiliate shop in current region,&nbsp;in UNIX seconds.<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f3300e04ac796fc84da9585701",
    "response": {
        "create_time": 1741686627,
        "end_time": 1757240426,
        "region": "TH",
        "sip_discount_rate": 15,
        "start_time": 1741688426,
        "status": "upcoming",
        "update_time": 1741686627
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/discount/set_sip_discount?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"region\": \"TH\",
   \"sip_discount_rate\": 15
}")
.asString();
```
