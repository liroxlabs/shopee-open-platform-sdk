# v2.shop.get_profile

method: GET  path: /api/v2/shop/get_profile

## Request Parameters


## Response Parameters

message (string): Messages about the error and it's cause if there're errors. It will be just return the updated information if there's no
request_id (string): The identifier for an API request for error tracking.
response (object): The information about shop logo, shop name, shop description.
  shop_logo (string): The Image URL of the shop logo.
  description (string): The content of the shop description.
  shop_name (string): The content of the shop name.
  invoice_issuer (string): <p>The invoice issuer information for the shop. It could be "Shopee" or "Other" as the invoice issuer. This is for BR CN
error (string): The error key if there's error.

## Response Sample

```json
{
    "message":"",
    "request_id":"142b43ff8d9b7799a4fbcca440104167",
    "response":{
        "shop_logo":"https://cf.shopee.sg/file/4d4f2e34c6d27cd3838a49a575f251bf",
        "description":"不错的shop，物美价廉",
        "shop_name":"OpenAPIChange"
    },
    "error":""
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/shop/get_profile?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
