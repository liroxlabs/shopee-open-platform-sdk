# v2.discount.get_sip_discounts

method: GET  path: /api/v2/discount/get_sip_discounts

## Request Parameters

- region (string) REQUIRED
  sample: SG
  desc: <p>The region of SIP affiliate shop that needs to get discount information.</p><p>If do not pass, will return the discount information set for all SIP

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): 
  discount_list (object[]): <p>List of discounts in each region. Will be filtered based on the "region" request parameter.<br /></p>
    region (string): <p>The region of SIP affiliate shop.</p>
    status (string): <p>The status of discount for SIP affiliate shop in current region, can be upcoming/ongoing, excluding expired discounts
    sip_discount_rate (int32): <p>The discount rate set for SIP affiliate shop in current region.</p>
    start_time (timestamp): <p>The start time of discount for SIP affiliate shop in current region,&nbsp;in UNIX seconds.</p>
    end_time (timestamp): <p>The end time of discount for SIP affiliate shop in current region,&nbsp;in UNIX seconds.</p>
    create_time (timestamp): <p>The create time of discount for SIP affiliate shop in current region,&nbsp;in UNIX seconds.</p>
    update_time (timestamp): <p>The latest update time of discount for SIP affiliate shop in current region,&nbsp;in UNIX seconds.</p>

## Response Sample

```json
{
    "error":"",
    "message":"",
    "request_id": "e3e3e7f3300de2e82e651bc000846f01",
    "response": {
        "discount_list": [
            {
                "create_time": 1741233412,
                "end_time": 1756787212,
                "region": "SG",
                "sip_discount_rate": 10,
                "start_time": 1741235212,
                "status": "ongoing",
                "update_time": 1741233412
            },
            {
                "create_time": 1741686019,
                "end_time": 1757239818,
                "region": "TW",
                "sip_discount_rate": 30,
                "start_time": 1741687818,
                "status": "upcoming",
                "update_time": 1741686019
            },
            {
                "create_time": 1741147131,
                "end_time": 1756700931,
                "region": "MY",
                "sip_discount_rate": 20,
                "start_time": 1741148931,
                "status": "ongoing",
                "update_time": 1741147131
            },
            {
                "create_time": 1740563735,
                "end_time": 1756117535,
                "region": "PH",
                "sip_discount_rate": 20,
                "start_time": 1740565535,
                "status": "ongoing",
                "update_time": 1740563735
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/discount/get_sip_discounts?access_token=access_token&partner_id=partner_id&region=SG&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
