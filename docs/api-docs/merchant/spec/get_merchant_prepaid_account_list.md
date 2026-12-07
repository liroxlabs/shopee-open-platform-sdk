# v2.merchant.get_merchant_prepaid_account_list

method: GET  path: /api/v2/merchant/get_merchant_prepaid_account_list

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error.&nbsp;Empty if no error happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): <p>Detail informations you are querying.</p>
  total (int32): 
  list (object[]): 
    prepaid_account_id (int64): <p>Record ID</p>
    prepaid_account_courier_key (string): <p>Courier Company Key (快递公司编码).</p>
    prepaid_account_courier_name (string): <p>Courier Company Name (快递公司名称).</p>
    prepaid_account_partner_id (string): <p>Prepaid Account Number (电子面单账户号码).</p>
    prepaid_account_partner_key (string): <p>Prepaid Account Password (电子面单账户密码).</p>
    prepaid_account_partner_secret (string): <p>Partner Secret (电子面单密钥).</p>
    prepaid_account_partner_name (string): <p>Partner Name (电子面单客户账户名称).</p>
    prepaid_account_partner_net (string): <p>Branch Name (网点名称).</p>
    prepaid_account_partner_code (string): <p>Partner Code (电子面单承载编号).</p>
    prepaid_account_check_man (string): <p>Delivery Agent Name (电子面单承载快递员名).</p>
    prepaid_account_is_default (boolean): <p>This is to indicate whether the prepaid account is Default Prepaid Account.</p>
  more (boolean): <p>This is to indicate whether the list is more than one page. If this value is true, you may want to continue to check 

## Response Sample

```json
{
    "error": "",
    "request_id": "77d031430cb946209c877fef646be9f5",
    "response": {
        "list": [
            {
                "prepaid_account_check_man": "",
                "prepaid_account_courier_key": "jd",
                "prepaid_account_courier_name": "京东快递",
                "prepaid_account_id": 19,
                "prepaid_account_is_default": true,
                "prepaid_account_partner_code": "",
                "prepaid_account_partner_id": "020K3075414",
                "prepaid_account_partner_name": "",
                "prepaid_account_partner_net": ""
            },
            {
                "prepaid_account_check_man": "",
                "prepaid_account_courier_key": "shunfeng",
                "prepaid_account_courier_name": "顺丰（丰密面单）",
                "prepaid_account_id": 139,
                "prepaid_account_is_default": false,
                "prepaid_account_partner_code": "qingqiang test",
                "prepaid_account_partner_id": "qingqiang test",
                "prepaid_account_partner_key": "***********est",
                "prepaid_account_partner_name": "",
                "prepaid_account_partner_net": "",
                "prepaid_account_partner_secret": "***********est"
            },
            {
                "prepaid_account_check_man": "",
                "prepaid_account_courier_key": "shunfengkuaiyun",
                "prepaid_account_courier_name": "顺丰快运",
                "prepaid_account_id": 136,
                "prepaid_account_is_default": false,
                "prepaid_account_partner_code": "",
                "prepaid_account_partner_id": "ajdfkajskdfjsa",
                "prepaid_account_partner_name": "",
                "prepaid_account_partner_net": ""
            },
            {
                "prepaid_account_check_man": "",
                "prepaid_account_courier_key": "huitongkuaidi",
                "prepaid_account_courier_name": "百世快递",
                "prepaid_account_id": 135,
                "prepaid_account_is_default": false,
                "prepaid_account_partner_code": "",
                "prepaid_account_partner_id": "dafdsfs",
                "prepaid_account_partner_key": "***asf",
                "prepaid_account_partner_name": "",
                "prepaid_account_partner_net": ""
            },
            {
                "prepaid_account_check_man": "232323",
                "prepaid_account_courier_key": "yundadiantongda",
                "prepaid_account_courier_name": "韵达点通达",
                "prepaid_account_id": 134,
                "prepaid_account_is_default": false,
                "prepaid_account_partner_code": "",
                "prepaid_account_partner_id": "",
                "prepaid_account_partner_name": "",
                "prepaid_account_partner_net": "2323"
            },
            {
                "prepaid_account_check_man": "",
                "prepaid_account_courier_key": "jtexpress",
                "prepaid_account_courier_name": "极兔速递",
                "prepaid_account_id": 133,
                "prepaid_account_is_default": false,
                "prepaid_account_partner_code": "",
                "prepaid_account_partner_id": "238237823",
                "prepaid_account_partner_key": "*****323",
                "prepaid_account_partner_name": "",
                "prepaid_account_partner_net": ""
            },
            {
                "prepaid_account_check_man": "",
                "prepaid_account_courier_key": "debangkuaidi",
                "prepaid_account_courier_name": "德邦快递",
                "prepaid_account_id": 132,
                "prepaid_account_is_default": false,
                "prepaid_account_partner_code": "",
                "prepaid_account_partner_id": "2344343",
                "prepaid_account_partner_name": "",
                "prepaid_account_partner_net": ""
            },
            {
                "prepaid_account_check_man": "",
                "prepaid_account_courier_key": "debangwuliu",
                "prepaid_account_courier_name": "德邦物流",
                "prepaid_account_id": 131,
                "prepaid_account_is_default": false,
                "prepaid_account_partner_code": "",
                "prepaid_account_partner_id": "1233444",
                "prepaid_account_partner_name": "",
                "prepaid_account_partner_net": ""
            }
        ],
        "more": false,
        "total": 8
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/merchant/get_merchant_prepaid_account_list?access_token=access_token&merchant_id=merchant_id&page_no=1&page_size=10&partner_id=partner_id&sign=sign&timestamp=timestamp")
.asString();
```
