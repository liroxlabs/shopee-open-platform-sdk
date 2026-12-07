# v2.product.get_aitem_by_pitem_id

method: GET  path: /api/v2/product/get_aitem_by_pitem_id

## Request Parameters

- pitem_id (int64) REQUIRED
  sample: 843997615
  desc: <p>ID of item under SIP Primary Shop.</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  aitem_list (object[]): 
    ashop_id (int64): <p>ID of SIP Affiliate Shop.</p>
    ashop_region (string): <p>Region of SIP Affiliate Shop.</p>
    aitem_id (int64): <p>ID of item under SIP Affiliate Shop corresponding to the P Item.</p>
    model_mapping_list (object[]): <p>If the P Item does not have model, then the model_mapping_list will not be returned.</p>
      pmodel_id (int64): <p>ID of model for the P Item.</p>
      amodel_id (int64): <p>ID of model for the A Item.<br /></p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "317a860d2520b24b2698b922b3bbe600",
    "response": {
        "aitem_list": [
            {
                "aitem_id": 843997618,
                "ashop_id": 223009454,
                "ashop_region": "SG",
                "model_mapping_list": [
                    {
                        "amodel_id": 11055093,
                        "pmodel_id": 11055090
                    }
                ]
            },
            {
                "aitem_id": 843997617,
                "ashop_id": 223409366,
                "ashop_region": "PH",
                "model_mapping_list": [
                    {
                        "amodel_id": 11055092,
                        "pmodel_id": 11055090
                    }
                ]
            }
        ]
    },
    "warning": ""
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/product/get_aitem_by_pitem_id?access_token=access_token&partner_id=partner_id&pitem_id=843997615&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
