# v2.sbs.get_stock_movement

method: GET  path: /api/v2/sbs/get_stock_movement

## Request Parameters

- page_no (int32) REQUIRED
  sample: 1
  desc: <p>Specifies the page number of data to return in the current call. Starting from 1. if data is more than one page, the page_no can be some entry to s
- page_size (int32) REQUIRED
  sample: 10
  desc: <p>Each result set is returned as a page of entries. Use the "page_size" filters to control the maximum number of entries to retrieve per page (i.e., 
- start_time (string) REQUIRED
  sample: 2025-02-01
  desc: <p>Start date in YYYY-MM-DD format. Only data within the past 1 year can be queried, and the time range must not exceed 90 days.<br /></p>
- end_time (string) REQUIRED
  sample: 2025-02-24
  desc: <p>End date in YYYY-MM-DD format. Only data within the past 1 year can be queried, and the time range must not exceed 90 days.<br /></p>
- whs_ids (string) REQUIRED
  sample: IDL,IDG
  desc: <p>Multiple warehouse_id values should be separated by commas.<br /></p>
- category_id_l1 (int64) REQUIRED
  sample: 100002
  desc: <p>L1-level category_id. You need to call the get_category API to retrieve the first-level category_id.<br /></p>
- sku_id (string) REQUIRED
  sample: 900626944_15359986
- item_id (string) REQUIRED
  sample: 900626944
- item_name (string) REQUIRED
  desc: <p>Product Name Filter<br /></p>
- variation (string) REQUIRED
- whs_region (string) REQUIRED
  sample: CN
  desc: <p>Warehouse Region. Enum values: BR, CN, ID, MY, MX, TH, TW, PH, VN, SG<br /></p><p><b>If do not pass, will get error "block by gateway due to invali

## Response Parameters

error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error.&nbsp;Empty if no error happened.<br /></p>
request_id (string): <p>The identifier for an API request for error tracking.<br /></p>
response (object): <p>Detail informations you are querying.<br /></p>
  total (int32): 
  start_time (string): 
  end_time (string): 
  query_end_time (string): 
  item_list (object[]): <p>Data list of item sku<br /></p>
    warehouse_item_id (string): <p>Warehouse item id; To indicate an unique item in a warehouse<br /><br />one warehouse item id can match with multiple
    item_name (string): <p>item name<br /></p>
    item_image (string): <p>item image<br /></p>
    sku_list (object[]): <p>Data list of mtsku<br /></p>
      mtsku_id (string): <p>mtsku id<br /></p>
      model_id (string): <p>model sku id<br /></p>
      variation (string): 
      fulfill_mapping_mode (int32): <p>0-Null；1-Bundle SKU；2-Parent SKU<br /></p>
      barcode (string): 
      whs_list (object[]): <p>Info of whs<br /></p>
        whs_id (string): <p>Whs id<br /></p>
        start_on_hand_total (int64): <p>Total warehouse inventory at the start time<br /></p>
        inbound_total (int64): <p>Inbound quantity to the warehouse during the selected time period.<br /></p>
        outbound_total (int64): <p>Outbound quantity from the warehouse during the selected time period<br /></p>
        adjust_total (int64): <p>Inventory adjustment quantity in the warehouse during the selected time period<br /></p>
        end_on_hand_total (int64): <p>Total warehouse inventory at the end time.<br /></p>
      start_qty (object): <p>Inventory information at the start time.<br /></p>
        start_on_hand_total (int64): <p>sku number at the start time<br /></p>
        start_sellable (int64): <p>Number of sellable SKUs at the start time<br /></p>
        start_reserved (int64): <p>Number of reserved SKUs at the start time.<br /></p>
        start_unsellable (int64): 
      end_qty (object): 
        end_on_hand_total (int64): <p>Total inventory at the end time.<br /></p>
        end_sellable (int64): 
        end_reserved (int64): 
        end_unsellable (int64): 
      inbound_qty (object): <p>Inbound information during the selected time period<br /></p>
        inbound_total (int64): <p>Total inbound quantity during the selected time period<br /></p>
        inbound_my (int64): <p>Total merchant procurement quantity during the selected time period.<br /></p>
        inbound_returned (int64): <p>Total number of SKUs returned by buyers and received into the warehouse during the selected time period.<br /></p>
      outbound_qty (object): 
        outbound_total (int64): <p>Total outbound quantity during the selected time period.</p>
        outbound_sold (int64): <p>"Total sold quantity during the selected time period."</p>
        outbound_returned (int64): <p>Total merchant return quantity during the selected time period.</p>
        outbound_disposed (int64): <p>Total disposal quantity during the selected time period.</p>
      adjust_qty (object): <p>"SKU change information during the selected time period."</p><p> </p><p><br /></p>
        adjust_total (int64): <p>"Total number of SKU changes during the selected time period."</p>
        adjust_lost_found (int64): <p>"Total quantity of lost or recovered items during the selected time period."</p>
        adjust_trans_whs (int64): <p>Total quantity of transfer orders created by the warehouse during the selected time period<br /></p>
      shop_sku_list (object[]): 
        shop_sku_id (string): <p>shop level sku_id  shop_sku_id="item_id" _ "model_id"</p>
        shop_item_id (string): <p>shop_item_id="item_id" in Product Module</p>
        shop_model_id (string): <p>shop_model_id= item level model_id</p>

## Response Sample

```json
{
    "request_id": "0910ad85-cc2d-416e-ade9-3f9057ff3c99",
    "error": "",
    "message": "",
    "response": {
        "total": 1,
        "start_time": "2026-02-01",
        "end_time": "2026-02-28",
        "query_end_time": "2026-02-28",
        "item_list": [
            {
                "warehouse_item_id": "900626850",
                "item_name": "跨境商品测试0006 - 1666235229",
                "item_image": "http://mms.img.susercontent.com/08b3fc410c8eaa7e3f52b06b486a8658",
                "sku_list": [
                    {
                        "variation": "White,Small",
                        "mtsku_id": "900626850_10010403234",
                        "model_id": "10010403234",
                        "fulfill_mapping_mode": 0,
                        "barcode": "900626850_10010403234",
                        "shop_sku_list": [
                            {
                                "shop_sku_id": "900626817_10010403253",
                                "shop_item_id": "900626817",
                                "shop_model_id": "10010403253"
                            }
                        ],
                        "whs_list": [
                            {
                                "start_on_hand_total": 11,
                                "inbound_total": 0,
                                "outbound_total": 0,
                                "adjust_total": 0,
                                "end_on_hand_total": 11,
                                "whs_id": "CNN"
                            }
                        ],
                        "start_qty": {
                            "start_on_hand_total": 11,
                            "start_sellable": 0,
                            "start_reserved": 11,
                            "start_unsellable": 0
                        },
                        "end_qty": {
                            "end_on_hand_total": 11,
                            "end_sellable": 0,
                            "end_reserved": 11,
                            "end_unsellable": 0
                        },
                        "inbound_qty": {
                            "inbound_total": 0,
                            "inbound_my": 0,
                            "inbound_returned": 0
                        },
                        "outbound_qty": {
                            "outbound_total": 0,
                            "outbound_sold": 0,
                            "outbound_returned": 0,
                            "outbound_disposed": 0
                        },
                        "adjust_qty": {
                            "adjust_total": 0,
                            "adjust_lost_found": 0,
                            "adjust_trans_whs": 0
                        }
                    },
                    {
                        "variation": "Yellow,Small",
                        "mtsku_id": "900626850_10010403235",
                        "model_id": "10010403235",
                        "fulfill_mapping_mode": 0,
                        "barcode": "900626850_10010403235",
                        "shop_sku_list": [
                            {
                                "shop_sku_id": "900626817_10010403254",
                                "shop_item_id": "900626817",
                                "shop_model_id": "10010403254"
                            }
                        ],
                        "whs_list": [
                            {
                                "start_on_hand_total": 0,
                                "inbound_total": 0,
                                "outbound_total": 0,
                                "adjust_total": 0,
                                "end_on_hand_total": 0,
                                "whs_id": "CNN"
                            }
                        ],
                        "start_qty": {
                            "start_on_hand_total": 0,
                            "start_sellable": 0,
                            "start_reserved": 0,
                            "start_unsellable": 0
                        },
                        "end_qty": {
                            "end_on_hand_total": 0,
                            "end_sellable": 0,
                            "end_reserved": 0,
                            "end_unsellable": 0
                        },
                        "inbound_qty": {
                            "inbound_total": 0,
                            "inbound_my": 0,
                            "inbound_returned": 0
                        },
                        "outbound_qty": {
                            "outbound_total": 0,
                            "outbound_sold": 0,
                            "outbound_returned": 0,
                            "outbound_disposed": 0
                        },
                        "adjust_qty": {
                            "adjust_total": 0,
                            "adjust_lost_found": 0,
                            "adjust_trans_whs": 0
                        }
                    },
                    {
                        "variation": "Yellow,Middle",
                        "mtsku_id": "900626850_10010403236",
                        "model_id": "10010403236",
                        "fulfill_mapping_mode": 0,
                        "barcode": "900626850_10010403236",
                        "shop_sku_list": [
                            {
                                "shop_sku_id": "900626817_10010403255",
                                "shop_item_id": "900626817",
                                "shop_model_id": "10010403255"
                            }
                        ],
                        "whs_list": [
                            {
                                "start_on_hand_total": 0,
                                "inbound_total": 0,
                                "outbound_total": 0,
                                "adjust_total": 0,
                                "end_on_hand_total": 0,
                                "whs_id": "CNN"
                            }
                        ],
                        "start_qty": {
                            "start_on_hand_total": 0,
                            "start_sellable": 0,
                            "start_reserved": 0,
                            "start_unsellable": 0
                        },
                        "end_qty": {
                            "end_on_hand_total": 0,
                            "end_sellable": 0,
                            "end_reserved": 0,
                            "end_unsellable": 0
                        },
                        "inbound_qty": {
                            "inbound_total": 0,
                            "inbound_my": 0,
                            "inbound_returned": 0
                        },
                        "outbound_qty": {
                            "outbound_total": 0,
                            "outbound_sold": 0,
                            "outbound_returned": 0,
                            "outbound_disposed": 0
                        },
                        "adjust_qty": {
                            "adjust_total": 0,
                            "adjust_lost_found": 0,
                            "adjust_trans_whs": 0
                        }
                    }
                ]
            }
        ]
    }
}
```
