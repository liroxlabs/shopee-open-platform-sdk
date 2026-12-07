# v2.shop_flash_sale.get_item_criteria

method: GET  path: /api/v2/shop_flash_sale/get_item_criteria

## Request Parameters


## Response Parameters

request_id (string): <p>The identifier for an API request for error tracking.</p>
error (string): <p>Indicate error type if hit error. Empty if no error happened.<br /></p>
message (string): <p>Indicate error details if hit error. Empty if no error happened.<br /></p>
response (object): 
  criteria (object[]): <p>criteria detail</p>
    criteria_id (int64): 
    min_product_rating (float): <p>Product Rating(0.0-5.0),&nbsp;-1 means no limit</p>
    min_likes (int32): <p>Likes(s), -1 means no limit<br /></p>
    must_not_pre_order (boolean): <p>Pre-Order(s)<br /></p>
    min_order_total (int32): <p>Orders in the last 30 day(s), -1 means no limit<br /></p>
    max_days_to_ship (int32): Days to Ship,&nbsp;<span style="font-size:16px;">-1 means no limit</span>
    min_repetition_day (int32): Repetition Control (Same Product cannot Join ISFS within N Days)<br /><p>, -1 means no limit<br /></p>
    min_promo_stock (int32): <p>Promo Stock,&nbsp;-1 means no limit</p>
    max_promo_stock (int32): <p>Promo Stock,&nbsp;-1 means no limit<br /></p>
    min_discount (int64): <p>Discount Limit, 10 means 10%, -1 means no limit</p><p><br /></p>
    max_discount (int64): <p>Discount Limit, 100 means 100%,&nbsp;-1 means no limit</p>
    min_discount_price (int64): <p>Discount Limit, -1 means no limit, real min discount price = min_discount_price / 100000<br /></p>
    max_discount_price (int64): <p>Discount Limit, -1 means no limit, real max discount price = max_discount_price / 100000</p>
    need_lowest_price (boolean): <p>lower than lowest price in last 7 days (exclude Shopee Flash Deals)<br /></p>
  pair_ids (object[]): <p>the mapping relationship between criteria and category</p>
    criteria_id (int64): 
    category_list (object[]): <p>these are the categories that the shop has items, and the criteria will apply to these categories</p>
      category_id (int64): <p>o means this is All category</p>
      name (string): <p>category name</p>
      parent_id (int64): <p>the parent category id, 0 means this category is L1 category</p>
  overlap_block_category_ids (int64[]): <p>Due to regulations, the promotion of some products in these categories are prohibited in this region<br /></p>

## Response Sample

```json
(none)
```
