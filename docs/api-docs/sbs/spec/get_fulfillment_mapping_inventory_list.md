# v2.sbs.get_fulfillment_mapping_inventory_list

method: GET  path: /api/v2/sbs/get_fulfillment_mapping_inventory_list

## Request Parameters

- mtsku_ids (string) REQUIRED
  sample: 58165469687_282851615193,58165469687_282851615192
  desc: <p>The MTSKU ID of either a Bundle SKU or a Parent SKU in a fulfillment mapping relationship.</p><p>Up to 100 comma-separated MTSKU IDs can be queried
- page_size (int64) REQUIRED
  sample: 2
  desc: <p>The number of records returned by each query.&nbsp;You can fill in value from&nbsp;[1-100].If not filled in, the default value is 100.</p>
- next_cursor (string) REQUIRED
  sample: eyJzb3J0X3ZhbHVlcyI6WyI1ODE2NTQ2OTY4N18yODI4NTE2MTUxOTNfTVlTIl19
  desc: <p>The cursor for the next page query.&nbsp;The next_cursor will be returned from the response. If this field is not provided, the query starts from t

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.</p>
warning (string): <p>Indicate warning details if hit waring. Empty if no waring happened.</p>
request_id (string): <p>The identifier for an API request for error tracking.</p>
response (object): 
  list (object[]): 
    bundle_mtsku_id (string): <p>Bundle SKU.</p>
    mapping_type (int64): <p>Fulfillment mapping&nbsp;type. (Enum:1-group; 2-lucky bag; 3-mapping list).</p>
    whs_id (string): <p>Shopee warehouse id.</p>
    stock_context (object): <p>Stock detail.</p>
      physical_sellable_stock (int64): <p>The physical sellable stock for bundle MTSKU without any mapping convert stock.</p>
      mapping_sellable_stock (int64): <p>The calculated mapping sellable stock that convert from Parent MTSKUs.</p>
      parent_mtsku_list (object[]): 
        parent_mtsku_id (string): <p>The MTSKU ID of a Parent SKU involved in the fulfillment mapping relationship.</p>
        parent_mtsku_stock (int64): <p>Physical sellable stock of the parent MTSKU in the specified warehouse. It is the original quantity, not multiplied b
    mapping_formula (string): <p>The fulfillment mapping formula of the Bundle MTSKU. It describes the Parent MTSKU composition or alternative mapping
  total (int64): <p>The amount of data that meets the query conditions.</p>
  next_cursor (string): <p>If the returned value is a non-empty string, it indicates that there is more data available. Include this returned va

## Response Sample

```json
{
    "request_id": "d3756fbb-29f0-4fe7-aa1e-0e019f552e59",
    "error": "",
    "message": "",
    "warning": "",
    "response": {
        "list": [
            {
                "bundle_mtsku_id": "58165469687_282851615192",
                "mapping_type": 3,
                "mapping_formula": "[1 * 26050058034_240828857424, 1 * 58165469687_282851615192]",
                "whs_id": "MYS",
                "stock_context": {
                    "physical_sellable_stock": 0,
                    "parent_mtsku_list": [
                        {
                            "parent_mtsku_id": "26050058034_240828857424",
                            "parent_mtsku_stock": 0
                        },
                        {
                            "parent_mtsku_id": "58165469687_282851615192",
                            "parent_mtsku_stock": 0
                        }
                    ],
                    "mapping_sellable_stock": 0
                }
            }
        ],
        "total": 2,
        "next_cursor": ""
    }
}
```

## Request Sample (Java)

```java
Unirest.setTimeouts(0, 0);
HttpResponse<String> response = Unirest.get("https://partner.shopeemobile.com/api/v2/sbs/get_fulfillment_mapping_inventory_list?access_token=access_token&mtsku_ids=58165469687_282851615193%2C58165469687_282851615192&next_cursor=eyJzb3J0X3ZhbHVlcyI6WyI1ODE2NTQ2OTY4N18yODI4NTE2MTUxOTNfTVlTIl19&page_size=2&partner_id=partner_id&shop_id=shop_id&sign=sign&timestamp=timestamp")
.asString();
```
