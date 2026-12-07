# v2.product.get_vehicle_list_by_compatibility_detail

method: GET  path: /api/v2/product/get_vehicle_list_by_compatibility_detail

## Request Parameters

- compatibility_details (string) REQUIRED
  sample: Brand
  desc: <p>To inform compatibility list, can be equal to Brand, Model, Year, or Version.<br /></p><p><br /></p><p>Pass the&nbsp;<b>compatibility_details="Bran
- brand_id (int64) REQUIRED
  sample: 1234
  desc: <p>ID of the brand.<br /></p>
- model_id (int64) REQUIRED
  sample: 2345
  desc: <p>ID of the model.<br /></p>
- year_id (int64) REQUIRED
  sample: 3456
  desc: <p>ID of the year.<br /></p>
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
    brand_name (string): <p>Name of the brand.<br /></p>
    model_id (int64): <p>ID of the model.<br /></p>
    model_name (string): <p>Name of the model.<br /></p>
    year_id (int64): <p>ID of the year.<br /></p>
    year_name (string): <p>Name of the year.<br /></p>
    version_id (int64): <p>ID of the version.<br /></p>
    version_name (string): <p>Name of the version.<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "warning": "",
    "request_id": "7f7771c7b35d69d46886ac8b83f69341",
    "response": {
        "vehicle_list": [
            {
                "brand_id": 1234,
                "brand_name": "Toyota"
            },
            {
                "brand_id": 13524,
                "brand_name": "Renault"
            },
            {
                "brand_id": 14235,
                "brand_name": "Chevrolet"
            }
        ]
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_vehicle_list_by_compatibility_detail?access_token=access_token&brand_id=1234&compatibility_details=Brand&language=pt-br&model_id=2345&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp&year_id=3456")
.asString();
```
