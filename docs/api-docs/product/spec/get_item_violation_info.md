# v2.product.get_item_violation_info

method: GET  path: /api/v2/product/get_item_violation_info

## Request Parameters

- item_id_list (int[]) REQUIRED
  sample: [34001,34002]
  desc: <p>item_id list; limit [0,50]</p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
warning (string): <p>Indicate waring details if hit waring. Empty if no waring happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): 
  item_list (object[]): 
    item_id (int): <p>Shopee's unique identifier for an item.<br /></p>
    item_name (string): <p>Name of the item.<br /></p>
    item_status (string): <p>Enumerated type that defines the current status of the item. Applicable values: NORMAL, BANNED, UNLIST, SELLER_DELETE
    deboost (boolean): <p>If deboost is true, means that the item's search ranking is lowered.<br /></p>
    item_status_details (object[]): 
      violation_type (string): <p>Violation types defined by Shopee.&nbsp;Applicable values:&nbsp;</p><p>Prohibited Listing</p><p>Counterfeit and IP In
      violation_reason (string): <p>The reason for violation.<br /></p>
      suggestion (string): <p>Shopee provides you with suggestions for modifying items.<br /></p>
      fix_deadline_time (timestamp): <p>Action required deadline. Empty if no deadline.<br /></p>
      update_time (timestamp): <p>Latest update time.<br /></p>
    deboost_details (object[]): 
      violation_type (string): <p>Violation types defined by Shopee.&nbsp;Applicable values:&nbsp;</p><p>Prohibited Listing</p><p>Counterfeit and IP In
      violation_reason (string): <p>The reason for violation.<br /></p>
      suggestion (string): <p>Shopee provides you with suggestions for modifying items.<br /></p>
      suggested_category (object[]): 
        category_id (int): <p>ID for Shopee suggested category.</p>
        category_name (string): <p>Default name for Shopee suggested category.<br /></p>
      fix_deadline_time (timestamp): <p>Action required deadline. Empty if no deadline.</p>
      update_time (timestamp): <p>Latest update time.<br /></p>
    fail_error (string): <p>Indicate error type if one element hit error.<br /></p>
    fail_message (string): <p>Indicate error details if one element hit error.<br /></p>

## Response Sample

```json
{
    "message": null,
    "request_id": "3cc224310e5b57eeb70a9b202ba5d341",
    "response":{
        "item_list":[
            {
                "item_id": 800903588,
                "item_name":"testing product",
                "item_status":"BANNED",
                "deboost":true,
                "item_status_details":[
                    {
                        "violation_type":"Prohibited Listing",
                        "violation_reason":"License Reason",
                        "suggestion":"Upload license",
                        "update_time": 1705054788,
                        "fix_deadline_time": 1705227588
                    }
                ],
                "deboost_details":[
                    {
                        "violation_type":"Prohibited Listing",
                        "violation_reason":"Wrong Category",
                        "suggestion":"The item is in wrong category, please update to the suggested_category",
                        "suggested_category":[
                            {
                                "category_id":100005,
                                "category_name":"Health"
                            },
                            {
                                "category_id":107478,
                                "category_name":"Personal Care"
                            }
                        ],
                        "update_time": 1704943027,
                        "fix_deadline_time": 1705202227,
                    }
                ]
            }
        ]
    }
}
```
