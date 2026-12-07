# Shopee Open Platform v2 接口目录

> **来源**：Shopee 开放平台官方 v2 文档的模块清单（JSON 提取，`module_name` +
> `items.name`，保留 module_id 与原始顺序），共 **33 个模块**（31 个已实现，
> Buybox / BusinessInsights 官方文档已下线）。
> **用途**：本 SDK 的接口实现路线图参考——需要哪个接口，先在这里找模块和方法名，
> 再按 [usage-example.md §11 扩展新接口（三步模板）](usage-example.md) 实现
> （请求 DTO + 结果 DTO + 门面方法）。
> **包映射**：下方「官方接口实现进度」与「官方接口列表」逐模块标注对应的 SDK 包——包名**跟官方文档模块走，
> 不跟 API 路径前缀走**（`api/` 下每模块一个顶层包；如 Chat 模块路径为 `v2.sellerchat.*` 而包名为 `chat`、
> BrandPortal 路径为 `v2.principal.*` 而包名为 `brandportal`、Public 因 `public` 是 Java 关键字包名为 `publicapi`）。

---

## 官方接口实现进度
- AMS: 36 / 36
- Video: 15 / 15
- Product: 65 / 65
- GlobalProduct: 33 / 33
- MediaSpace: 6 / 6
- Media: 6 / 6
- Shop: 9 / 9
- Merchant: 6 / 6
- Order: 22 / 22
- Logistics: 50 / 50
- FirstMile: 18 / 18
- Payment: 18 / 18
- Discount: 12 / 12
- Bundle Deal: 10 / 10
- Add-On Deal: 14 / 14
- Voucher: 6 / 6
- ShopFlashSale: 11 / 11
- Follow Prize: 6 / 6
- TopPicks: 4 / 4
- ShopCategory: 7 / 7
- Returns: 15 / 15
- AccountHealth: 6 / 6
- Chat: 18 / 18
- Ads: 23 / 25
- Public: 6 / 6
- Push: 4 / 4
- SBS: 6 / 6
- FBS: 4 / 4
- Livestream: 25 / 25
- Installation: 2 / 2
- BrandPortal: 11 / 11
- Buybox: 0 / 5 (docs removed, not implemented)
- BusinessInsights: 0 / 1 (docs removed, not implemented)

---

## 官方接口列表

**AMS** (module_id: 127) · 包 `api/ams`

- ✅ v2.ams.get_open_campaign_added_product:
  https://open.shopee.com/documents/v2/v2.ams.get_open_campaign_added_product?module=127&type=1
- ✅ v2.ams.get_open_campaign_not_added_product:
  https://open.shopee.com/documents/v2/v2.ams.get_open_campaign_not_added_product?module=127&type=1
- ✅ v2.ams.batch_add_products_to_open_campaign:
  https://open.shopee.com/documents/v2/v2.ams.batch_add_products_to_open_campaign?module=127&type=1
- ✅ v2.ams.add_all_products_to_open_campaign:
  https://open.shopee.com/documents/v2/v2.ams.add_all_products_to_open_campaign?module=127&type=1
- ✅ v2.ams.get_auto_add_new_product_toggle_status:
  https://open.shopee.com/documents/v2/v2.ams.get_auto_add_new_product_toggle_status?module=127&type=1
- ✅ v2.ams.update_auto_add_new_product_setting:
  https://open.shopee.com/documents/v2/v2.ams.update_auto_add_new_product_setting?module=127&type=1
- ✅ v2.ams.batch_edit_products_open_campaign_setting:
  https://open.shopee.com/documents/v2/v2.ams.batch_edit_products_open_campaign_setting?module=127&type=1
- ✅ v2.ams.edit_all_products_open_campaign_setting:
  https://open.shopee.com/documents/v2/v2.ams.edit_all_products_open_campaign_setting?module=127&type=1
- ✅ v2.ams.batch_remove_products_open_campaign_setting:
  https://open.shopee.com/documents/v2/v2.ams.batch_remove_products_open_campaign_setting?module=127&type=1
- ✅ v2.ams.remove_all_products_open_campaign_setting:
  https://open.shopee.com/documents/v2/v2.ams.remove_all_products_open_campaign_setting?module=127&type=1
- ✅ v2.ams.get_open_campaign_batch_task_result:
  https://open.shopee.com/documents/v2/v2.ams.get_open_campaign_batch_task_result?module=127&type=1
- ✅ v2.ams.get_optimization_suggestion_product:
  https://open.shopee.com/documents/v2/v2.ams.get_optimization_suggestion_product?module=127&type=1
- ✅ v2.ams.batch_get_products_suggested_rate:
  https://open.shopee.com/documents/v2/v2.ams.batch_get_products_suggested_rate?module=127&type=1
- ✅ v2.ams.get_shop_suggested_rate:
  https://open.shopee.com/documents/v2/v2.ams.get_shop_suggested_rate?module=127&type=1
- ✅ v2.ams.get_targeted_campaign_addable_product_list:
  https://open.shopee.com/documents/v2/v2.ams.get_targeted_campaign_addable_product_list?module=127&type=1
- ✅ v2.ams.get_recommended_affiliate_list:
  https://open.shopee.com/documents/v2/v2.ams.get_recommended_affiliate_list?module=127&type=1
- ✅ v2.ams.get_managed_affiliate_list:
  https://open.shopee.com/documents/v2/v2.ams.get_managed_affiliate_list?module=127&type=1
- ✅ v2.ams.query_affiliate_list:
  https://open.shopee.com/documents/v2/v2.ams.query_affiliate_list?module=127&type=1
- ✅ v2.ams.create_new_targeted_campaign:
  https://open.shopee.com/documents/v2/v2.ams.create_new_targeted_campaign?module=127&type=1
- ✅ v2.ams.get_targeted_campaign_list:
  https://open.shopee.com/documents/v2/v2.ams.get_targeted_campaign_list?module=127&type=1
- ✅ v2.ams.get_targeted_campaign_settings:
  https://open.shopee.com/documents/v2/v2.ams.get_targeted_campaign_settings?module=127&type=1
- ✅ v2.ams.update_basic_info_of_targeted_campaign:
  https://open.shopee.com/documents/v2/v2.ams.update_basic_info_of_targeted_campaign?module=127&type=1
- ✅ v2.ams.edit_product_list_of_targeted_campaign:
  https://open.shopee.com/documents/v2/v2.ams.edit_product_list_of_targeted_campaign?module=127&type=1
- ✅ v2.ams.edit_affiliate_list_of_targeted_campaign:
  https://open.shopee.com/documents/v2/v2.ams.edit_affiliate_list_of_targeted_campaign?module=127&type=1
- ✅ v2.ams.terminate_targeted_campaign:
  https://open.shopee.com/documents/v2/v2.ams.terminate_targeted_campaign?module=127&type=1
- ✅ v2.ams.get_performance_data_update_time:
  https://open.shopee.com/documents/v2/v2.ams.get_performance_data_update_time?module=127&type=1
- ✅ v2.ams.get_shop_performance:
  https://open.shopee.com/documents/v2/v2.ams.get_shop_performance?module=127&type=1
- ✅ v2.ams.get_product_performance:
  https://open.shopee.com/documents/v2/v2.ams.get_product_performance?module=127&type=1
- ✅ v2.ams.get_affiliate_performance:
  https://open.shopee.com/documents/v2/v2.ams.get_affiliate_performance?module=127&type=1
- ✅ v2.ams.get_content_performance:
  https://open.shopee.com/documents/v2/v2.ams.get_content_performance?module=127&type=1
- ✅ v2.ams.get_campaign_key_metrics_performance:
  https://open.shopee.com/documents/v2/v2.ams.get_campaign_key_metrics_performance?module=127&type=1
- ✅ v2.ams.get_open_campaign_performance:
  https://open.shopee.com/documents/v2/v2.ams.get_open_campaign_performance?module=127&type=1
- ✅ v2.ams.get_targeted_campaign_performance:
  https://open.shopee.com/documents/v2/v2.ams.get_targeted_campaign_performance?module=127&type=1
- ✅ v2.ams.get_conversion_report:
  https://open.shopee.com/documents/v2/v2.ams.get_conversion_report?module=127&type=1
- ✅ v2.ams.get_validation_list:
  https://open.shopee.com/documents/v2/v2.ams.get_validation_list?module=127&type=1
- ✅ v2.ams.get_validation_report:
  https://open.shopee.com/documents/v2/v2.ams.get_validation_report?module=127&type=1

---

**Video** (module_id: 129) · 包 `api/video`

- ✅ v2.video.get_cover_list:
  https://open.shopee.com/documents/v2/v2.video.get_cover_list?module=129&type=1
- ✅ v2.video.edit_video_info:
  https://open.shopee.com/documents/v2/v2.video.edit_video_info?module=129&type=1
- ✅ v2.video.post_video:
  https://open.shopee.com/documents/v2/v2.video.post_video?module=129&type=1
- ✅ v2.video.get_video_list:
  https://open.shopee.com/documents/v2/v2.video.get_video_list?module=129&type=1
- ✅ v2.video.get_video_detail:
  https://open.shopee.com/documents/v2/v2.video.get_video_detail?module=129&type=1
- ✅ v2.video.delete_video:
  https://open.shopee.com/documents/v2/v2.video.delete_video?module=129&type=1
- ✅ v2.video.get_overview_performance:
  https://open.shopee.com/documents/v2/v2.video.get_overview_performance?module=129&type=1
- ✅ v2.video.get_metric_trend:
  https://open.shopee.com/documents/v2/v2.video.get_metric_trend?module=129&type=1
- ✅ v2.video.get_user_demographics:
  https://open.shopee.com/documents/v2/v2.video.get_user_demographics?module=129&type=1
- ✅ v2.video.get_video_performance_list:
  https://open.shopee.com/documents/v2/v2.video.get_video_performance_list?module=129&type=1
- ✅ v2.video.get_prodcut_performance_list:
  https://open.shopee.com/documents/v2/v2.video.get_prodcut_performance_list?module=129&type=1
- ✅ v2.video.get_video_detail_performance:
  https://open.shopee.com/documents/v2/v2.video.get_video_detail_performance?module=129&type=1
- ✅ v2.video.get_video_detail_metric_trend:
  https://open.shopee.com/documents/v2/v2.video.get_video_detail_metric_trend?module=129&type=1
- ✅ v2.video.get_video_detail_audience_distribution:
  https://open.shopee.com/documents/v2/v2.video.get_video_detail_audience_distribution?module=129&type=1
- ✅ v2.video.get_video_detail_product_performance:
  https://open.shopee.com/documents/v2/v2.video.get_video_detail_product_performance?module=129&type=1

---

**Product** (module_id: 89) · 包 `api/product`

- ✅ v2.product.get_category:
  https://open.shopee.com/documents/v2/v2.product.get_category?module=89&type=1
- ✅ v2.product.get_attribute_tree:
  https://open.shopee.com/documents/v2/v2.product.get_attribute_tree?module=89&type=1
- ✅ v2.product.get_brand_list:
  https://open.shopee.com/documents/v2/v2.product.get_brand_list?module=89&type=1
- ✅ v2.product.get_item_limit:
  https://open.shopee.com/documents/v2/v2.product.get_item_limit?module=89&type=1
- ✅ v2.product.get_item_list:
  https://open.shopee.com/documents/v2/v2.product.get_item_list?module=89&type=1
- ✅ v2.product.get_item_base_info:
  https://open.shopee.com/documents/v2/v2.product.get_item_base_info?module=89&type=1
- ✅ v2.product.get_item_extra_info:
  https://open.shopee.com/documents/v2/v2.product.get_item_extra_info?module=89&type=1
- ✅ v2.product.add_item:
  https://open.shopee.com/documents/v2/v2.product.add_item?module=89&type=1
- ✅ v2.product.update_item:
  https://open.shopee.com/documents/v2/v2.product.update_item?module=89&type=1
- ✅ v2.product.delete_item:
  https://open.shopee.com/documents/v2/v2.product.delete_item?module=89&type=1
- ✅ v2.product.init_tier_variation:
  https://open.shopee.com/documents/v2/v2.product.init_tier_variation?module=89&type=1
- ✅ v2.product.update_tier_variation:
  https://open.shopee.com/documents/v2/v2.product.update_tier_variation?module=89&type=1
- ✅ v2.product.get_model_list:
  https://open.shopee.com/documents/v2/v2.product.get_model_list?module=89&type=1
- ✅ v2.product.add_model:
  https://open.shopee.com/documents/v2/v2.product.add_model?module=89&type=1
- ✅ v2.product.update_model:
  https://open.shopee.com/documents/v2/v2.product.update_model?module=89&type=1
- ✅ v2.product.delete_model:
  https://open.shopee.com/documents/v2/v2.product.delete_model?module=89&type=1
- ✅ v2.product.unlist_item:
  https://open.shopee.com/documents/v2/v2.product.unlist_item?module=89&type=1
- ✅ v2.product.update_price:
  https://open.shopee.com/documents/v2/v2.product.update_price?module=89&type=1
- ✅ v2.product.update_stock:
  https://open.shopee.com/documents/v2/v2.product.update_stock?module=89&type=1
- ✅ v2.product.boost_item:
  https://open.shopee.com/documents/v2/v2.product.boost_item?module=89&type=1
- ✅ v2.product.get_boosted_list:
  https://open.shopee.com/documents/v2/v2.product.get_boosted_list?module=89&type=1
- ✅ v2.product.get_item_promotion:
  https://open.shopee.com/documents/v2/v2.product.get_item_promotion?module=89&type=1
- ✅ v2.product.update_sip_item_price:
  https://open.shopee.com/documents/v2/v2.product.update_sip_item_price?module=89&type=1
- ✅ v2.product.search_item:
  https://open.shopee.com/documents/v2/v2.product.search_item?module=89&type=1
- ✅ v2.product.get_comment:
  https://open.shopee.com/documents/v2/v2.product.get_comment?module=89&type=1
- ✅ v2.product.reply_comment:
  https://open.shopee.com/documents/v2/v2.product.reply_comment?module=89&type=1
- ✅ v2.product.category_recommend:
  https://open.shopee.com/documents/v2/v2.product.category_recommend?module=89&type=1
- ✅ v2.product.register_brand:
  https://open.shopee.com/documents/v2/v2.product.register_brand?module=89&type=1
- ✅ v2.product.get_recommend_attribute:
  https://open.shopee.com/documents/v2/v2.product.get_recommend_attribute?module=89&type=1
- ✅ v2.product.get_weight_recommendation:
  https://open.shopee.com/documents/v2/v2.product.get_weight_recommendation?module=89&type=1
- ✅ v2.product.get_size_chart_list:
  https://open.shopee.com/documents/v2/v2.product.get_size_chart_list?module=89&type=1
- ✅ v2.product.get_size_chart_detail:
  https://open.shopee.com/documents/v2/v2.product.get_size_chart_detail?module=89&type=1
- ✅ v2.product.get_item_violation_info:
  https://open.shopee.com/documents/v2/v2.product.get_item_violation_info?module=89&type=1
- ✅ v2.product.get_variations:
  https://open.shopee.com/documents/v2/v2.product.get_variations?module=89&type=1
- ✅ v2.product.get_all_vehicle_list:
  https://open.shopee.com/documents/v2/v2.product.get_all_vehicle_list?module=89&type=1
- ✅ v2.product.get_vehicle_list_by_compatibility_detail:
  https://open.shopee.com/documents/v2/v2.product.get_vehicle_list_by_compatibility_detail?module=89&type=1
- ✅ v2.product.get_item_content_diagnosis_result:
  https://open.shopee.com/documents/v2/v2.product.get_item_content_diagnosis_result?module=89&type=1
- ✅ v2.product.get_item_list_by_content_diagnosis:
  https://open.shopee.com/documents/v2/v2.product.get_item_list_by_content_diagnosis?module=89&type=1
- ✅ v2.product.get_kit_item_limit:
  https://open.shopee.com/documents/v2/v2.product.get_kit_item_limit?module=89&type=1
- ✅ v2.product.add_kit_item:
  https://open.shopee.com/documents/v2/v2.product.add_kit_item?module=89&type=1
- ✅ v2.product.update_kit_item:
  https://open.shopee.com/documents/v2/v2.product.update_kit_item?module=89&type=1
- ✅ v2.product.get_kit_item_info:
  https://open.shopee.com/documents/v2/v2.product.get_kit_item_info?module=89&type=1
- ✅ v2.product.get_aitem_by_pitem_id:
  https://open.shopee.com/documents/v2/v2.product.get_aitem_by_pitem_id?module=89&type=1
- ✅ v2.product.search_attribute_value_list:
  https://open.shopee.com/documents/v2/v2.product.search_attribute_value_list?module=89&type=1
- ✅ v2.product.get_main_item_list:
  https://open.shopee.com/documents/v2/v2.product.get_main_item_list?module=89&type=1
- ✅ v2.product.get_direct_item_list:
  https://open.shopee.com/documents/v2/v2.product.get_direct_item_list?module=89&type=1
- ✅ v2.product.get_direct_shop_recommended_price:
  https://open.shopee.com/documents/v2/v2.product.get_direct_shop_recommended_price?module=89&type=1
- ✅ v2.product.get_product_certification_rule:
  https://open.shopee.com/documents/v2/v2.product.get_product_certification_rule?module=89&type=1
- ✅ v2.product.publish_item_to_outlet_shop:
  https://open.shopee.com/documents/v2/v2.product.publish_item_to_outlet_shop?module=89&type=1
- ✅ v2.product.get_mart_item_mapping_by_id:
  https://open.shopee.com/documents/v2/v2.product.get_mart_item_mapping_by_id?module=89&type=1
- ✅ v2.product.search_unpackaged_model_list:
  https://open.shopee.com/documents/v2/v2.product.search_unpackaged_model_list?module=89&type=1
- ✅ v2.product.generate_kit_image:
  https://open.shopee.com/documents/v2/v2.product.generate_kit_image?module=89&type=1
- ✅ v2.product.get_mart_item_by_outlet_item_id:
  https://open.shopee.com/documents/v2/v2.product.get_mart_item_by_outlet_item_id?module=89&type=1
- ✅ v2.product.batch_update_outlet_price:
  https://open.shopee.com/documents/v2/v2.product.batch_update_outlet_price?module=89&type=1
- ✅ v2.product.batch_update_outlet_stock:
  https://open.shopee.com/documents/v2/v2.product.batch_update_outlet_stock?module=89&type=1
- ✅ v2.product.get_batch_task_result:
  https://open.shopee.com/documents/v2/v2.product.get_batch_task_result?module=89&type=1
- ✅ v2.product.batch_add_item:
  https://open.shopee.com/documents/v2/v2.product.batch_add_item?module=89&type=1
- ✅ v2.product.batch_publish_item_to_outlet_shop:
  https://open.shopee.com/documents/v2/v2.product.batch_publish_item_to_outlet_shop?module=89&type=1
- ✅ v2.product.get_item_tenure_info:
  https://open.shopee.com/documents/v2/v2.product.get_item_tenure_info?module=89&type=1
- ✅ v2.product.set_item_tenure_info:
  https://open.shopee.com/documents/v2/v2.product.set_item_tenure_info?module=89&type=1
- ✅ v2.product.get_ssp_detail:
  https://open.shopee.com/documents/v2/v2.product.get_ssp_detail?module=89&type=1
- ✅ v2.product.get_ssp_recommendation:
  https://open.shopee.com/documents/v2/v2.product.get_ssp_recommendation?module=89&type=1
- ✅ v2.product.search_ssp_list:
  https://open.shopee.com/documents/v2/v2.product.search_ssp_list?module=89&type=1
- ✅ v2.product.link_item_to_ssp:
  https://open.shopee.com/documents/v2/v2.product.link_item_to_ssp?module=89&type=1
- ✅ v2.product.unlink_item_from_ssp:
  https://open.shopee.com/documents/v2/v2.product.unlink_item_from_ssp?module=89&type=1

---

**GlobalProduct** (module_id: 90) · 包 `api/globalproduct`

- ✅ v2.global_product.get_category:
  https://open.shopee.com/documents/v2/v2.global_product.get_category?module=90&type=1
- ✅ v2.global_product.get_attribute_tree:
  https://open.shopee.com/documents/v2/v2.global_product.get_attribute_tree?module=90&type=1
- ✅ v2.global_product.get_brand_list:
  https://open.shopee.com/documents/v2/v2.global_product.get_brand_list?module=90&type=1
- ✅ v2.global_product.get_global_item_limit:
  https://open.shopee.com/documents/v2/v2.global_product.get_global_item_limit?module=90&type=1
- ✅ v2.global_product.get_global_item_list:
  https://open.shopee.com/documents/v2/v2.global_product.get_global_item_list?module=90&type=1
- ✅ v2.global_product.get_global_item_info:
  https://open.shopee.com/documents/v2/v2.global_product.get_global_item_info?module=90&type=1
- ✅ v2.global_product.add_global_item:
  https://open.shopee.com/documents/v2/v2.global_product.add_global_item?module=90&type=1
- ✅ v2.global_product.update_global_item:
  https://open.shopee.com/documents/v2/v2.global_product.update_global_item?module=90&type=1
- ✅ v2.global_product.delete_global_item:
  https://open.shopee.com/documents/v2/v2.global_product.delete_global_item?module=90&type=1
- ✅ v2.global_product.init_tier_variation:
  https://open.shopee.com/documents/v2/v2.global_product.init_tier_variation?module=90&type=1
- ✅ v2.global_product.update_tier_variation:
  https://open.shopee.com/documents/v2/v2.global_product.update_tier_variation?module=90&type=1
- ✅ v2.global_product.add_global_model:
  https://open.shopee.com/documents/v2/v2.global_product.add_global_model?module=90&type=1
- ✅ v2.global_product.update_global_model:
  https://open.shopee.com/documents/v2/v2.global_product.update_global_model?module=90&type=1
- ✅ v2.global_product.delete_global_model:
  https://open.shopee.com/documents/v2/v2.global_product.delete_global_model?module=90&type=1
- ✅ v2.global_product.get_global_model_list:
  https://open.shopee.com/documents/v2/v2.global_product.get_global_model_list?module=90&type=1
- ✅ v2.global_product.support_size_chart:
  https://open.shopee.com/documents/v2/v2.global_product.support_size_chart?module=90&type=1
- ✅ v2.global_product.update_size_chart:
  https://open.shopee.com/documents/v2/v2.global_product.update_size_chart?module=90&type=1
- ✅ v2.global_product.create_publish_task:
  https://open.shopee.com/documents/v2/v2.global_product.create_publish_task?module=90&type=1
- ✅ v2.global_product.get_publishable_shop:
  https://open.shopee.com/documents/v2/v2.global_product.get_publishable_shop?module=90&type=1
- ✅ v2.global_product.get_publish_task_result:
  https://open.shopee.com/documents/v2/v2.global_product.get_publish_task_result?module=90&type=1
- ✅ v2.global_product.get_published_list:
  https://open.shopee.com/documents/v2/v2.global_product.get_published_list?module=90&type=1
- ✅ v2.global_product.update_price:
  https://open.shopee.com/documents/v2/v2.global_product.update_price?module=90&type=1
- ✅ v2.global_product.update_stock:
  https://open.shopee.com/documents/v2/v2.global_product.update_stock?module=90&type=1
- ✅ v2.global_product.set_sync_field:
  https://open.shopee.com/documents/v2/v2.global_product.set_sync_field?module=90&type=1
- ✅ v2.global_product.get_global_item_id:
  https://open.shopee.com/documents/v2/v2.global_product.get_global_item_id?module=90&type=1
- ✅ v2.global_product.category_recommend:
  https://open.shopee.com/documents/v2/v2.global_product.category_recommend?module=90&type=1
- ✅ v2.global_product.get_recommend_attribute:
  https://open.shopee.com/documents/v2/v2.global_product.get_recommend_attribute?module=90&type=1
- ✅ v2.global_product.get_shop_publishable_status:
  https://open.shopee.com/documents/v2/v2.global_product.get_shop_publishable_status?module=90&type=1
- ✅ v2.global_product.get_variations:
  https://open.shopee.com/documents/v2/v2.global_product.get_variations?module=90&type=1
- ✅ v2.global_product.get_size_chart_detail:
  https://open.shopee.com/documents/v2/v2.global_product.get_size_chart_detail?module=90&type=1
- ✅ v2.global_product.get_size_chart_list:
  https://open.shopee.com/documents/v2/v2.global_product.get_size_chart_list?module=90&type=1
- ✅ v2.global_product.search_global_attribute_value_list:
  https://open.shopee.com/documents/v2/v2.global_product.search_global_attribute_value_list?module=90&type=1
- ✅ v2.global_product.get_local_adjustment_rate:
  https://open.shopee.com/documents/v2/v2.global_product.get_local_adjustment_rate?module=90&type=1

---

**MediaSpace** (module_id: 91) · 包 `api/mediaspace`

- ✅ v2.media_space.init_video_upload:
  https://open.shopee.com/documents/v2/v2.media_space.init_video_upload?module=91&type=1
- ✅ v2.media_space.upload_video_part:
  https://open.shopee.com/documents/v2/v2.media_space.upload_video_part?module=91&type=1
- ✅ v2.media_space.complete_video_upload:
  https://open.shopee.com/documents/v2/v2.media_space.complete_video_upload?module=91&type=1
- ✅ v2.media_space.get_video_upload_result:
  https://open.shopee.com/documents/v2/v2.media_space.get_video_upload_result?module=91&type=1
- ✅ v2.media_space.cancel_video_upload:
  https://open.shopee.com/documents/v2/v2.media_space.cancel_video_upload?module=91&type=1
- ✅ v2.media_space.upload_image:
  https://open.shopee.com/documents/v2/v2.media_space.upload_image?module=91&type=1

---

**Media** (module_id: 130) · 包 `api/media`

- ✅ v2.media.upload_image:
  https://open.shopee.com/documents/v2/v2.media.upload_image?module=130&type=1
- ✅ v2.media.init_video_upload:
  https://open.shopee.com/documents/v2/v2.media.init_video_upload?module=130&type=1
- ✅ v2.media.upload_video_part:
  https://open.shopee.com/documents/v2/v2.media.upload_video_part?module=130&type=1
- ✅ v2.media.complete_video_upload:
  https://open.shopee.com/documents/v2/v2.media.complete_video_upload?module=130&type=1
- ✅ v2.media.get_video_upload_result:
  https://open.shopee.com/documents/v2/v2.media.get_video_upload_result?module=130&type=1
- ✅ v2.media.cancel_video_upload:
  https://open.shopee.com/documents/v2/v2.media.cancel_video_upload?module=130&type=1

---

**Shop** (module_id: 92) · 包 `api/shop`

- ✅ v2.shop.get_shop_info:
  https://open.shopee.com/documents/v2/v2.shop.get_shop_info?module=92&type=1
- ✅ v2.shop.get_profile:
  https://open.shopee.com/documents/v2/v2.shop.get_profile?module=92&type=1
- ✅ v2.shop.update_profile:
  https://open.shopee.com/documents/v2/v2.shop.update_profile?module=92&type=1
- ✅ v2.shop.get_warehouse_detail:
  https://open.shopee.com/documents/v2/v2.shop.get_warehouse_detail?module=92&type=1
- ✅ v2.shop.get_shop_notification:
  https://open.shopee.com/documents/v2/v2.shop.get_shop_notification?module=92&type=1
- ✅ v2.shop.get_authorised_reseller_brand:
  https://open.shopee.com/documents/v2/v2.shop.get_authorised_reseller_brand?module=92&type=1
- ✅ v2.shop.get_br_shop_onboarding_info:
  https://open.shopee.com/documents/v2/v2.shop.get_br_shop_onboarding_info?module=92&type=1
- ✅ v2.shop.get_shop_holiday_mode:
  https://open.shopee.com/documents/v2/v2.shop.get_shop_holiday_mode?module=92&type=1
- ✅ v2.shop.set_shop_holiday_mode:
  https://open.shopee.com/documents/v2/v2.shop.set_shop_holiday_mode?module=92&type=1

---

**Merchant** (module_id: 93) · 包 `api/merchant`

- ✅ v2.merchant.get_merchant_info:
  https://open.shopee.com/documents/v2/v2.merchant.get_merchant_info?module=93&type=1
- ✅ v2.merchant.get_shop_list_by_merchant:
  https://open.shopee.com/documents/v2/v2.merchant.get_shop_list_by_merchant?module=93&type=1
- ✅ v2.merchant.get_merchant_warehouse_location_list:
  https://open.shopee.com/documents/v2/v2.merchant.get_merchant_warehouse_location_list?module=93&type=1
- ✅ v2.merchant.get_merchant_warehouse_list:
  https://open.shopee.com/documents/v2/v2.merchant.get_merchant_warehouse_list?module=93&type=1
- ✅ v2.merchant.get_warehouse_eligible_shop_list:
  https://open.shopee.com/documents/v2/v2.merchant.get_warehouse_eligible_shop_list?module=93&type=1
- ✅ v2.merchant.get_merchant_prepaid_account_list:
  https://open.shopee.com/documents/v2/v2.merchant.get_merchant_prepaid_account_list?module=93&type=1

---

**Order** (module_id: 94) · 包 `api/order`

- ✅ v2.order.get_order_list:
  https://open.shopee.com/documents/v2/v2.order.get_order_list?module=94&type=1
- ✅ v2.order.get_order_detail:
  https://open.shopee.com/documents/v2/v2.order.get_order_detail?module=94&type=1
- ✅ v2.order.get_shipment_list:
  https://open.shopee.com/documents/v2/v2.order.get_shipment_list?module=94&type=1
- ✅ v2.order.search_package_list:
  https://open.shopee.com/documents/v2/v2.order.search_package_list?module=94&type=1
- ✅ v2.order.get_package_detail:
  https://open.shopee.com/documents/v2/v2.order.get_package_detail?module=94&type=1
- ✅ v2.order.split_order:
  https://open.shopee.com/documents/v2/v2.order.split_order?module=94&type=1
- ✅ v2.order.unsplit_order:
  https://open.shopee.com/documents/v2/v2.order.unsplit_order?module=94&type=1
- ✅ v2.order.cancel_order:
  https://open.shopee.com/documents/v2/v2.order.cancel_order?module=94&type=1
- ✅ v2.order.handle_buyer_cancellation:
  https://open.shopee.com/documents/v2/v2.order.handle_buyer_cancellation?module=94&type=1
- ✅ v2.order.set_note:
  https://open.shopee.com/documents/v2/v2.order.set_note?module=94&type=1
- ✅ v2.order.get_pending_buyer_invoice_order_list:
  https://open.shopee.com/documents/v2/v2.order.get_pending_buyer_invoice_order_list?module=94&type=1
- ✅ v2.order.get_buyer_invoice_info:
  https://open.shopee.com/documents/v2/v2.order.get_buyer_invoice_info?module=94&type=1
- ✅ v2.order.upload_invoice_doc:
  https://open.shopee.com/documents/v2/v2.order.upload_invoice_doc?module=94&type=1
- ✅ v2.order.download_invoice_doc:
  https://open.shopee.com/documents/v2/v2.order.download_invoice_doc?module=94&type=1
- ✅ v2.order.handle_prescription_check:
  https://open.shopee.com/documents/v2/v2.order.handle_prescription_check?module=94&type=1
- ✅ v2.order.get_warehouse_filter_config:
  https://open.shopee.com/documents/v2/v2.order.get_warehouse_filter_config?module=94&type=1
- ✅ v2.order.get_booking_list:
  https://open.shopee.com/documents/v2/v2.order.get_booking_list?module=94&type=1
- ✅ v2.order.get_booking_detail:
  https://open.shopee.com/documents/v2/v2.order.get_booking_detail?module=94&type=1
- ✅ v2.order.generate_fbs_invoices:
  https://open.shopee.com/documents/v2/v2.order.generate_fbs_invoices?module=94&type=1
- ✅ v2.order.get_fbs_invoices_result:
  https://open.shopee.com/documents/v2/v2.order.get_fbs_invoices_result?module=94&type=1
- ✅ v2.order.download_fbs_invoices:
  https://open.shopee.com/documents/v2/v2.order.download_fbs_invoices?module=94&type=1
- ✅ v2.order.get_estimate_cancel_value:
  https://open.shopee.com/documents/v2/v2.order.get_estimate_cancel_value?module=94&type=1

---

**Logistics** (module_id: 95) · 包 `api/logistics`

- ✅ v2.logistics.get_shipping_parameter:
  https://open.shopee.com/documents/v2/v2.logistics.get_shipping_parameter?module=95&type=1
- ✅ v2.logistics.get_mass_shipping_parameter:
  https://open.shopee.com/documents/v2/v2.logistics.get_mass_shipping_parameter?module=95&type=1
- ✅ v2.logistics.ship_order:
  https://open.shopee.com/documents/v2/v2.logistics.ship_order?module=95&type=1
- ✅ v2.logistics.mass_ship_order:
  https://open.shopee.com/documents/v2/v2.logistics.mass_ship_order?module=95&type=1
- ✅ v2.logistics.update_shipping_order:
  https://open.shopee.com/documents/v2/v2.logistics.update_shipping_order?module=95&type=1
- ✅ v2.logistics.get_tracking_number:
  https://open.shopee.com/documents/v2/v2.logistics.get_tracking_number?module=95&type=1
- ✅ v2.logistics.get_mass_tracking_number:
  https://open.shopee.com/documents/v2/v2.logistics.get_mass_tracking_number?module=95&type=1
- ✅ v2.logistics.get_shipping_document_parameter:
  https://open.shopee.com/documents/v2/v2.logistics.get_shipping_document_parameter?module=95&type=1
- ✅ v2.logistics.create_shipping_document:
  https://open.shopee.com/documents/v2/v2.logistics.create_shipping_document?module=95&type=1
- ✅ v2.logistics.get_shipping_document_result:
  https://open.shopee.com/documents/v2/v2.logistics.get_shipping_document_result?module=95&type=1
- ✅ v2.logistics.download_shipping_document:
  https://open.shopee.com/documents/v2/v2.logistics.download_shipping_document?module=95&type=1
- ✅ v2.logistics.get_shipping_document_data_info:
  https://open.shopee.com/documents/v2/v2.logistics.get_shipping_document_data_info?module=95&type=1
- ✅ v2.logistics.get_tracking_info:
  https://open.shopee.com/documents/v2/v2.logistics.get_tracking_info?module=95&type=1
- ✅ v2.logistics.get_address_list:
  https://open.shopee.com/documents/v2/v2.logistics.get_address_list?module=95&type=1
- ✅ v2.logistics.set_address_config:
  https://open.shopee.com/documents/v2/v2.logistics.set_address_config?module=95&type=1
- ✅ v2.logistics.update_address:
  https://open.shopee.com/documents/v2/v2.logistics.update_address?module=95&type=1
- ✅ v2.logistics.delete_address:
  https://open.shopee.com/documents/v2/v2.logistics.delete_address?module=95&type=1
- ✅ v2.logistics.get_channel_list:
  https://open.shopee.com/documents/v2/v2.logistics.get_channel_list?module=95&type=1
- ✅ v2.logistics.update_channel:
  https://open.shopee.com/documents/v2/v2.logistics.update_channel?module=95&type=1
- ✅ v2.logistics.get_operating_hours:
  https://open.shopee.com/documents/v2/v2.logistics.get_operating_hours?module=95&type=1
- ✅ v2.logistics.get_operating_hour_restrictions:
  https://open.shopee.com/documents/v2/v2.logistics.get_operating_hour_restrictions?module=95&type=1
- ✅ v2.logistics.update_operating_hours:
  https://open.shopee.com/documents/v2/v2.logistics.update_operating_hours?module=95&type=1
- ✅ v2.logistics.delete_special_operating_hour:
  https://open.shopee.com/documents/v2/v2.logistics.delete_special_operating_hour?module=95&type=1
- ✅ v2.logistics.batch_update_tpf_warehouse_tracking_status:
  https://open.shopee.com/documents/v2/v2.logistics.batch_update_tpf_warehouse_tracking_status?module=95&type=1
- ✅ v2.logistics.batch_ship_order:
  https://open.shopee.com/documents/v2/v2.logistics.batch_ship_order?module=95&type=1
- ✅ v2.logistics.update_tracking_status:
  https://open.shopee.com/documents/v2/v2.logistics.update_tracking_status?module=95&type=1
- ✅ v2.logistics.get_booking_shipping_parameter:
  https://open.shopee.com/documents/v2/v2.logistics.get_booking_shipping_parameter?module=95&type=1
- ✅ v2.logistics.ship_booking:
  https://open.shopee.com/documents/v2/v2.logistics.ship_booking?module=95&type=1
- ✅ v2.logistics.get_booking_tracking_number:
  https://open.shopee.com/documents/v2/v2.logistics.get_booking_tracking_number?module=95&type=1
- ✅ v2.logistics.get_booking_shipping_document_parameter:
  https://open.shopee.com/documents/v2/v2.logistics.get_booking_shipping_document_parameter?module=95&type=1
- ✅ v2.logistics.create_booking_shipping_document:
  https://open.shopee.com/documents/v2/v2.logistics.create_booking_shipping_document?module=95&type=1
- ✅ v2.logistics.get_booking_shipping_document_result:
  https://open.shopee.com/documents/v2/v2.logistics.get_booking_shipping_document_result?module=95&type=1
- ✅ v2.logistics.download_booking_shipping_document:
  https://open.shopee.com/documents/v2/v2.logistics.download_booking_shipping_document?module=95&type=1
- ✅ v2.logistics.get_booking_shipping_document_data_info:
  https://open.shopee.com/documents/v2/v2.logistics.get_booking_shipping_document_data_info?module=95&type=1
- ✅ v2.logistics.get_booking_tracking_info:
  https://open.shopee.com/documents/v2/v2.logistics.get_booking_tracking_info?module=95&type=1
- ✅ v2.logistics.download_to_label:
  https://open.shopee.com/documents/v2/v2.logistics.download_to_label?module=95&type=1
- ✅ v2.logistics.create_shipping_document_job:
  https://open.shopee.com/documents/v2/v2.logistics.create_shipping_document_job?module=95&type=1
- ✅ v2.logistics.get_shipping_document_job_status:
  https://open.shopee.com/documents/v2/v2.logistics.get_shipping_document_job_status?module=95&type=1
- ✅ v2.logistics.download_shipping_document_job:
  https://open.shopee.com/documents/v2/v2.logistics.download_shipping_document_job?module=95&type=1
- ✅ v2.logistics.update_self_collection_order_logistics:
  https://open.shopee.com/documents/v2/v2.logistics.update_self_collection_order_logistics?module=95&type=1
- ✅ v2.logistics.get_mart_packaging_info:
  https://open.shopee.com/documents/v2/v2.logistics.get_mart_packaging_info?module=95&type=1
- ✅ v2.logistics.set_mart_packaging_info:
  https://open.shopee.com/documents/v2/v2.logistics.set_mart_packaging_info?module=95&type=1
- ✅ v2.logistics.upload_serviceable_polygon:
  https://open.shopee.com/documents/v2/v2.logistics.upload_serviceable_polygon?module=95&type=1
- ✅ v2.logistics.check_polygon_update_status:
  https://open.shopee.com/documents/v2/v2.logistics.check_polygon_update_status?module=95&type=1
- ✅ v2.logistics.get_pause_status:
  https://open.shopee.com/documents/v2/v2.logistics.get_pause_status?module=95&type=1
- ✅ v2.logistics.set_pause_status:
  https://open.shopee.com/documents/v2/v2.logistics.set_pause_status?module=95&type=1
- ✅ v2.logistics.download_to_label_filelink:
  https://open.shopee.com/documents/v2/v2.logistics.download_to_label_filelink?module=95&type=1
- ✅ v2.logistics.download_shipping_document_job_filelink:
  https://open.shopee.com/documents/v2/v2.logistics.download_shipping_document_job_filelink?module=95&type=1
- ✅ v2.logistics.set_order_count_limit_outside_instant_operating_time:
  https://open.shopee.com/documents/v2/v2.logistics.set_order_count_limit_outside_instant_operating_time?module=95&type=1
- ✅ v2.logistics.get_order_count_limit_outside_instant_operating_time:
  https://open.shopee.com/documents/v2/v2.logistics.get_order_count_limit_outside_instant_operating_time?module=95&type=1

---

**FirstMile** (module_id: 96) · 包 `api/firstmile`

- ✅ v2.first_mile.get_unbind_order_list:
  https://open.shopee.com/documents/v2/v2.first_mile.get_unbind_order_list?module=96&type=1
- ✅ v2.first_mile.get_detail:
  https://open.shopee.com/documents/v2/v2.first_mile.get_detail?module=96&type=1
- ✅ v2.first_mile.generate_first_mile_tracking_number:
  https://open.shopee.com/documents/v2/v2.first_mile.generate_first_mile_tracking_number?module=96&type=1
- ✅ v2.first_mile.bind_first_mile_tracking_number:
  https://open.shopee.com/documents/v2/v2.first_mile.bind_first_mile_tracking_number?module=96&type=1
- ✅ v2.first_mile.unbind_first_mile_tracking_number:
  https://open.shopee.com/documents/v2/v2.first_mile.unbind_first_mile_tracking_number?module=96&type=1
- ✅ v2.first_mile.get_tracking_number_list:
  https://open.shopee.com/documents/v2/v2.first_mile.get_tracking_number_list?module=96&type=1
- ✅ v2.first_mile.get_waybill:
  https://open.shopee.com/documents/v2/v2.first_mile.get_waybill?module=96&type=1
- ✅ v2.first_mile.get_channel_list:
  https://open.shopee.com/documents/v2/v2.first_mile.get_channel_list?module=96&type=1
- ✅ v2.first_mile.get_courier_delivery_channel_list:
  https://open.shopee.com/documents/v2/v2.first_mile.get_courier_delivery_channel_list?module=96&type=1
- ✅ v2.first_mile.get_transit_warehouse_list:
  https://open.shopee.com/documents/v2/v2.first_mile.get_transit_warehouse_list?module=96&type=1
- ✅ v2.first_mile.generate_and_bind_first_mile_tracking_number:
  https://open.shopee.com/documents/v2/v2.first_mile.generate_and_bind_first_mile_tracking_number?module=96&type=1
- ✅ v2.first_mile.bind_courier_delivery_first_mile_tracking_number:
  https://open.shopee.com/documents/v2/v2.first_mile.bind_courier_delivery_first_mile_tracking_number?module=96&type=1
- ✅ v2.first_mile.unbind_first_mile_tracking_number_all:
  https://open.shopee.com/documents/v2/v2.first_mile.unbind_first_mile_tracking_number_all?module=96&type=1
- ✅ v2.first_mile.get_courier_delivery_detail:
  https://open.shopee.com/documents/v2/v2.first_mile.get_courier_delivery_detail?module=96&type=1
- ✅ v2.first_mile.get_courier_delivery_waybill:
  https://open.shopee.com/documents/v2/v2.first_mile.get_courier_delivery_waybill?module=96&type=1
- ✅ v2.first_mile.get_courier_delivery_tracking_number_list:
  https://open.shopee.com/documents/v2/v2.first_mile.get_courier_delivery_tracking_number_list?module=96&type=1
- ✅ v2.first_mile.cancel_courier_delivery_first_mile_tracking_number:
  https://open.shopee.com/documents/v2/v2.first_mile.cancel_courier_delivery_first_mile_tracking_number?module=96&type=1
- ✅ v2.first_mile.get_waybill_filelink:
  https://open.shopee.com/documents/v2/v2.first_mile.get_waybill_filelink?module=96&type=1

---

**Payment** (module_id: 97) · 包 `api/payment`

- ✅ v2.payment.get_escrow_detail:
  https://open.shopee.com/documents/v2/v2.payment.get_escrow_detail?module=97&type=1
- ✅ v2.payment.set_shop_installment_status:
  https://open.shopee.com/documents/v2/v2.payment.set_shop_installment_status?module=97&type=1
- ✅ v2.payment.get_shop_installment_status:
  https://open.shopee.com/documents/v2/v2.payment.get_shop_installment_status?module=97&type=1
- ✅ v2.payment.get_payout_detail:
  https://open.shopee.com/documents/v2/v2.payment.get_payout_detail?module=97&type=1
- ✅ v2.payment.set_item_installment_status:
  https://open.shopee.com/documents/v2/v2.payment.set_item_installment_status?module=97&type=1
- ✅ v2.payment.get_item_installment_status:
  https://open.shopee.com/documents/v2/v2.payment.get_item_installment_status?module=97&type=1
- ✅ v2.payment.get_payment_method_list:
  https://open.shopee.com/documents/v2/v2.payment.get_payment_method_list?module=97&type=1
- ✅ v2.payment.get_wallet_transaction_list:
  https://open.shopee.com/documents/v2/v2.payment.get_wallet_transaction_list?module=97&type=1
- ✅ v2.payment.get_escrow_list:
  https://open.shopee.com/documents/v2/v2.payment.get_escrow_list?module=97&type=1
- ✅ v2.payment.get_payout_info:
  https://open.shopee.com/documents/v2/v2.payment.get_payout_info?module=97&type=1
- ✅ v2.payment.get_billing_transaction_info:
  https://open.shopee.com/documents/v2/v2.payment.get_billing_transaction_info?module=97&type=1
- ✅ v2.payment.get_escrow_detail_batch:
  https://open.shopee.com/documents/v2/v2.payment.get_escrow_detail_batch?module=97&type=1
- ✅ v2.payment.generate_income_statement:
  https://open.shopee.com/documents/v2/v2.payment.generate_income_statement?module=97&type=1
- ✅ v2.payment.get_income_statement:
  https://open.shopee.com/documents/v2/v2.payment.get_income_statement?module=97&type=1
- ✅ v2.payment.generate_income_report:
  https://open.shopee.com/documents/v2/v2.payment.generate_income_report?module=97&type=1
- ✅ v2.payment.get_income_report:
  https://open.shopee.com/documents/v2/v2.payment.get_income_report?module=97&type=1
- ✅ v2.payment.get_income_overview:
  https://open.shopee.com/documents/v2/v2.payment.get_income_overview?module=97&type=1
- ✅ v2.payment.get_income_detail:
  https://open.shopee.com/documents/v2/v2.payment.get_income_detail?module=97&type=1

---

**Discount** (module_id: 99) · 包 `api/discount`

- ✅ v2.discount.add_discount:
  https://open.shopee.com/documents/v2/v2.discount.add_discount?module=99&type=1
- ✅ v2.discount.add_discount_item:
  https://open.shopee.com/documents/v2/v2.discount.add_discount_item?module=99&type=1
- ✅ v2.discount.delete_discount:
  https://open.shopee.com/documents/v2/v2.discount.delete_discount?module=99&type=1
- ✅ v2.discount.delete_discount_item:
  https://open.shopee.com/documents/v2/v2.discount.delete_discount_item?module=99&type=1
- ✅ v2.discount.get_discount:
  https://open.shopee.com/documents/v2/v2.discount.get_discount?module=99&type=1
- ✅ v2.discount.get_discount_list:
  https://open.shopee.com/documents/v2/v2.discount.get_discount_list?module=99&type=1
- ✅ v2.discount.update_discount:
  https://open.shopee.com/documents/v2/v2.discount.update_discount?module=99&type=1
- ✅ v2.discount.update_discount_item:
  https://open.shopee.com/documents/v2/v2.discount.update_discount_item?module=99&type=1
- ✅ v2.discount.end_discount:
  https://open.shopee.com/documents/v2/v2.discount.end_discount?module=99&type=1
- ✅ v2.discount.get_sip_discounts:
  https://open.shopee.com/documents/v2/v2.discount.get_sip_discounts?module=99&type=1
- ✅ v2.discount.set_sip_discount:
  https://open.shopee.com/documents/v2/v2.discount.set_sip_discount?module=99&type=1
- ✅ v2.discount.delete_sip_discount:
  https://open.shopee.com/documents/v2/v2.discount.delete_sip_discount?module=99&type=1

---

**Bundle Deal** (module_id: 110) · 包 `api/bundledeal`

- ✅ v2.bundle_deal.add_bundle_deal:
  https://open.shopee.com/documents/v2/v2.bundle_deal.add_bundle_deal?module=110&type=1
- ✅ v2.bundle_deal.add_bundle_deal_item:
  https://open.shopee.com/documents/v2/v2.bundle_deal.add_bundle_deal_item?module=110&type=1
- ✅ v2.bundle_deal.get_bundle_deal_list:
  https://open.shopee.com/documents/v2/v2.bundle_deal.get_bundle_deal_list?module=110&type=1
- ✅ v2.bundle_deal.get_bundle_deal:
  https://open.shopee.com/documents/v2/v2.bundle_deal.get_bundle_deal?module=110&type=1
- ✅ v2.bundle_deal.get_bundle_deal_item:
  https://open.shopee.com/documents/v2/v2.bundle_deal.get_bundle_deal_item?module=110&type=1
- ✅ v2.bundle_deal.update_bundle_deal:
  https://open.shopee.com/documents/v2/v2.bundle_deal.update_bundle_deal?module=110&type=1
- ✅ v2.bundle_deal.update_bundle_deal_item:
  https://open.shopee.com/documents/v2/v2.bundle_deal.update_bundle_deal_item?module=110&type=1
- ✅ v2.bundle_deal.end_bundle_deal:
  https://open.shopee.com/documents/v2/v2.bundle_deal.end_bundle_deal?module=110&type=1
- ✅ v2.bundle_deal.delete_bundle_deal:
  https://open.shopee.com/documents/v2/v2.bundle_deal.delete_bundle_deal?module=110&type=1
- ✅ v2.bundle_deal.delete_bundle_deal_item:
  https://open.shopee.com/documents/v2/v2.bundle_deal.delete_bundle_deal_item?module=110&type=1

---

**Add-On Deal** (module_id: 111) · 包 `api/addondeal`

- ✅ v2.add_on_deal.add_add_on_deal:
  https://open.shopee.com/documents/v2/v2.add_on_deal.add_add_on_deal?module=111&type=1
- ✅ v2.add_on_deal.add_add_on_deal_main_item:
  https://open.shopee.com/documents/v2/v2.add_on_deal.add_add_on_deal_main_item?module=111&type=1
- ✅ v2.add_on_deal.add_add_on_deal_sub_item:
  https://open.shopee.com/documents/v2/v2.add_on_deal.add_add_on_deal_sub_item?module=111&type=1
- ✅ v2.add_on_deal.delete_add_on_deal:
  https://open.shopee.com/documents/v2/v2.add_on_deal.delete_add_on_deal?module=111&type=1
- ✅ v2.add_on_deal.delete_add_on_deal_main_item:
  https://open.shopee.com/documents/v2/v2.add_on_deal.delete_add_on_deal_main_item?module=111&type=1
- ✅ v2.add_on_deal.delete_add_on_deal_sub_item:
  https://open.shopee.com/documents/v2/v2.add_on_deal.delete_add_on_deal_sub_item?module=111&type=1
- ✅ v2.add_on_deal.get_add_on_deal_list:
  https://open.shopee.com/documents/v2/v2.add_on_deal.get_add_on_deal_list?module=111&type=1
- ✅ v2.add_on_deal.get_add_on_deal:
  https://open.shopee.com/documents/v2/v2.add_on_deal.get_add_on_deal?module=111&type=1
- ✅ v2.add_on_deal.get_add_on_deal_main_item:
  https://open.shopee.com/documents/v2/v2.add_on_deal.get_add_on_deal_main_item?module=111&type=1
- ✅ v2.add_on_deal.get_add_on_deal_sub_item:
  https://open.shopee.com/documents/v2/v2.add_on_deal.get_add_on_deal_sub_item?module=111&type=1
- ✅ v2.add_on_deal.update_add_on_deal:
  https://open.shopee.com/documents/v2/v2.add_on_deal.update_add_on_deal?module=111&type=1
- ✅ v2.add_on_deal.update_add_on_deal_main_item:
  https://open.shopee.com/documents/v2/v2.add_on_deal.update_add_on_deal_main_item?module=111&type=1
- ✅ v2.add_on_deal.update_add_on_deal_sub_item:
  https://open.shopee.com/documents/v2/v2.add_on_deal.update_add_on_deal_sub_item?module=111&type=1
- ✅ v2.add_on_deal.end_add_on_deal:
  https://open.shopee.com/documents/v2/v2.add_on_deal.end_add_on_deal?module=111&type=1

---

**Voucher** (module_id: 112) · 包 `api/voucher`

- ✅ v2.voucher.add_voucher:
  https://open.shopee.com/documents/v2/v2.voucher.add_voucher?module=112&type=1
- ✅ v2.voucher.delete_voucher:
  https://open.shopee.com/documents/v2/v2.voucher.delete_voucher?module=112&type=1
- ✅ v2.voucher.end_voucher:
  https://open.shopee.com/documents/v2/v2.voucher.end_voucher?module=112&type=1
- ✅ v2.voucher.update_voucher:
  https://open.shopee.com/documents/v2/v2.voucher.update_voucher?module=112&type=1
- ✅ v2.voucher.get_voucher:
  https://open.shopee.com/documents/v2/v2.voucher.get_voucher?module=112&type=1
- ✅ v2.voucher.get_voucher_list:
  https://open.shopee.com/documents/v2/v2.voucher.get_voucher_list?module=112&type=1

---

**ShopFlashSale** (module_id: 123) · 包 `api/shopflashsale`

- ✅ v2.shop_flash_sale.get_time_slot_id:
  https://open.shopee.com/documents/v2/v2.shop_flash_sale.get_time_slot_id?module=123&type=1
- ✅ v2.shop_flash_sale.create_shop_flash_sale:
  https://open.shopee.com/documents/v2/v2.shop_flash_sale.create_shop_flash_sale?module=123&type=1
- ✅ v2.shop_flash_sale.get_item_criteria:
  https://open.shopee.com/documents/v2/v2.shop_flash_sale.get_item_criteria?module=123&type=1
- ✅ v2.shop_flash_sale.add_shop_flash_sale_items:
  https://open.shopee.com/documents/v2/v2.shop_flash_sale.add_shop_flash_sale_items?module=123&type=1
- ✅ v2.shop_flash_sale.get_shop_flash_sale_list:
  https://open.shopee.com/documents/v2/v2.shop_flash_sale.get_shop_flash_sale_list?module=123&type=1
- ✅ v2.shop_flash_sale.get_shop_flash_sale:
  https://open.shopee.com/documents/v2/v2.shop_flash_sale.get_shop_flash_sale?module=123&type=1
- ✅ v2.shop_flash_sale.get_shop_flash_sale_items:
  https://open.shopee.com/documents/v2/v2.shop_flash_sale.get_shop_flash_sale_items?module=123&type=1
- ✅ v2.shop_flash_sale.update_shop_flash_sale:
  https://open.shopee.com/documents/v2/v2.shop_flash_sale.update_shop_flash_sale?module=123&type=1
- ✅ v2.shop_flash_sale.update_shop_flash_sale_items:
  https://open.shopee.com/documents/v2/v2.shop_flash_sale.update_shop_flash_sale_items?module=123&type=1
- ✅ v2.shop_flash_sale.delete_shop_flash_sale:
  https://open.shopee.com/documents/v2/v2.shop_flash_sale.delete_shop_flash_sale?module=123&type=1
- ✅ v2.shop_flash_sale.delete_shop_flash_sale_items:
  https://open.shopee.com/documents/v2/v2.shop_flash_sale.delete_shop_flash_sale_items?module=123&type=1

---

**Follow Prize** (module_id: 113) · 包 `api/followprize`

- ✅ v2.follow_prize.add_follow_prize:
  https://open.shopee.com/documents/v2/v2.follow_prize.add_follow_prize?module=113&type=1
- ✅ v2.follow_prize.delete_follow_prize:
  https://open.shopee.com/documents/v2/v2.follow_prize.delete_follow_prize?module=113&type=1
- ✅ v2.follow_prize.end_follow_prize:
  https://open.shopee.com/documents/v2/v2.follow_prize.end_follow_prize?module=113&type=1
- ✅ v2.follow_prize.update_follow_prize:
  https://open.shopee.com/documents/v2/v2.follow_prize.update_follow_prize?module=113&type=1
- ✅ v2.follow_prize.get_follow_prize_detail:
  https://open.shopee.com/documents/v2/v2.follow_prize.get_follow_prize_detail?module=113&type=1
- ✅ v2.follow_prize.get_follow_prize_list:
  https://open.shopee.com/documents/v2/v2.follow_prize.get_follow_prize_list?module=113&type=1

---

**TopPicks** (module_id: 100) · 包 `api/toppicks`

- ✅ v2.top_picks.get_top_picks_list:
  https://open.shopee.com/documents/v2/v2.top_picks.get_top_picks_list?module=100&type=1
- ✅ v2.top_picks.add_top_picks:
  https://open.shopee.com/documents/v2/v2.top_picks.add_top_picks?module=100&type=1
- ✅ v2.top_picks.update_top_picks:
  https://open.shopee.com/documents/v2/v2.top_picks.update_top_picks?module=100&type=1
- ✅ v2.top_picks.delete_top_picks:
  https://open.shopee.com/documents/v2/v2.top_picks.delete_top_picks?module=100&type=1

---

**ShopCategory** (module_id: 101) · 包 `api/shopcategory`

- ✅ v2.shop_category.add_shop_category:
  https://open.shopee.com/documents/v2/v2.shop_category.add_shop_category?module=101&type=1
- ✅ v2.shop_category.get_shop_category_list:
  https://open.shopee.com/documents/v2/v2.shop_category.get_shop_category_list?module=101&type=1
- ✅ v2.shop_category.delete_shop_category:
  https://open.shopee.com/documents/v2/v2.shop_category.delete_shop_category?module=101&type=1
- ✅ v2.shop_category.update_shop_category:
  https://open.shopee.com/documents/v2/v2.shop_category.update_shop_category?module=101&type=1
- ✅ v2.shop_category.add_item_list:
  https://open.shopee.com/documents/v2/v2.shop_category.add_item_list?module=101&type=1
- ✅ v2.shop_category.get_item_list:
  https://open.shopee.com/documents/v2/v2.shop_category.get_item_list?module=101&type=1
- ✅ v2.shop_category.delete_item_list:
  https://open.shopee.com/documents/v2/v2.shop_category.delete_item_list?module=101&type=1

---

**Returns** (module_id: 102) · 包 `api/returns`

- ✅ v2.returns.get_return_list:
  https://open.shopee.com/documents/v2/v2.returns.get_return_list?module=102&type=1
- ✅ v2.returns.get_return_detail:
  https://open.shopee.com/documents/v2/v2.returns.get_return_detail?module=102&type=1
- ✅ v2.returns.confirm:
  https://open.shopee.com/documents/v2/v2.returns.confirm?module=102&type=1
- ✅ v2.returns.dispute:
  https://open.shopee.com/documents/v2/v2.returns.dispute?module=102&type=1
- ✅ v2.returns.get_available_solutions:
  https://open.shopee.com/documents/v2/v2.returns.get_available_solutions?module=102&type=1
- ✅ v2.returns.offer:
  https://open.shopee.com/documents/v2/v2.returns.offer?module=102&type=1
- ✅ v2.returns.accept_offer:
  https://open.shopee.com/documents/v2/v2.returns.accept_offer?module=102&type=1
- ✅ v2.returns.convert_image:
  https://open.shopee.com/documents/v2/v2.returns.convert_image?module=102&type=1
- ✅ v2.returns.upload_proof:
  https://open.shopee.com/documents/v2/v2.returns.upload_proof?module=102&type=1
- ✅ v2.returns.query_proof:
  https://open.shopee.com/documents/v2/v2.returns.query_proof?module=102&type=1
- ✅ v2.returns.get_return_dispute_reason:
  https://open.shopee.com/documents/v2/v2.returns.get_return_dispute_reason?module=102&type=1
- ✅ v2.returns.cancel_dispute:
  https://open.shopee.com/documents/v2/v2.returns.cancel_dispute?module=102&type=1
- ✅ v2.returns.get_shipping_carrier:
  https://open.shopee.com/documents/v2/v2.returns.get_shipping_carrier?module=102&type=1
- ✅ v2.returns.upload_shipping_proof:
  https://open.shopee.com/documents/v2/v2.returns.upload_shipping_proof?module=102&type=1
- ✅ v2.returns.get_reverse_tracking_info:
  https://open.shopee.com/documents/v2/v2.returns.get_reverse_tracking_info?module=102&type=1

---

**AccountHealth** (module_id: 103) · 包 `api/accounthealth`

- ✅ v2.account_health.get_shop_performance:
  https://open.shopee.com/documents/v2/v2.account_health.get_shop_performance?module=103&type=1
- ✅ v2.account_health.get_metric_source_detail:
  https://open.shopee.com/documents/v2/v2.account_health.get_metric_source_detail?module=103&type=1
- ✅ v2.account_health.get_penalty_point_history:
  https://open.shopee.com/documents/v2/v2.account_health.get_penalty_point_history?module=103&type=1
- ✅ v2.account_health.get_punishment_history:
  https://open.shopee.com/documents/v2/v2.account_health.get_punishment_history?module=103&type=1
- ✅ v2.account_health.get_listings_with_issues:
  https://open.shopee.com/documents/v2/v2.account_health.get_listings_with_issues?module=103&type=1
- ✅ v2.account_health.get_late_orders:
  https://open.shopee.com/documents/v2/v2.account_health.get_late_orders?module=103&type=1

---

**Chat** (module_id: 109) · 包 `api/chat`

- ✅ v2.sellerchat.get_message:
  https://open.shopee.com/documents/v2/v2.sellerchat.get_message?module=109&type=1
- ✅ v2.sellerchat.send_message:
  https://open.shopee.com/documents/v2/v2.sellerchat.send_message?module=109&type=1
- ✅ v2.sellerchat.get_conversation_list:
  https://open.shopee.com/documents/v2/v2.sellerchat.get_conversation_list?module=109&type=1
- ✅ v2.sellerchat.get_one_conversation:
  https://open.shopee.com/documents/v2/v2.sellerchat.get_one_conversation?module=109&type=1
- ✅ v2.sellerchat.delete_conversation:
  https://open.shopee.com/documents/v2/v2.sellerchat.delete_conversation?module=109&type=1
- ✅ v2.sellerchat.get_unread_conversation_count:
  https://open.shopee.com/documents/v2/v2.sellerchat.get_unread_conversation_count?module=109&type=1
- ✅ v2.sellerchat.pin_conversation:
  https://open.shopee.com/documents/v2/v2.sellerchat.pin_conversation?module=109&type=1
- ✅ v2.sellerchat.unpin_conversation:
  https://open.shopee.com/documents/v2/v2.sellerchat.unpin_conversation?module=109&type=1
- ✅ v2.sellerchat.read_conversation:
  https://open.shopee.com/documents/v2/v2.sellerchat.read_conversation?module=109&type=1
- ✅ v2.sellerchat.unread_conversation:
  https://open.shopee.com/documents/v2/v2.sellerchat.unread_conversation?module=109&type=1
- ✅ v2.sellerchat.upload_image:
  https://open.shopee.com/documents/v2/v2.sellerchat.upload_image?module=109&type=1
- ✅ v2.sellerchat.send_autoreply_message:
  https://open.shopee.com/documents/v2/v2.sellerchat.send_autoreply_message?module=109&type=1
- ✅ v2.sellerchat.mute_conversation:
  https://open.shopee.com/documents/v2/v2.sellerchat.mute_conversation?module=109&type=1
- ✅ v2.sellerchat.unmute_conversation:
  https://open.shopee.com/documents/v2/v2.sellerchat.unmute_conversation?module=109&type=1
- ✅ v2.sellerchat.delete_message:
  https://open.shopee.com/documents/v2/v2.sellerchat.delete_message?module=109&type=1
- ✅ v2.sellerchat.upload_video:
  https://open.shopee.com/documents/v2/v2.sellerchat.upload_video?module=109&type=1
- ✅ v2.sellerchat.get_video_upload_result:
  https://open.shopee.com/documents/v2/v2.sellerchat.get_video_upload_result?module=109&type=1
- ✅ v2.sellerchat.get_csat_msg_details:
  https://open.shopee.com/documents/v2/v2.sellerchat.get_csat_msg_details?module=109&type=1

---

**Ads** (module_id: 117) · 包 `api/ads`

- ✅ v2.ads.get_total_balance:
  https://open.shopee.com/documents/v2/v2.ads.get_total_balance?module=117&type=1
- ✅ v2.ads.get_shop_toggle_info:
  https://open.shopee.com/documents/v2/v2.ads.get_shop_toggle_info?module=117&type=1
- ✅ v2.ads.get_recommended_keyword_list:
  https://open.shopee.com/documents/v2/v2.ads.get_recommended_keyword_list?module=117&type=1
- ✅ v2.ads.get_recommended_item_list:
  https://open.shopee.com/documents/v2/v2.ads.get_recommended_item_list?module=117&type=1
- ✅ v2.ads.get_all_cpc_ads_hourly_performance:
  https://open.shopee.com/documents/v2/v2.ads.get_all_cpc_ads_hourly_performance?module=117&type=1
- ✅ v2.ads.get_all_cpc_ads_daily_performance:
  https://open.shopee.com/documents/v2/v2.ads.get_all_cpc_ads_daily_performance?module=117&type=1
- ~~(coming offline soon, docs removed 2026-11, not implemented) v2.ads.create_auto_product_ads:
  https://open.shopee.com/documents/v2/v2.ads.create_auto_product_ads?module=117&type=1~~
- ~~(coming offline soon, docs removed 2026-11, not implemented) v2.ads.edit_auto_product_ads:
  https://open.shopee.com/documents/v2/v2.ads.edit_auto_product_ads?module=117&type=1~~
- ✅ v2.ads.get_product_campaign_daily_performance:
  https://open.shopee.com/documents/v2/v2.ads.get_product_campaign_daily_performance?module=117&type=1
- ✅ v2.ads.get_product_campaign_hourly_performance:
  https://open.shopee.com/documents/v2/v2.ads.get_product_campaign_hourly_performance?module=117&type=1
- ✅ v2.ads.get_product_level_campaign_id_list:
  https://open.shopee.com/documents/v2/v2.ads.get_product_level_campaign_id_list?module=117&type=1
- ✅ v2.ads.get_product_level_campaign_setting_info:
  https://open.shopee.com/documents/v2/v2.ads.get_product_level_campaign_setting_info?module=117&type=1
- ✅ v2.ads.create_manual_product_ads:
  https://open.shopee.com/documents/v2/v2.ads.create_manual_product_ads?module=117&type=1
- ✅ v2.ads.edit_manual_product_ad_keywords:
  https://open.shopee.com/documents/v2/v2.ads.edit_manual_product_ad_keywords?module=117&type=1
- ✅ v2.ads.edit_manual_product_ads:
  https://open.shopee.com/documents/v2/v2.ads.edit_manual_product_ads?module=117&type=1
- ✅ v2.ads.get_create_product_ad_budget_suggestion:
  https://open.shopee.com/documents/v2/v2.ads.get_create_product_ad_budget_suggestion?module=117&type=1
- ✅ v2.ads.get_product_recommended_roi_target:
  https://open.shopee.com/documents/v2/v2.ads.get_product_recommended_roi_target?module=117&type=1
- ✅ v2.ads.get_ads_fácil_shop_rate:
  https://open.shopee.com/documents/v2/v2.ads.get_ads_f?module=117&type=1
- ✅ v2.ads.check_create_gms_product_campaign_eligibility:
  https://open.shopee.com/documents/v2/v2.ads.check_create_gms_product_campaign_eligibility?module=117&type=1
- ✅ v2.ads.create_gms_product_campaign:
  https://open.shopee.com/documents/v2/v2.ads.create_gms_product_campaign?module=117&type=1
- ✅ v2.ads.edit_gms_product_campaign:
  https://open.shopee.com/documents/v2/v2.ads.edit_gms_product_campaign?module=117&type=1
- ✅ v2.ads.list_gms_user_deleted_item:
  https://open.shopee.com/documents/v2/v2.ads.list_gms_user_deleted_item?module=117&type=1
- ✅ v2.ads.edit_gms_item_product_campaign:
  https://open.shopee.com/documents/v2/v2.ads.edit_gms_item_product_campaign?module=117&type=1
- ✅ v2.ads.get_gms_campaign_performance:
  https://open.shopee.com/documents/v2/v2.ads.get_gms_campaign_performance?module=117&type=1
- ✅ v2.ads.get_gms_item_performance:
  https://open.shopee.com/documents/v2/v2.ads.get_gms_item_performance?module=117&type=1

---

**Public** (module_id: 104) · 包 `api/publicapi`

- ✅ v2.public.get_shops_by_partner:
  https://open.shopee.com/documents/v2/v2.public.get_shops_by_partner?module=104&type=1
- ✅ v2.public.get_merchants_by_partner:
  https://open.shopee.com/documents/v2/v2.public.get_merchants_by_partner?module=104&type=1
- ✅ v2.public.get_access_token:
  https://open.shopee.com/documents/v2/v2.public.get_access_token?module=104&type=1
- ✅ v2.public.refresh_access_token:
  https://open.shopee.com/documents/v2/v2.public.refresh_access_token?module=104&type=1
- ✅ v2.public.get_token_by_resend_code:
  https://open.shopee.com/documents/v2/v2.public.get_token_by_resend_code?module=104&type=1
- ✅ v2.public.get_shopee_ip_ranges:
  https://open.shopee.com/documents/v2/v2.public.get_shopee_ip_ranges?module=104&type=1

---

**Push** (module_id: 105) · 包 `api/push`

- ✅ v2.push.set_app_push_config:
  https://open.shopee.com/documents/v2/v2.push.set_app_push_config?module=105&type=1
- ✅ v2.push.get_app_push_config:
  https://open.shopee.com/documents/v2/v2.push.get_app_push_config?module=105&type=1
- ✅ v2.push.get_lost_push_message:
  https://open.shopee.com/documents/v2/v2.push.get_lost_push_message?module=105&type=1
- ✅ v2.push.confirm_consumed_lost_push_message:
  https://open.shopee.com/documents/v2/v2.push.confirm_consumed_lost_push_message?module=105&type=1

---

**SBS** (module_id: 124) · 包 `api/sbs`

- ✅ v2.sbs.get_bound_whs_info:
  https://open.shopee.com/documents/v2/v2.sbs.get_bound_whs_info?module=124&type=1
- ✅ v2.sbs.get_current_inventory:
  https://open.shopee.com/documents/v2/v2.sbs.get_current_inventory?module=124&type=1
- ✅ v2.sbs.get_expiry_report:
  https://open.shopee.com/documents/v2/v2.sbs.get_expiry_report?module=124&type=1
- ✅ v2.sbs.get_stock_aging:
  https://open.shopee.com/documents/v2/v2.sbs.get_stock_aging?module=124&type=1
- ✅ v2.sbs.get_stock_movement:
  https://open.shopee.com/documents/v2/v2.sbs.get_stock_movement?module=124&type=1
- ✅ v2.sbs.get_fulfillment_mapping_inventory_list:
  https://open.shopee.com/documents/v2/v2.sbs.get_fulfillment_mapping_inventory_list?module=124&type=1

---

**FBS** (module_id: 126) · 包 `api/fbs`

- ✅ v2.fbs.query_br_shop_enrollment_status:
  https://open.shopee.com/documents/v2/v2.fbs.query_br_shop_enrollment_status?module=126&type=1
- ✅ v2.fbs.query_br_shop_invoice_error:
  https://open.shopee.com/documents/v2/v2.fbs.query_br_shop_invoice_error?module=126&type=1
- ✅ v2.fbs.query_br_shop_block_status:
  https://open.shopee.com/documents/v2/v2.fbs.query_br_shop_block_status?module=126&type=1
- ✅ v2.fbs.query_br_sku_block_status:
  https://open.shopee.com/documents/v2/v2.fbs.query_br_sku_block_status?module=126&type=1

---

**Livestream** (module_id: 125) · 包 `api/livestream`

- ✅ v2.livestream.upload_image:
  https://open.shopee.com/documents/v2/v2.livestream.upload_image?module=125&type=1
- ✅ v2.livestream.create_session:
  https://open.shopee.com/documents/v2/v2.livestream.create_session?module=125&type=1
- ✅ v2.livestream.update_session:
  https://open.shopee.com/documents/v2/v2.livestream.update_session?module=125&type=1
- ✅ v2.livestream.start_session:
  https://open.shopee.com/documents/v2/v2.livestream.start_session?module=125&type=1
- ✅ v2.livestream.end_session:
  https://open.shopee.com/documents/v2/v2.livestream.end_session?module=125&type=1
- ✅ v2.livestream.get_session_detail:
  https://open.shopee.com/documents/v2/v2.livestream.get_session_detail?module=125&type=1
- ✅ v2.livestream.add_item_list:
  https://open.shopee.com/documents/v2/v2.livestream.add_item_list?module=125&type=1
- ✅ v2.livestream.delete_item_list:
  https://open.shopee.com/documents/v2/v2.livestream.delete_item_list?module=125&type=1
- ✅ v2.livestream.update_item_list:
  https://open.shopee.com/documents/v2/v2.livestream.update_item_list?module=125&type=1
- ✅ v2.livestream.get_item_count:
  https://open.shopee.com/documents/v2/v2.livestream.get_item_count?module=125&type=1
- ✅ v2.livestream.get_item_list:
  https://open.shopee.com/documents/v2/v2.livestream.get_item_list?module=125&type=1
- ✅ v2.livestream.update_show_item:
  https://open.shopee.com/documents/v2/v2.livestream.update_show_item?module=125&type=1
- ✅ v2.livestream.delete_show_item:
  https://open.shopee.com/documents/v2/v2.livestream.delete_show_item?module=125&type=1
- ✅ v2.livestream.get_show_item:
  https://open.shopee.com/documents/v2/v2.livestream.get_show_item?module=125&type=1
- ✅ v2.livestream.get_like_item_list:
  https://open.shopee.com/documents/v2/v2.livestream.get_like_item_list?module=125&type=1
- ✅ v2.livestream.get_recent_item_list:
  https://open.shopee.com/documents/v2/v2.livestream.get_recent_item_list?module=125&type=1
- ✅ v2.livestream.get_item_set_list:
  https://open.shopee.com/documents/v2/v2.livestream.get_item_set_list?module=125&type=1
- ✅ v2.livestream.get_item_set_item_list:
  https://open.shopee.com/documents/v2/v2.livestream.get_item_set_item_list?module=125&type=1
- ✅ v2.livestream.apply_item_set:
  https://open.shopee.com/documents/v2/v2.livestream.apply_item_set?module=125&type=1
- ✅ v2.livestream.get_session_metric:
  https://open.shopee.com/documents/v2/v2.livestream.get_session_metric?module=125&type=1
- ✅ v2.livestream.get_session_item_metric:
  https://open.shopee.com/documents/v2/v2.livestream.get_session_item_metric?module=125&type=1
- ✅ v2.livestream.get_latest_comment_list:
  https://open.shopee.com/documents/v2/v2.livestream.get_latest_comment_list?module=125&type=1
- ✅ v2.livestream.post_comment:
  https://open.shopee.com/documents/v2/v2.livestream.post_comment?module=125&type=1
- ✅ v2.livestream.ban_user_comment:
  https://open.shopee.com/documents/v2/v2.livestream.ban_user_comment?module=125&type=1
- ✅ v2.livestream.unban_user_comment:
  https://open.shopee.com/documents/v2/v2.livestream.unban_user_comment?module=125&type=1

---

**Installation** (module_id: 138) · 包 `api/installation`

- ✅ v2.installation.receive_installation_order:
  https://open.shopee.com/documents/v2/v2.installation.receive_installation_order?module=138&type=1
- ✅ v2.installation.validate_installation_otp_code:
  https://open.shopee.com/documents/v2/v2.installation.validate_installation_otp_code?module=138&type=1

---

**BrandPortal** (module_id: 139) · 包 `api/brandportal`

- ✅ v2.principal.get_shop_sales_performance_detail:
  https://open.shopee.com/documents/v2/v2.principal.get_shop_sales_performance_detail?module=139&type=1
- ✅ v2.principal.get_principal_sales_performance_detail:
  https://open.shopee.com/documents/v2/v2.principal.get_principal_sales_performance_detail?module=139&type=1
- ✅ v2.principal.get_shop_affiliate_performance:
  https://open.shopee.com/documents/v2/v2.principal.get_shop_affiliate_performance?module=139&type=1
- ✅ v2.principal.get_principal_affiliate_performance:
  https://open.shopee.com/documents/v2/v2.principal.get_principal_affiliate_performance?module=139&type=1
- ✅ v2.principal.get_content_affiliate_performance:
  https://open.shopee.com/documents/v2/v2.principal.get_content_affiliate_performance?module=139&type=1
- ✅ v2.principal.get_shop_livestream_performance:
  https://open.shopee.com/documents/v2/v2.principal.get_shop_livestream_performance?module=139&type=1
- ✅ v2.principal.get_principal_livestream_performance:
  https://open.shopee.com/documents/v2/v2.principal.get_principal_livestream_performance?module=139&type=1
- ✅ v2.principal.get_session_livestream_performance:
  https://open.shopee.com/documents/v2/v2.principal.get_session_livestream_performance?module=139&type=1
- ✅ v2.principal.get_shop_video_performance:
  https://open.shopee.com/documents/v2/v2.principal.get_shop_video_performance?module=139&type=1
- ✅ v2.principal.get_principal_video_performance:
  https://open.shopee.com/documents/v2/v2.principal.get_principal_video_performance?module=139&type=1
- ✅ v2.principal.get_clip_video_performance:
  https://open.shopee.com/documents/v2/v2.principal.get_clip_video_performance?module=139&type=1

---

**Buybox** (module_id: 140)

- ~~(docs removed from open.shopee.com 2026-11, not implemented) v2.buybox.get_buybox_models_by_shop_id（only for BR now）:
  https://open.shopee.com/documents/v2/v2.buybox.get_buybox_models_by_shop_id?module=140&type=1~~
- ~~(docs removed from open.shopee.com 2026-11, not implemented) v2.buybox.get_buybox_models_by_model_id（only for BR now）:
  https://open.shopee.com/documents/v2/v2.buybox.get_buybox_models_by_model_id?module=140&type=1~~
- ~~(docs removed from open.shopee.com 2026-11, not implemented) v2.buybox.get_buybox_shop_performance（only for BR now）:
  https://open.shopee.com/documents/v2/v2.buybox.get_buybox_shop_performance?module=140&type=1~~
- ~~(docs removed from open.shopee.com 2026-11, not implemented) v2.buybox.get_buybox_model_performance（only for BR now）:
  https://open.shopee.com/documents/v2/v2.buybox.get_buybox_model_performance?module=140&type=1~~
- ~~(docs removed from open.shopee.com 2026-11, not implemented) v2.buybox.update_buybox_model_enrollment（only for BR now）:
  https://open.shopee.com/documents/v2/v2.buybox.update_buybox_model_enrollment?module=140&type=1~~

---

**BusinessInsights** (module_id: 141)

- ~~(docs removed from open.shopee.com 2026-11, not implemented) v2.business_insights.get_marketing_hot_listing（only BR now）:
  https://open.shopee.com/documents/v2/v2.business_insights.get_marketing_hot_listing?module=141&type=1~~

---

## 推送机制列表

**Product Push**（category_id: 1000）

- ✅ reserved_stock_change_push: https://open.shopee.com/push-mechanism/5
- ✅ video_upload_push: https://open.shopee.com/push-mechanism/11
- ✅ brand_register_result: https://open.shopee.com/push-mechanism/13
- ✅ violation_item_push: https://open.shopee.com/push-mechanism/18
- ✅ item_price_update_push: https://open.shopee.com/push-mechanism/25
- ✅ item_scheduled_publish_failed_push: https://open.shopee.com/push-mechanism/30
- ✅ v2.ssp_update_push: https://open.shopee.com/push-mechanism/45

---

**Order Push**（category_id: 1001）

- ✅ order_status_push: https://open.shopee.com/push-mechanism/1
- ✅ order_trackingno_push: https://open.shopee.com/push-mechanism/2
- ✅ shipping_document_status_push: https://open.shopee.com/push-mechanism/17
- ✅ booking_status_push: https://open.shopee.com/push-mechanism/26
- ✅ booking_trackingno_push: https://open.shopee.com/push-mechanism/27
- ✅ booking_shipping_document_status_push: https://open.shopee.com/push-mechanism/28
- ✅ package_fulfillment_status_push: https://open.shopee.com/push-mechanism/33
- ✅ courier_delivery_binding_status_push: https://open.shopee.com/push-mechanism/34
- ✅ package_info_push: https://open.shopee.com/push-mechanism/44

---

**Return Push**（category_id: 2078）

- ✅ return_updates_push: https://open.shopee.com/push-mechanism/32

---

**Marketing Push**（category_id: 1002）

- ✅ item_promotion_push: https://open.shopee.com/push-mechanism/6
- ✅ promotion_update_push: https://open.shopee.com/push-mechanism/7

---

**Shopee Push**（category_id: 1003）

- ✅ shopee_updates: https://open.shopee.com/push-mechanism/3
- ✅ open_api_authorization_expiry: https://open.shopee.com/push-mechanism/12
- ✅ shop_authorization_push: https://open.shopee.com/push-mechanism/15
- ✅ shop_authorization_canceled_push: https://open.shopee.com/push-mechanism/16
- ✅ shop_penalty_update_push: https://open.shopee.com/push-mechanism/31
- ✅ video_upload_result_push: https://open.shopee.com/push-mechanism/43

---

**Webchat Push**（category_id: 1004）

- ✅ webchat_push: https://open.shopee.com/push-mechanism/10

---

**Consignment Service Push**（category_id: 2063）

- ✅ inbound_status_push: https://open.shopee.com/push-mechanism/20
- ✅ supplier_create_product_push: https://open.shopee.com/push-mechanism/22
- ✅ supplier_prouduct_review_result_push: https://open.shopee.com/push-mechanism/23
- ✅ purchase_order_Push: https://open.shopee.com/push-mechanism/24

---

**Fulfillment by Shopee Push**（category_id: 2085）

- ✅ fbs_sellable_stock: https://open.shopee.com/push-mechanism/36
- ✅ fbs_br_invoice_error_push: https://open.shopee.com/push-mechanism/38
- ✅ fbs_br_block_shop_push: https://open.shopee.com/push-mechanism/39
- ✅ fbs_br_block_sku_push: https://open.shopee.com/push-mechanism/40
- ✅ fbs_br_invoice_issued_push: https://open.shopee.com/push-mechanism/41

---








