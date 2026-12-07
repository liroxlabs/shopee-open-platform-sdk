# v2.first_mile.get_unbind_order_list

method: GET  path: /api/v2/first_mile/get_unbind_order_list

## Request Parameters

- cursor (string) REQUIRED
  sample: ""
  desc: Specifies the starting entry of data to return in the current call. Default is "". If data is more than one page, the offset can be some entry to star
- page_size (int32) REQUIRED
  sample: 10
  desc: Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., per
- response_optional_fields (string) REQUIRED
  sample: logistics_status,package_number
  desc: <p>Indicate response fields you want to get. Please select from the below response parameters. If you input an object field, all the params under it w

## Response Parameters

request_id (string): The identifier for an API request for error tracking.
error (string): Indicate error type if hit error. Empty if no error happened.
message (string): Indicate error details if hit error. Empty if no error happened.
response (object): Detail informations you are querying.
  more (boolean): This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to chec
  order_list (object[]): The result list of order you querying.
    order_sn (string): Shopee's unique identifier for an order.
    package_number (string): Shopee's unique identifier for the package under an order.
    logistics_status (string): The Shopee logistics status for the order. Applicable values: See Data Definition- LogisticsStatus.
  next_cursor (string): If more is true, you should pass the next_cursor in the next request as cursor. The value of next_cursor will be empty s

## Response Sample

```json
{
    "request_id": "YsmmEesFTPEUfSVeqvVmwOrplMpgulHB",
    "error": "",
    "message": "",
    "response": {
        "order_list": [
            {
                "order_sn": "201224EM1FMFG1",
                "package_number": "91238191238123",
                "logistics_status": "LOGISTICS_PICKUP_DONE"
            }
        ],
        "more": false,
        "next_cursor": ""
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/first_mile/get_unbind_order_list?access_token=access_token&cursor=%22%22&page_size=10&partner_id=partner_id&response_optional_fields=logistics_status%2Cpackage_number&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
