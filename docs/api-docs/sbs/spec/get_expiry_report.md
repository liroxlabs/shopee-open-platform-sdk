# v2.sbs.get_expiry_report

method: GET  path: /api/v2/sbs/get_expiry_report

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- whs_ids (string) REQUIRED
  sample: IDL,IDG
- expiry_status (string) REQUIRED
  sample: 2,4
  desc: <p>0-Expired，2-Expiring，4-expiry_blocked，5-damaged，6-normal。Multiple selections allowed, separated by commas.<br /></p>
- category_id_l1 (int64) REQUIRED
  sample: 100002
  desc: <p>Only <b>Level 1 Category</b> can be filtered</p>
- sku_id (string) REQUIRED
  sample: 801866836_10006075010
- item_id (string) REQUIRED
  sample: 801866836
- variation (string) REQUIRED
- item_name (string) REQUIRED
- whs_region (string) REQUIRED
  sample: CN
  desc: <p>Num value: BR、CN、ID、MY、MX、TH、TW、PH、VN、SG<br /><br /></p><p><b>If do not pass, will get error "block by gateway due to invalid cid"</b></p>

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error.&nbsp;Empty if no error happened.<br /></p>
response (object): <p>Detail informations you are querying.<br /></p>
  item_list (object[]): 
    warehouse_item_id (string): <p>Warehouse item id; To indicate an unique item in a warehouse<br />one warehouse item id can match with multiple shop_
    item_name (string): 
    item_image (string): 
    sku_list (object[]): 
      mtsku_id (string): <p>Unique ID for a warehouse SKU<br />"warehouse_item_id"_"warehouse_model_id"</p>
      model_id (string): <p>Warehouse model SKU ID</p><p>For CB global items, this is equal to the global model_id.</p><p><br /></p><p>For local 
      fulfill_mapping_mode (int32): <p>0-Null；1-Bundle SKU；2-Parent SKU<br /></p>
      variation (string): 
      shop_sku_list (object[]): 
        shop_sku_id (string): <p>shop level sku_id<br /><br />shop_sku_id="item_id" _ "model_id"</p>
        shop_item_id (string): <p>shop_item_id="item_id" in Product Module<br /><br />For Global Item,&nbsp;warehouse_item_id=Global Item id<br />For L
        shop_model_id (string): <p>shop_model_id= item level model_id<br /><br />For Global Item,&nbsp;warehouse_item_id=Global Item id<br />For Local I
      whs_list (object[]): 
        whs_id (string): <p>warehouse ID</p>
        expiring_qty (int64): <p>Stocks that are expiring soon and should be sold as soon as possible.<br /></p>
        expired_qty (int64): <p>Stock past expiry date.<br /></p>
        expiry_blocked_qty (int64): <p>Stocks that are too near to expiry and cannot be sold any more.<br /></p>
        damaged_qty (int64): <p>Stock in damaged condition and cannot be sold.<br /></p>
        normal_qty (int64): <p>Stocks that are normal.<br /></p>
        total_qty (int64): <p>Total stocks on hand.<br /></p>

## Response Sample

```json
{
	"request_id": "-",
	"error": "-",
	"message": "-",
	"response": {
		"item_list": [
			{
				"item_id": "900625438",
				"item_name": "跨境商品测试00002 - 1666171590",
				"item_image": "http://mms.img.susercontent.com/08b3fc410c8eaa7e3f52b06b486a8658",
				"sku_list": [
					{
						"mtsku_id": "900625438_10010402373",
						"model_id": "10010402373",
						"fulfill_mapping_mode": 1,
						"variation": "Yellow,Middle",
						"whs_list": [
							{
								"whs_id": "CNN",
								"expiring_qty": 0,
								"expired_qty": 0,
								"expiry_blocked_qty": 0,
								"damaged_qty": 0,
								"normal_qty": 10,
								"total_qty": 10
							}
						]
					}
				]
			}
		]
	}
}
```
