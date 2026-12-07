# v2.ads.get_product_recommended_roi_target

method: GET  path: /api/v2/ads/get_product_recommended_roi_target

## Request Parameters

- reference_id (string) REQUIRED
  sample: asdf-1234-qwerty
  desc: <p>A random string used to prevent duplicate ads. If an ads is created successfully, subsequent requests using the same reference id will fail - in th
- item_id (int32) REQUIRED
  sample: 112233
  desc: <p>Unique identifier for a product.</p>

## Response Parameters

error (string): <p>Error code, empty when no error returned</p>
message (string): <p>Error description.</p>
warning (string): <p>This field is set if some data cannot respond normally.</p>
request_id (string): <p>Unique identifier for each request.&nbsp;</p>
response (object): <p>Response body.</p>
  lower_bound (object): <pre><span style="font-family:Roboto, &quot;Helvetica Neue&quot;, Helvetica, &quot;Droid Sans&quot;, Arial, sans-serif;"
    value (float): <p>The ROI target value.</p>
    percentile (int32): <p>Competitiveness over similar ads.<br /></p>
  exact (object): <p><span style="font-size:14px;">Mid-level recommendation&nbsp;</span></p><p><span style="font-size:14px;">e.g., value=5
    value (float): <p>The ROI target value.</p>
    percentile (int32): <p>Competitiveness over similar ads.</p>
  upper_bound (object): <p>Higher bound recommendation.</p><p>e.g., value=10.8 and percentile=20 mean that setting an ROI target of 10.8 makes t
    value (float): <p>The ROI target value.</p>
    percentile (int32): <p>Competitiveness over similar ads.</p>

## Response Sample

```json
{
    "error": "",
    "message": "",
    "request_id": "e3e3e7f327774e57cc0b80c5b9288d01",
    "response": {
        "exact": {
            "percentile": 50,
            "value": 8.7
        },
        "lower_bound": {
            "percentile": 80,
            "value": 5.9
        },
        "upper_bound": {
            "percentile": 20,
            "value": 10.6
        }
    },
    "warning": ""
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.test.shopeemobile.com/api/v2/ads/get_product_recommended_roi_target?access_token=access_token&item_id=112233&partner_id=partner_id&reference_id=asdf-1234-qwerty&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
