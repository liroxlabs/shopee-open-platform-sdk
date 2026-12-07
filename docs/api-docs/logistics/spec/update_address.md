# v2.logistics.update_address

method: POST  path: /api/v2/logistics/update_address

## Request Parameters

- address_id (int64) REQUIRED
  sample: 123456
  desc: <p>Unique identifier for the address. You can get the address_id via v2.logistics.get_address_list.</p>
- region (string) REQUIRED
  sample: Brazil
  desc: <p>The region of the address.</p><p><br /></p><p>Note: Do not allow to update the region of the address.</p>
- state (string) REQUIRED
  sample: SP
  desc: <p>The state of the address.</p>
- city (string) REQUIRED
  sample: São Paulo
  desc: <p>The city of the address.</p>
- district (string) REQUIRED
  sample: Pinheiros
  desc: <p>The district of the address.</p>
- town (string) REQUIRED
  sample: Rua dos Pinheiros
  desc: <p>The town of the address.</p>
- address (string) REQUIRED
  sample: 123 Rua dos Pinheiros Apt 45
  desc: <p>The detailed address description of the address.</p>
- zipcode (string) REQUIRED
  sample: 05422-001
  desc: <p>The zipcode of the address.</p>
- name (string) REQUIRED
  sample: Carlos Silva
  desc: <p>Recipient’s name at this address.</p>
- phone (string) REQUIRED
  sample: +55-11-91234-5678
  desc: <p>Contact phone number for the recipient.</p>
- geo_info (string) REQUIRED
  desc: <p>Geolocation information for the address.&nbsp;</p><p><br /></p><p>Type: JSON string</p><p><br /></p><p>Note:&nbsp;</p><p>1) To clear existing geo i

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f344620c52040a7b9217596101:010001e23e83a8eb:000000ca8d26008c"
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.post("https://partner.shopeemobile.com/api/v2/logistics/update_address?access_token=access_token&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.header("Content-Type","application/json")
.body("{
   \"address\": \"123 Rua dos Pinheiros Apt 45\",
   \"address_id\": 123456,
   \"city\": \"São Paulo\",
   \"district\": \"Pinheiros\",
   \"geo_info\": \"-\",
   \"name\": \"Carlos Silva\",
   \"phone\": \"+55-11-91234-5678\",
   \"region\": \"Brazil\",
   \"state\": \"SP\",
   \"town\": \"Rua dos Pinheiros\",
   \"zipcode\": \"05422-001\"
}")
.asString();
```
