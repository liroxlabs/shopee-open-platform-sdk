# v2.product.get_all_vehicle_list

method: GET  path: /api/v2/product/get_all_vehicle_list

## Request Parameters

- page_size (int64) REQUIRED
  sample: 10
  desc: <p>The size of one page. Max=100</p>
- offset (int64) REQUIRED
  sample: 0
  desc: <p>Specifies the starting entry of data to return in the current call. Default is 0, if data is more than one page, the offset can be some entry to st
- language (string) REQUIRED
  sample: pt-br
  desc: <p>If language is not uploaded, the default language=en, the following are the languages supported by different markets SG: en ; MY: en / ms-my / zh-h

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking<br /></p>
response (object): 
  vehicle_list (object[]): 
    brand_id (int64): <p>ID of the brand.<br /></p>
    brand_name (string): <p>Name of the brand.</p>
    model_id (int64): <p>ID of the model.<br /></p>
    model_name (string): <p>Name of the model.</p>
    year_id (int64): <p>ID of the year.<br /></p>
    year_name (string): <p>Name of the year.<br /></p>
    version_id (int64): <p>ID of the version.<br /></p>
    version_name (string): <p>Name of the version.<br /></p>
  has_next_page (boolean): <p>This is to indicate whether the item list is more than one page. If this value is true, you may want to continue to c
  next_offset (int64): <p>If has_next_page is true, this value need set to next request offset<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "27c00663928149802cc4f6180ae55a41",
    "response": {
        "vehicle_list": [
            {
                "brand_id": 1234,
                "brand_name": "Toyota",
                "model_id": 2345,
                "model_name": "Etios",
                "year_id": 3456,
                "year_name": "2023",
                "version_id": 4567,
                "version_name": "1.0"
            }
        ],
        "has_next_page": true,
        "next_offset": 1
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_all_vehicle_list?access_token=access_token&language=pt-br&offset=0&page_size=10&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
