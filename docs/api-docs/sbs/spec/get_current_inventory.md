# v2.sbs.get_current_inventory

method: GET  path: /api/v2/sbs/get_current_inventory

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- search_type (int32) REQUIRED
  sample: 2
  desc: <p>0-All data；1-Product Name；2-SKU ID；3-Variations；4-Item ID</p>
- keyword (string) REQUIRED
  desc: <p>Bind Value and Search_type</p>
- whs_ids (string) REQUIRED
  sample: IDL,IDG
  desc: <p>Whs ID list, comma-separated</p>
- not_moving_tag (int32) REQUIRED
  sample: 0
  desc: <p>Blank-All；0-No；1-Yes</p>
- inbound_pending_approval (int64) REQUIRED
  sample: 0
  desc: <p>Blank-All；0-No；1-Yes</p>
- products_with_inventory (int32) REQUIRED
  sample: 0
  desc: <p>Blank-All；0-No；1-Yes</p>
- category_id (int64) REQUIRED
  sample: 100002
  desc: <p>Category id. Here you need to call the&nbsp;get_category&nbsp;API to retrieve the first-tier category_id.<br /></p>
- stock_levels (string) REQUIRED
  sample: 1,2
  desc: <p>1-Low Stock &amp; No Sellable stock; 2-Low Stock &amp; To replenish; 3-Low Stock &amp; Replenished; 4-Excess<br /></p>
- whs_region (string) REQUIRED
  sample: CN
  desc: <p>The warehouse region you want to query, can only query one region in a request<br />Optional value: BR、CN、ID、MY、MX、TH、TW、PH、VN、SG<br /><br /><b>If 

## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.</p>
message (string): <p>Indicate error details if hit error.&nbsp;Empty if no error happened.<br /></p>
response (object): <p>Detail informations you are querying.<br /></p>
  item_list (object[]): <p>Data list of item sku</p>
    warehouse_item_id (string): <p>Warehouse item id; To indicate an unique item in a warehouse<br /><br />one warehouse item id can match with multiple
    item_name (string): <p>item name</p>
    item_image (string): <p>item image</p>
    sku_list (object[]): <p>Data list of mtsku</p>
      mtsku_id (string): <p>mtsku id</p>
      model_id (string): <p>Warehouse model SKU ID</p><p>For CB global items, this is equal to the global model_id.</p><p>      </p><p>For local 
      fulfill_mapping_mode (int32): <p>0-Null；1-Bundle SKU；2-Parent SKU</p>
      model_name (string): <p>model name</p>
      not_moving_tag (int32): 
      whs_list (object[]): <p>Info of whs</p>
        whs_id (string): <p>&nbsp;Warehouse ID</p>
        stock_level (int32): <p>-1-No need to calculate stock level；0-None；1-Low Stock &amp; No Sellable stock; 2-Low Stock &amp; To replenish; 3-Low
        ir_approval_qty (int64): <p>IR approval but no ASN generated will be included</p>
        in_transit_pending_putaway_qty (int64): <p>ASN in-transit，ASN pending putaway, Move transfer in transit and Move transfer pending putaway will be included</p>
        sellable_qty (int64): <p>Stocks that are available for sale. This includes warehouse sellable stock, move transfer &amp; rack transfer reserve
        reserved_qty (int64): <p>Stocks reserved by buyer order, RTS. And also includes rack transfer reserved stock that are not available for sale<b
        unsellable_qty (int64): <p>Stocks in the warehouse that are not available for sale. This includes damaged stocks, isolated stock due to expired/
        excess_stock (int64): <p>Number of units that are above 6 days of sales coverage Days.</p>
        coverage_days (float): <p>Days that the current sellable and pending inbound inventory are expected to last based on current selling speed.<br 
        in_whs_coverage_days (float): <p>Days that the current sellable inventory are expected to last based on current selling speed.<br /></p>
        selling_speed (float): <p>Average daily sold quantity</p>
        last_7_sold (int64): <p>Sales qty last 7 days</p>
        last_15_sold (int64): <p>Sales qty last 15 days<br /></p>
        last_30_sold (int64): <p>Sales qty last 30 days<br /></p>
        last_60_sold (int64): <p>Sales qty last 60 days<br /></p>
        last_90_sold (int64): <p>Sales qty last 90 days<br /></p>
      shop_sku_list (object[]): 
        shop_sku_id (string): <p>shop level sku_id<br /><br />shop_sku_id="item_id" _ "model_id"</p>
        shop_item_id (string): <p>shop_item_id="item_id" in Product Module<br /><br />For Global Item,&nbsp;warehouse_item_id=Global Item id<br />For L
        shop_model_id (string): <p>&nbsp;shop_model_id= item level model_id<br /><br />For Global Item,&nbsp;warehouse_item_id=Global Item id<br />For L

## Response Sample

```json
{
	"request_id": "123456abc",
	"error": "-",
	"message": "-",
	"response": {
		"cursor": "eyJDdXJyZW50UGFnZU5vIjoxLCJMZWZ0U29ydFZhbHVlcyI6WyI5MDA2MjU0MzgiXSwiUmlnaHRTb3J0VmFsdWVzIjpbIjkwMDYyNjk0NCJdfQ==",
		"item_list": [
			{
				"item_id": "900625438",
				"item_name": "跨境商品测试00002 - 1666171590",
				"item_image": "http://img.ws.mms.shopee.sg/08b3fc410c8eaa7e3f52b06b486a8658",
				"sku_list": [
					{
						"mtsku_id": "900625438_10010402373",
						"model_id": "10010402373",
						"fulfill_mapping_mode": 1,
						"model_name": "Yellow,Middle",
						"not_moving_tag": 0,
						"whs_list": [
							{
								"whs_id": "CNN",
								"stock_level": -1,
								"ir_approval_qty": 0,
								"in_transit_pending_putaway_qty": 0,
								"sellable_qty": 47,
								"reserved_qty": 3,
								"unsellable_qty": 0,
								"excess_stock": 0,
								"coverage_days": 0.1,
								"in_whs_coverage_days": 0.1,
								"selling_speed": 0.2,
								"last_7_sold": 0,
								"last_15_sold": 0,
								"last_30_sold": 0,
								"last_60_sold": 0,
								"last_90_sold": 0
							}
						]
					}
				]
			}
		]
	}
}
```
