# v2.public.get_access_token

method: POST  path: /api/v2/auth/token/get

## Request Parameters

- code (string) REQUIRED
  sample: 5a5477794a55537954697169514f4653
  desc: The code in redirect url after the authorization. Valid for one-time use, expires in 10 minutes
- partner_id (int64) REQUIRED
  sample: 1001141
  desc: Partner ID is assigned upon registration is successful. Required for all requests.
- shop_id (int64) REQUIRED
  desc: <p>Shopee's unique identifier for a shop.&nbsp;</p>
- main_account_id (int64) REQUIRED
  desc: <p>The main_account_id of the seller that authorized the developer.</p>

## Response Parameters

error (string): <p>Error codes for API requests; always returned.When the API call is successful, the error code returned is empty.<br /
message (string): <p>Always returned. Provides detailed error information.<br /></p>
request_id (string): <p>ID of API requests; always returned. Used to diagnose problems.<br /></p>
shop_id_list (int64[]): <p>Returned all shop_ids authorized this time.</p>
merchant_id_list (int64[]): <p>Returned all merchant_ids authorized this time.</p>
supplier_id_list (int64[]): <p>Returned all supplier_ids authorized this time.</p>
user_id_list (int64[]): <p>Returned all user_ids authorized this time.</p>
principal_id_list (int64[]): <p>If the authorized role is principal administrator, return all principal_id under this authorization.</p>
access_token (string): <p>Returned when the API call is successful. A dynamic token that can be used multiple times and expires after 4 hours.<
refresh_token (string): <p>Returned when the API call is successful. Use refresh_token to get a new access_token. Valid for each shop_id, mercha
expire_in (timestamp): <p>Returned when the API call is successful. The validity period of the access_token, in seconds.<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": ""
    "request_id": "f2a678875e669fdbdb4cbc6a9a18b895",
    "shop_id_list": [368765100, 368765098, 368765097],
    "access_token": "6b5a46716e474d6f6e59777659459849",
    "refresh_token": "4c7259534969484e71734d695a6e0d55",
    "expire_in": 1767001812
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/auth/token/get?partner_id=partner_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"code\": \"5a5477794a55537954697169514f4653\",
   \"partner_id\": 1001141
}")
.asString();
```
