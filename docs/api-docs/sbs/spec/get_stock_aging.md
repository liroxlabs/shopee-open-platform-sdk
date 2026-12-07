# v2.sbs.get_stock_aging

method: GET  path: /api/v2/sbs/get_stock_aging

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- search_type (int32) REQUIRED
  sample: 2
  desc: <p>1-Product Name；2-SKU ID；3-Variations；4-Item ID<br /></p>
- keyword (string) REQUIRED
  desc: <p>bound with search_type<br /></p>
- whs_ids (string) REQUIRED
  sample: IDL,IDG
  desc: <p>split by comma<br /></p>
- aging_storage_tag (int32) REQUIRED
  sample: 0
  desc: <p>0-false；1-true<br /></p>
- excess_storage_tag (int32) REQUIRED
  sample: 0
  desc: <p>0-false；1-true<br /></p>
- category_id (int64) REQUIRED
  sample: 100002
  desc: <p>L1-level product category ID. You need to call the get_category API to obtain the first-level category_id<br /></p>
- whs_region (string) REQUIRED
  sample: CN
  desc: <p>BR、CN、ID、MY、MX、TH、TW、PH、VN、SG<br /></p><p><b>If do not pass, will get error "block by gateway due to invalid cid"</b></p>

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error.&nbsp;Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): <p>Detail informations you are querying.<br /></p>
  item_list (object[]): <p>Data list of item sku<br /></p>
    warehouse_item_id (string): <p>Warehouse item id; To indicate an unique item in a warehouse<br />one warehouse item id can match with multiple shop_
    item_name (string): <p>item name<br /></p>
    item_image (string): <p>item image<br /></p>
    sku_list (object[]): <p>Data list of mtsku<br /></p>
      mtsku_id (string): <p>mtsku id<br /></p>
      model_id (string): <p>Warehouse model SKU ID</p><p>For CB global items, this is equal to the global model_id.</p><p>For local items, it dif
      fulfill_mapping_mode (int32): <p>0-Null；1-Bundle SKU；2-Parent SKU<br /></p>
      model_name (string): <p>model name<br /></p>
      barcode (string): 
      whs_list (object[]): <p>Info of whs<br /></p>
        whs_id (string): <p>Whs id<br /></p>
        qty_of_stock_age_one (int64): <p>0-30Days<br /></p>
        qty_of_stock_age_two (int64): <p>31-60Days<br /></p>
        qty_of_stock_age_three (int64): <p>61-90Days<br /></p>
        qty_of_stock_age_four (int64): <p>91-120Days<br /></p>
        qty_of_stock_age_five (int64): <p>121-180Days<br /></p>
        qty_of_stock_age_six (int64): <p>&gt;180Days<br /></p>
        excess_stock (int64): <p>expired stock<br /></p>
        aging_storage_tag (int32): 
      shop_sku_list (object[]): 
        shop_sku_id (string): <p>shop level sku_id<br /><br />shop_sku_id="item_id" _ "model_id"<br /></p>
        shop_item_id (string): <p>shop_item_id="item_id" in Product Module<br /></p><p><br /></p><p>For Global Item,&nbsp;warehouse_item_id=Global Item
        shop_model_id (string): <p>shop_model_id= item level model_id<br /><br />For Global Item,&nbsp;warehouse_item_id=Global Item id<br />For Local I

## Response Sample

```json
{
	"error": "-",
	"message": "-",
	"request_id": "-",
	"response": {
		"item_list": [
			{
				"item_id": "900626943",
				"item_name": "跨境商品测试00002 - 1666171546",
				"item_image": "http://mms.img.susercontent.com/08b3fc410c8eaa7e3f52b06b486a8658",
				"sku_list": [
					{
						"mtsku_id": "900626943_15359982",
						"model_id": "15359982",
						"fulfill_mapping_mode": 1,
						"model_name": "Orange,Large",
						"barcode": "1231",
						"whs_list": [
							{
								"whs_id": "CNN",
								"qty_of_stock_age_one": 0,
								"qty_of_stock_age_two": 0,
								"qty_of_stock_age_three": 0,
								"qty_of_stock_age_four": 0,
								"qty_of_stock_age_five": 0,
								"qty_of_stock_age_six": 0,
								"excess_stock": 0,
								"aging_storage_tag": 0
							}
						]
					}
				]
			}
		]
	}
}
```
