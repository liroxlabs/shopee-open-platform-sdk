package io.github.liroxlabs.shopee.api.product;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import io.github.liroxlabs.shopee.api.product.enums.ItemStatus;
import io.github.liroxlabs.shopee.api.product.model.request.AddItemRequest;
import io.github.liroxlabs.shopee.api.product.model.response.AddItemResult;
import io.github.liroxlabs.shopee.api.product.model.request.BatchAddItemRequest;
import io.github.liroxlabs.shopee.api.product.model.request.BcrsSettingEntry;
import io.github.liroxlabs.shopee.api.product.model.request.BatchPublishItemToOutletShopRequest;
import io.github.liroxlabs.shopee.api.product.model.request.BatchUpdateOutletPriceRequest;
import io.github.liroxlabs.shopee.api.product.model.request.BatchUpdateOutletStockRequest;
import io.github.liroxlabs.shopee.api.product.model.response.BatchTaskIdResult;
import io.github.liroxlabs.shopee.api.product.model.request.CertificationAttributeEntry;
import io.github.liroxlabs.shopee.api.product.model.request.CertificationAttributeValueEntry;
import io.github.liroxlabs.shopee.api.product.model.request.GenerateKitImageRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GenerateKitImageResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemContentDiagnosisResultRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemContentDiagnosisResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemListByContentDiagnosisRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemListByContentDiagnosisResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetMartItemByOutletItemIdRequest;
import io.github.liroxlabs.shopee.api.product.model.request.GetMartItemMappingByIdRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetMartItemMappingResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemTenureInfoRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemTenureInfoResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetProductCertificationRuleRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetProductCertificationRuleResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetSizeChartDetailRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetSizeChartDetailResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetSizeChartListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetSizeChartListResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetSspDetailRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetSspDetailResult;
import io.github.liroxlabs.shopee.api.product.model.response.GetSspRecommendationResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetVariationsRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetVariationsResult;
import io.github.liroxlabs.shopee.api.product.model.request.LinkItemToSspRequest;
import io.github.liroxlabs.shopee.api.product.model.request.ModelCsspPairEntry;
import io.github.liroxlabs.shopee.api.product.model.request.ModelDimensionEntry;
import io.github.liroxlabs.shopee.api.product.model.request.ModelPreOrderEntry;
import io.github.liroxlabs.shopee.api.product.model.request.PublishItemToOutletShopRequest;
import io.github.liroxlabs.shopee.api.product.model.request.SellerStockEntry;
import io.github.liroxlabs.shopee.api.product.model.request.SearchSspListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.SearchSspListResult;
import io.github.liroxlabs.shopee.api.product.model.response.SspInfoEntry;
import io.github.liroxlabs.shopee.api.product.model.request.UnlinkItemFromSspRequest;
import io.github.liroxlabs.shopee.api.product.model.request.UpdateItemRequest;
import io.github.liroxlabs.shopee.api.product.model.response.UpdateItemResult;
import io.github.liroxlabs.shopee.api.product.model.request.KitImageComponentEntry;
import io.github.liroxlabs.shopee.api.product.model.request.SearchAttributeValueListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.SearchAttributeValueListResult;
import io.github.liroxlabs.shopee.api.product.model.request.SearchUnpackagedModelListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.SearchUnpackagedModelListResult;
import io.github.liroxlabs.shopee.api.product.model.request.SetItemTenureInfoRequest;
import io.github.liroxlabs.shopee.api.product.model.response.SetItemTenureInfoResult;
import io.github.liroxlabs.shopee.api.product.model.request.AddKitItemRequest;
import io.github.liroxlabs.shopee.api.product.model.response.AddKitItemResult;
import io.github.liroxlabs.shopee.api.product.model.request.AddModelEntry;
import io.github.liroxlabs.shopee.api.product.model.request.AddModelRequest;
import io.github.liroxlabs.shopee.api.product.model.response.AddModelResult;
import io.github.liroxlabs.shopee.api.product.model.request.BrandProductImage;
import io.github.liroxlabs.shopee.api.product.model.request.BoostItemRequest;
import io.github.liroxlabs.shopee.api.product.model.response.BoostItemResult;
import io.github.liroxlabs.shopee.api.product.model.request.DeleteModelRequest;
import io.github.liroxlabs.shopee.api.product.model.request.GetAitemByPitemIdRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetAitemByPitemIdResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetAllVehicleListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetAllVehicleListResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetAttributeTreeRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetAttributeTreeResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetBatchTaskResultRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetBatchTaskResultResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemBaseInfoRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemBaseInfoResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemPromotionRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemPromotionResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetKitItemInfoRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetKitItemInfoResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetKitItemLimitRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetKitItemLimitResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetModelListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetModelListResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemViolationInfoRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemViolationInfoResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetRecommendAttributeRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetRecommendAttributeResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetVehicleListByCompatibilityDetailRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetVehicleListByCompatibilityDetailResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetWeightRecommendationRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetWeightRecommendationResult;
import io.github.liroxlabs.shopee.api.product.model.request.InitTierVariationRequest;
import io.github.liroxlabs.shopee.api.product.model.response.InitTierVariationResult;
import io.github.liroxlabs.shopee.api.product.model.request.KitComponentEntry;
import io.github.liroxlabs.shopee.api.product.model.request.KitImageEntry;
import io.github.liroxlabs.shopee.api.product.model.request.KitItemSetting;
import io.github.liroxlabs.shopee.api.product.model.request.KitModelEntry;
import io.github.liroxlabs.shopee.api.product.model.request.KitSyncSetting;
import io.github.liroxlabs.shopee.api.product.model.request.RegisterBrandRequest;
import io.github.liroxlabs.shopee.api.product.model.response.RegisterBrandResult;
import io.github.liroxlabs.shopee.api.product.model.request.TierVariationEntry;
import io.github.liroxlabs.shopee.api.product.model.request.UpdateKitItemRequest;
import io.github.liroxlabs.shopee.api.product.model.request.UpdateModelEntry;
import io.github.liroxlabs.shopee.api.product.model.request.UpdateModelRequest;
import io.github.liroxlabs.shopee.api.product.model.request.UpdateTierVariationRequest;
import io.github.liroxlabs.shopee.api.product.model.request.WeightAttributeEntry;
import io.github.liroxlabs.shopee.api.product.model.request.WeightAttributeValueEntry;
import io.github.liroxlabs.shopee.api.product.model.response.VehicleEntry;
import io.github.liroxlabs.shopee.api.product.model.request.CategoryRecommendRequest;
import io.github.liroxlabs.shopee.api.product.model.response.CategoryRecommendResult;
import io.github.liroxlabs.shopee.api.product.model.request.DeleteItemRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetBoostedListResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetBrandListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetBrandListResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetCategoryRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetCategoryResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetCommentRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetCommentResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetDirectItemListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetDirectItemListResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetDirectShopRecommendedPriceRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetDirectShopRecommendedPriceResult;
import io.github.liroxlabs.shopee.api.product.model.request.DirectShopModelEntry;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemExtraInfoRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemExtraInfoResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemLimitRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemLimitResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemListResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetMainItemListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetMainItemListResult;
import io.github.liroxlabs.shopee.api.product.model.request.PriceUpdateEntry;
import io.github.liroxlabs.shopee.api.product.model.request.ReplyCommentEntry;
import io.github.liroxlabs.shopee.api.product.model.request.ReplyCommentRequest;
import io.github.liroxlabs.shopee.api.product.model.response.ReplyCommentResult;
import io.github.liroxlabs.shopee.api.product.model.request.SellerStockEntry;
import io.github.liroxlabs.shopee.api.product.model.request.SearchItemRequest;
import io.github.liroxlabs.shopee.api.product.model.response.SearchItemResult;
import io.github.liroxlabs.shopee.api.product.model.request.SipItemPriceEntry;
import io.github.liroxlabs.shopee.api.product.model.request.StockUpdateEntry;
import io.github.liroxlabs.shopee.api.product.model.request.UnlistItemEntry;
import io.github.liroxlabs.shopee.api.product.model.request.UnlistItemRequest;
import io.github.liroxlabs.shopee.api.product.model.response.UnlistItemResult;
import io.github.liroxlabs.shopee.api.product.model.request.UpdatePriceRequest;
import io.github.liroxlabs.shopee.api.product.model.response.UpdatePriceResult;
import io.github.liroxlabs.shopee.api.product.model.request.UpdateSipItemPriceRequest;
import io.github.liroxlabs.shopee.api.product.model.request.UpdateStockRequest;
import io.github.liroxlabs.shopee.api.product.model.response.UpdateStockResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopeeClientBuilder;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

/**
 * End-to-end tests of the product module's first endpoint batch against a
 * local {@link HttpServer}: verifies the exact wire shape of every endpoint
 * (GET query params, repeated {@code item_status} params, JSON-style array
 * values) and the response envelope parsing.
 */
class ShopeeProductApiTest {

    private static final String PARTNER_KEY =
            "57615053704d6470644f554a78656d50484143644964436a5568777544524579";
    private static final long PARTNER_ID = 80001L;
    private static final long SHOP_ID = 1001094L;
    private static final String SHOP_TOKEN = "6a55746e6e61746f7075796276637464";

    // ------------------------------------------------------------------
    // canned fixtures (official doc samples)
    // ------------------------------------------------------------------

    private static final String CATEGORY_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"aaaaaaa\","
                    + "\"response\":{\"category_list\":[{\"category_id\":123,"
                    + "\"parent_category_id\":456,\"original_category_name\":\"aaa\","
                    + "\"display_category_name\":\"bbb\",\"has_children\":false}]}}";

    private static final String BRAND_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"6faac36a4a3242aabad2941e3acd7297\","
                    + "\"response\":{\"brand_list\":[{\"brand_id\":2500139861,"
                    + "\"original_brand_name\":\"nike\",\"display_brand_name\":\"nike\"}],"
                    + "\"has_next_page\":true,\"next_offset\":10,\"is_mandatory\":false,"
                    + "\"input_type\":\"TEXT_FILED\"}}";

    private static final String ITEM_LIMIT_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"req1\","
                    + "\"response\":{"
                    + "\"price_limit\":{\"min_limit\":0,\"max_limit\":999999},"
                    + "\"wholesale_price_threshold_percentage\":{\"min_limit\":0,\"max_limit\":50},"
                    + "\"stock_limit\":{\"min_limit\":1,\"max_limit\":999999},"
                    + "\"item_name_length_limit\":{\"min_limit\":1,\"max_limit\":255},"
                    + "\"item_image_count_limit\":{\"min_limit\":1,\"max_limit\":9},"
                    + "\"item_description_length_limit\":{\"min_limit\":1,\"max_limit\":100000},"
                    + "\"tier_variation_name_length_limit\":{\"min_limit\":1,\"max_limit\":30},"
                    + "\"tier_variation_option_length_limit\":{\"min_limit\":1,\"max_limit\":30},"
                    + "\"item_count_limit\":{\"max_limit\":250},"
                    + "\"extended_description_limit\":{\"description_text_length_min\":0,"
                    + "\"description_text_length_max\":100000,\"description_image_num_min\":0,"
                    + "\"description_image_num_max\":15,\"description_image_width_min\":600,"
                    + "\"description_image_height_min\":600,\"description_image_aspect_ratio_min\":0.01,"
                    + "\"description_image_aspect_ratio_max\":100},"
                    + "\"dts_limit\":{\"days_to_ship_limit\":{\"min_limit\":0,\"max_limit\":30},"
                    + "\"non_pre_order_days_to_ship\":7},"
                    + "\"weight_limit\":{\"weight_mandatory\":true},"
                    + "\"dimension_limit\":{\"dimension_mandatory\":false},"
                    + "\"size_chart_limit\":{\"size_chart_mandatory\":false,"
                    + "\"support_image_size_chart\":true,\"support_template_size_chart\":true}}}";

    private static final String ITEM_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"6faac36a4a3242aabad2941e3acd7297\","
                    + "\"response\":{\"item\":[{\"item_id\":2500139861,\"item_status\":\"NORMAL\","
                    + "\"tag\":{\"kit\":false},\"update_time\":1608128470}],"
                    + "\"total_count\":19,\"has_next_page\":true,\"next_offset\":10}}";

    // note: the official sample uses "-" as a placeholder for empty envelope
// fields; the real wire value is an empty string, so the fixture uses ""
    private static final String MAIN_ITEM_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"7b9da0c6926642199c33ee9dd3a266f5\","
                    + "\"response\":{\"list\":[{\"direct_item_id\":801931707,"
                    + "\"main_shop_id\":223009453,\"main_item_id\":843997552}]}}";

    private static final String DIRECT_ITEM_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"req2\",\"response\":"
                    + "{\"list\":[{\"main_item_id\":801931707,\"direct_item_list\":"
                    + "[{\"direct_shop_id\":224499453,\"direct_item_id\":843997552}]}]}}";

    private static final String SEARCH_ITEM_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"6faac36a4a3242aabad2941e3acd7297\","
                    + "\"response\":{\"item_id_list\":[653211,564331],"
                    + "\"next_offset\":\"xsszxjcdeahx\",\"total_count\":100}}";

    private static final String BOOSTED_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"053ee90ef2bf472598b98208af02c8ad\","
                    + "\"response\":{\"item_list\":[{\"item_id\":3200139749,\"cool_down_second\":59},"
                    + "{\"item_id\":3400138725,\"cool_down_second\":59}]"
                    + "}}";

    private static final String CATEGORY_RECOMMEND_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"b2e4e0cdab4748f89301ca41e0587e73\","
                    + "\"response\":{\"category_id\":[1000734,1000382,100093]}}";

    private static final String DELETE_ITEM_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"558ce5454c9b461aad47aa5cd8bb1e9f\"}";

    private static final String UNLIST_ITEM_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"43133476d40c400897cc8c159a214034\","
                    + "\"response\":{\"failure_list\":[{\"item_id\":2300069665,"
                    + "\"failed_reason\":\"Can't unlist item when item is under promotion\"}],"
                    + "\"success_list\":[{\"item_id\":2400143710,\"unlist\":false}]}}";

    private static final String UPDATE_PRICE_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"aaaaaaa\","
                    + "\"response\":{\"failure_list\":[{\"model_id\":3456,\"failed_reason\":\"fail\"}],"
                    + "\"success_list\":[{\"model_id\":0,\"original_price\":11.11}]}}";

    private static final String UPDATE_STOCK_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"req3\","
                    + "\"response\":{\"failure_list\":[{\"model_id\":0,\"failed_reason\":\"fail\"}],"
                    + "\"success_list\":[{\"model_id\":0,\"location_id\":\"VN10XX2UZ\",\"stock\":50}]}}";

    private static final String UPDATE_SIP_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"aaaaaaa\"}";

    private static final String GET_COMMENT_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"3e0976b06baa4e059b278ef1fdae1f01\","
                    + "\"response\":{\"item_comment_list\":[{\"comment_id\":120590834,"
                    + "\"comment\":\"Very nice\",\"buyer_username\":\"tom\","
                    + "\"order_sn\":\"200922CTK2J6KN\",\"item_id\":16509872,\"model_id\":0,"
                    + "\"create_time\":1603153057,\"rating_star\":5,\"editable\":\"EDITABLE\","
                    + "\"hidden\":false,"
                    + "\"cmt_reply\":{\"reply\":\"Thank you for your support.\","
                    + "\"hidden\":false}}],"
                    + "\"more\":true,\"next_cursor\":\"20\"}}";

    private static final String REPLY_COMMENT_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"3e0976b06baa4e059b278ef1fdae1f01\","
                    + "\"response\":{\"result_list\":[{\"comment_id\":1540927}]}}";

    private static final String BOOST_ITEM_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"f87047722d944258827fd0c5ee5a3e4b\","
                    + "\"response\":{\"failure_list\":[{\"item_id\":2300069665,"
                    + "\"failed_reason\":\"can not boost item repeatedly\"}],"
                    + "\"success_list\":{\"item_id_list\":[3400138725]}}}";

    private static final String ITEM_EXTRA_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"175d7db49b4245e68cc0e43df07f721c\","
                    + "\"response\":{\"item_list\":[{\"item_id\":2500139861,\"sale\":1,\"views\":2,"
                    + "\"likes\":3,\"rating_star\":4,\"comment_count\":5}]"
                    + "}}";

    private static final String DIRECT_PRICE_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"req4\","
                    + "\"response\":{\"direct_item_price\":[{\"shop_id\":224499453,\"region\":\"SG\","
                    + "\"hidden_price\":0.1,\"item_model_price_list\":"
                    + "[{\"model_id\":1234,\"tier_index\":[0,1],\"price\":1000.5}]}]}}";

    private static final String ATTRIBUTE_TREE_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"req5\","
                    + "\"response\":{\"list\":[{\"attribute_tree\":"
                    + "[{\"attribute_id\":10000011,\"mandatory\":true,\"name\":\"Brand\","
                    + "\"attribute_value_list\":[{\"value_id\":1009,\"name\":\"Nike\","
                    + "\"value_unit\":\"\",\"child_attribute_list\":[],"
                    + "\"multi_lang\":[{\"language\":\"en\",\"value\":\"Nike\"}]}],"
                    + "\"attribute_info\":{\"input_type\":1,\"input_validation_type\":0,"
                    + "\"format_type\":1,\"date_format_type\":0,"
                    + "\"attribute_unit_list\":[\"\"],\"max_value_count\":1,"
                    + "\"support_search_value\":true},"
                    + "\"multi_lang\":[{\"language\":\"en\",\"value\":\"Brand\"}]}],"
                    + "\"category_id\":1000734,\"warning\":\"\"}]}}";

    private static final String REGISTER_BRAND_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"032e1959c3a44271a63f5474b5527978\","
                    + "\"response\":{\"brand_id\":1000795,\"original_brand_name\":\"Nike\"}}";

    private static final String ITEM_PROMOTION_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"a202866c16a949a582192390852c519a\","
                    + "\"response\":{\"success_list\":[{\"item_id\":2300069665,"
                    + "\"promotion\":[{\"promotion_type\":\"Discount Promotions\","
                    + "\"promotion_id\":1540927,\"model_id\":0,\"start_time\":1616490625,"
                    + "\"end_time\":1622441834,"
                    + "\"promotion_price_info\":[{\"promotion_price\":3600}],"
                    + "\"promotion_staging\":\"ongoing\","
                    + "\"promotion_stock_info_v2\":{\"summary_info\":"
                    + "{\"total_reserved_stock\":32}}}]}],"
                    + "\"failure_list\":[{\"item_id\":2400143710,"
                    + "\"failed_reason\":\"item is not exist\"}]}}";

    private static final String ITEM_VIOLATION_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"req6\","
                    + "\"response\":{\"item_list\":[{\"item_id\":2300069665,"
                    + "\"item_name\":\"itemname\",\"item_status\":\"BANNED\",\"deboost\":true,"
                    + "\"item_status_details\":[{\"violation_type\":\"Counterfeit and IP Infringement\","
                    + "\"violation_reason\":\"Counterfeit Items\","
                    + "\"suggestion\":\"Remove counterfeit item and submit appeal.\","
                    + "\"fix_deadline_time\":1705227588}],"
                    + "\"deboost_details\":[{\"violation_type\":\"Prohibited Listing\","
                    + "\"violation_reason\":\"Wrong Category\","
                    + "\"suggestion\":\"The item is in wrong category\","
                    + "\"suggested_category\":[{\"category_id\":100005,\"category_name\":\"Health\"}],"
                    + "\"update_time\":1704943027,\"fix_deadline_time\":1705202227}]}]}}";

    private static final String WEIGHT_RECOMMEND_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"41b0c8c1c414ed0624bf1c9ebdb21d20\","
                    + "\"response\":{\"normal_weight_range\":[0.1,0.5]}}";

    private static final String RECOMMEND_ATTRIBUTE_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"317a860d2520b24b2698b922b3bbe600\","
                    + "\"response\":{\"attribute_list\":[{\"attribute_id\":10000048,"
                    + "\"original_attribute_name\":\"Version\","
                    + "\"display_attribute_name\":\"Version\",\"is_mandatory\":false,"
                    + "\"input_validation_type\":\"INT\",\"format_type\":\"NORMAL\","
                    + "\"date_format_type\":\"YEAR_MONTH_DATE\",\"input_type\":\"DROP_DOWN\","
                    + "\"attribute_unit\":[],\"attribute_value_list\":"
                    + "[{\"value_id\":3,\"original_value_name\":\"Model Y\","
                    + "\"display_value_name\":\"Model Y\"}]}]}}";

    private static final String ALL_VEHICLE_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"27c00663928149802cc4f6180ae55a41\","
                    + "\"response\":{\"vehicle_list\":[{\"brand_id\":1234,\"brand_name\":\"Toyota\","
                    + "\"model_id\":2345,\"model_name\":\"Etios\",\"year_id\":3456,"
                    + "\"year_name\":\"2023\",\"version_id\":4567,\"version_name\":\"1.0\"}],"
                    + "\"has_next_page\":true,\"next_offset\":1}}";

    private static final String VEHICLE_BY_DETAIL_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"7f7771c7b35d69d46886ac8b83f69341\","
                    + "\"response\":{\"vehicle_list\":[{\"brand_id\":1234,\"brand_name\":\"Toyota\"},"
                    + "{\"brand_id\":13524,\"brand_name\":\"Renault\"},"
                    + "{\"brand_id\":14235,\"brand_name\":\"Chevrolet\"}]}}";

    private static final String AITEM_BY_PITEM_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"317a860d2520b24b2698b922b3bbe600\","
                    + "\"response\":{\"aitem_list\":[{\"aitem_id\":843997618,"
                    + "\"ashop_id\":223009454,\"ashop_region\":\"SG\",\"model_mapping_list\":"
                    + "[{\"amodel_id\":11055093,\"pmodel_id\":11055090}]},"
                    + "{\"aitem_id\":843997617,\"ashop_id\":223409366,\"ashop_region\":\"PH\","
                    + "\"model_mapping_list\":[{\"amodel_id\":11055092,\"pmodel_id\":11055090}]}]}}";

    private static final String BATCH_TASK_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"c9f2c3d4e5f6a7b8\","
                    + "\"response\":{\"publish_status\":2,"
                    + "\"success_list\":[{\"shop_id\":100001,\"item_id\":200001,"
                    + "\"model_id\":300001}],"
                    + "\"failed_list\":[{\"shop_id\":100001,\"item_id\":200001,"
                    + "\"model_id\":300002,\"failed_reason\":\"model price is invalid\"}]}}";

    private static final String MODEL_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"75c2b01e50764cec8cfdc61e75c1f26d\","
                    + "\"response\":{\"tier_variation\":[{\"option_list\":"
                    + "[{\"option\":\"testsku1\",\"image\":{\"image_id\":\"\",\"image_url\":\"\"}}],"
                    + "\"name\":\"color\"}],"
                    + "\"model\":[{\"price_info\":[{\"currency\":\"TWD\",\"current_price\":100,"
                    + "\"original_price\":100,\"inflated_price_of_original_price\":100,"
                    + "\"inflated_price_of_current_price\":100,\"sip_item_price\":100,"
                    + "\"sip_item_price_source\":\"manual\","
                    + "\"sip_item_price_currency\":\"CNY\"}],"
                    + "\"model_id\":0,\"tier_index\":[0],\"model_sku\":\"blue bag\","
                    + "\"model_status\":\"MODEL_NORMAL\","
                    + "\"pre_order\":{\"is_pre_order\":false,\"days_to_ship\":3},"
                    + "\"stock_info_v2\":{\"summary_info\":{\"total_reserved_stock\":0,"
                    + "\"total_available_stock\":0},\"seller_stock\":"
                    + "[{\"location_id\":\"\",\"stock\":0,\"if_saleable\":true}],"
                    + "\"shopee_stock\":[{\"location_id\":\"\",\"stock\":\"0\"}]},"
                    + "\"gtin_code\":\"\",\"weight\":\"1.1\",\"dimension\":"
                    + "{\"package_height\":11,\"package_length\":11,\"package_width\":11}}],"
                    + "\"standardise_tier_variation\":[{\"variation_name\":\"size\","
                    + "\"variation_option_list\":[{\"variation_option_name\":\"S\"}]}]}}";

    private static final String ADD_MODEL_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"req7\","
                    + "\"response\":{\"model\":[{\"model_id\":400001,\"tier_index\":[0],"
                    + "\"model_sku\":\"sku\",\"price_info\":[{\"original_price\":52.4}],"
                    + "\"seller_stock\":[{\"location_id\":\"\",\"stock\":0}],\"weight\":1.1}]}}";

    private static final String UPDATE_MODEL_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"aaaaaaa\"}";

    private static final String DELETE_MODEL_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"aaaaaaa\"}";

    private static final String INIT_TIER_VARIATION_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"req-123456\","
                    + "\"response\":{\"item_id\":43464493923,"
                    + "\"tier_variation\":[{\"name\":\"Color\",\"option_list\":"
                    + "[{\"image\":{\"image_url\":\"https://cf.shopee.sg/file/img-cream\"},"
                    + "\"option\":\"Cream stripe\"},{\"option\":\"S\"}]},{\"name\":\"Size\","
                    + "\"option_list\":[{\"option\":\"S\"}]}],"
                    + "\"model\":[{\"tier_index\":[0,0],\"model_id\":43464493931,"
                    + "\"model_sku\":\"SKU-Cream-S\","
                    + "\"price_info\":[{\"original_price\":100000}],"
                    + "\"seller_stock\":[{\"location_id\":\"\",\"stock\":3}],\"weight\":1.1}]}}";

    private static final String UPDATE_TIER_VARIATION_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"req8\"}";

    private static final String ITEM_BASE_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"7b9da"
            + "0c6926642199c33ee9dd3a266f5\",\"response\":{\"item_list\":[{\"item_id\":"
            + "34002,\"category_id\":14646,\"item_name\":\"seller discount\",\"descript"
            + "ion\":\"first product 001first product\",\"item_sku\":\"\",\"create_time"
            + "\":1600572637,\"update_time\":1600572640,\"attribute_list\":[{\"attribut"
            + "e_id\":4811,\"original_attribute_name\":\"Brand: L2 Default [14644]\",\""
            + "is_mandatory\":true,\"attribute_value_list\":[{\"value_id\":0,\"original"
            + "_value_name\":\"Default\",\"value_unit\":\"g\"}]}],\"price_info\":[{\"cu"
            + "rrency\":\"SGD\",\"original_price\":122.02,\"current_price\":122.02,\"in"
            + "flated_price_of_original_price\":222.02,\"inflated_price_of_current_pric"
            + "e\":111.02,\"sip_item_price\":100.02,\"sip_item_price_source\":\"auto\"}"
            + "],\"image\":{\"image_url_list\":[\"\"],\"image_id_list\":[\"\"]},\"weigh"
            + "t\":\"10.02\",\"dimension\":{\"package_length\":11,\"package_width\":12,"
            + "\"package_height\":13},\"logistic_info\":[{\"logistic_id\":80012,\"logis"
            + "tic_name\":\"\",\"enabled\":true,\"shipping_fee\":5.02,\"size_id\":0,\"i"
            + "s_free\":true,\"estimated_shipping_fee\":4.02}],\"pre_order\":{\"is_pre_"
            + "order\":true,\"days_to_ship\":3},\"wholesales\":[{\"min_count\":1,\"max_"
            + "count\":2,\"unit_price\":4.02,\"inflated_price_of_unit_price\":5.02}],\""
            + "condition\":\"NEW/USED\",\"size_chart\":\"\",\"item_status\":\"NORMAL\","
            + "\"deboost\":\"false\",\"has_model\":false,\"default_model_id\":13123,\"p"
            + "romotion_id\":13123,\"video_info\":[{\"video_url\":\"\",\"thumbnail_url"
            + "\":\"\",\"duration\":0}],\"brand\":{\"brand_id\":123,\"original_brand_na"
            + "me\":\"nike\"},\"item_dangerous\":0,\"complaint_policy\":{\"warranty_tim"
            + "e\":\" ONE_YEAR\",\"exclude_entrepreneur_warranty\":true,\"complaint_add"
            + "ress_id\":0,\"additional_information\":\"\"},\"tax_info\":{\"ncm\":\"\","
            + "\"diff_state_cfop\":\"\",\"csosn\":\"\",\"origin\":\"\",\"cest\":\"\",\""
            + "measure_unit\":\"\",\"invoice_option\":\"\",\"vat_rate\":\"\",\"hs_code"
            + "\":\"\",\"tax_code\":\"\"},\"description_info\":{\"extended_description"
            + "\":{\"field_list\":[]}},\"description_type\":\"normal\",\"stock_info_v2"
            + "\":{\"summary_info\":{\"total_reserved_stock\":100,\"total_available_sto"
            + "ck\":100},\"seller_stock\":[{\"location_id\":\"\",\"stock\":10}],\"shope"
            + "e_stock\":[{\"location_id\":\"\",\"stock\":0}]}}]}}";

    private static final String KIT_INFO_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"04af1e367f32142ecc4cf9be502b6141\","
                    + "\"response\":{\"product_info\":{\"attributes\":[],"
                    + "\"brand_info\":{\"brand_id\":0,\"original_brand_name\":\"No brand\"},"
                    + "\"category_id\":107290,\"create_time\":1725439928,"
                    + "\"description_info\":{\"extended_description\":{\"field_list\":"
                    + "[{\"field_type\":\"text\",\"text\":\"item description sample\"}]}},"
                    + "\"description_type\":\"extended\","
                    + "\"dimension\":{\"package_height\":10,\"package_length\":10,"
                    + "\"package_width\":10},"
                    + "\"image\":{\"image_id_list\":[\"br-11134207-7r98o-lzri4neb5vcv18\"],"
                    + "\"image_ratio\":\"1:1\","
                    + "\"image_url_list\":[\"https://cf.shopee.com.br/file/br-11134207\"]},"
                    + "\"item_id\":885138291,\"item_name\":\"item name sample\","
                    + "\"item_sku\":\"item sku sample\",\"item_status\":\"NORMAL\","
                    + "\"logistic_info\":[{\"enabled\":true,\"is_free\":false,"
                    + "\"logistic_id\":90003,\"logistic_name\":\"Correios\",\"size_id\":0}],"
                    + "\"model_list\":[{\"component_list\":["
                    + "{\"component_item_id\":892571386,\"component_item_name\":\"test item 1\","
                    + "\"component_model_id\":18500720947,"
                    + "\"component_model_name\":\"test model 1\","
                    + "\"component_item_or_model_image\":\"br-11134207-a\","
                    + "\"component_item_or_model_sku\":\"test item 1\","
                    + "\"main_component\":false,\"quantity\":3},"
                    + "{\"component_item_id\":892571385,\"component_item_name\":\"test item 2\","
                    + "\"component_model_id\":18500720944,"
                    + "\"component_model_name\":\"test model 2\","
                    + "\"component_item_or_model_image\":\"br-11134207-b\","
                    + "\"component_item_or_model_sku\":\"test item 2\","
                    + "\"main_component\":false,\"quantity\":2}],"
                    + "\"model_id\":19250366170,\"model_sku\":\"\",\"original_price\":14,"
                    + "\"tier_index\":[0]}],"
                    + "\"pre_order_info\":{\"days_to_ship\":2,\"is_pre_order\":false},"
                    + "\"sync_setting\":{\"auto_sync_dts\":false},"
                    + "\"tier_variation_list\":[{\"name\":\"variation name sample\","
                    + "\"option_list\":[{\"option\":\"Kit Variation 1\"},"
                    + "{\"option\":\"Kit Variation 2\"}]}],"
                    + "\"update_time\":1725881434,\"video_list\":[],\"weight\":\"1.5\"}}}";

    private static final String KIT_LIMIT_OK =
            "{\"error\":\"\",\"message\":\"success\",\"warning\":\"\","
                    + "\"request_id\":\"28ad0434c6954963a2a6d6ed7195554d\","
                    + "\"response\":{\"price_limit\":{\"min_limit\":5.5,"
                    + "\"max_limit\":10000000},"
                    + "\"item_name_length_limit\":{\"min_limit\":5,\"max_limit\":99},"
                    + "\"item_image_count_limit\":{\"min_limit\":1,\"max_limit\":10},"
                    + "\"description_limit\":{\"description_length_min\":10,"
                    + "\"description_length_max\":499,\"description_text_length_min\":10,"
                    + "\"description_text_length_max\":499,\"description_image_num_min\":1,"
                    + "\"description_image_num_max\":5,\"description_image_width_min\":1,"
                    + "\"description_image_height_min\":1,\"description_image_aspect_ratio_min\":0.5,"
                    + "\"description_image_aspect_ratio_max\":32},"
                    + "\"tier_variation_name_length_limit\":{\"min_limit\":1,\"max_limit\":50},"
                    + "\"tier_variation_option_length_limit\":{\"min_limit\":1,\"max_limit\":50},"
                    + "\"weight_limit\":{\"weight_mandatory\":true},"
                    + "\"dimension_limit\":{\"dimension_mandatory\":true},"
                    + "\"dts_limit\":{\"non_pre_order_days_to_ship\":2,\"support_pre_order\":true,"
                    + "\"days_to_ship_limit\":{\"min_limit\":3,\"max_limit\":30}},"
                    + "\"component_count_limit_of_single_model\":{\"min_limit\":2,"
                    + "\"max_limit\":10}}}";

    private static final String ADD_KIT_ITEM_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"b223ef2d2f0523608aeca738909fd941\","
                    + "\"response\":{\"item_id\":892571491}}";

    private static final String UPDATE_KIT_ITEM_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"cfe8f48ee16ed5d246259e6e88551041\"}";

    private static final String SIZE_CHART_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"8a7d65b766b436dd2422f48cef581020\","
                    + "\"response\":{\"next_cursor\":\"\","
                    + "\"size_chart_list\":[{\"size_chart_id\":700024641},"
                    + "{\"size_chart_id\":700024613},{\"size_chart_id\":700024605}],"
                    + "\"total_count\":3},\"warning\":\"\"}";

    private static final String SIZE_CHART_DETAIL_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"835424602d9bb0d8ea657fac2a35e020\","
                    + "\"response\":{\"size_chart_id\":700024639,\"size_chart_name\":\"testtestt\","
                    + "\"size_chart_table\":{\"column_list\":["
                    + "{\"measurement\":{\"display_name\":\"test single input number\","
                    + "\"input_type\":\"Input Single Number\",\"unit\":\"cm\"},"
                    + "\"measurement_value_list\":[{\"max_value\":null,\"min_value\":null,"
                    + "\"option\":null,\"value\":1},{\"max_value\":null,\"min_value\":null,"
                    + "\"option\":null,\"value\":2}]},"
                    + "{\"measurement\":{\"display_name\":\"range with kg\","
                    + "\"input_type\":\"Input Range Number\",\"unit\":\"kg\"},"
                    + "\"measurement_value_list\":[{\"max_value\":13,\"min_value\":12,"
                    + "\"option\":null,\"value\":null}]}]}},\"warning\":\"\"}";

    private static final String VARIATIONS_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"success\","
                    + "\"request_id\":\"xxx\","
                    + "\"data\":{\"standardise_variation_list\":["
                    + "{\"variation_id\":101054,\"variation_name\":\"color\","
                    + "\"variation_group_list\":[{\"variation_group_id\":849982774362112,"
                    + "\"variation_group_name\":\"group 1\","
                    + "\"variation_option_list\":["
                    + "{\"variation_option_id\":6245,\"variation_option_name\":\"color-Green\"},"
                    + "{\"variation_option_id\":6246,\"variation_option_name\":\"color-blue\"}]}]}]}}";

    private static final String CONTENT_DIAGNOSIS_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"da1037d29ee6ace6d18aa6"
            + "055d825a41\",\"response\":{\"failure_item_list\":[{\"failed_reason\":\"Q"
            + "uery failed due to invalid item ID. Please verify the ID and try again\""
            + ",\"item_id\":843988729}],\"success_item_list\":[{\"item_id\":100760653,"
            + "\"quality_level\":3},{\"item_id\":100957110,\"quality_level\":2,\"unfini"
            + "shed_task\":[{\"issue_type\":10,\"suggestion\":\"Add video\"},{\"issue_t"
            + "ype\":8,\"suggestion\":\"Add characters for name to 25~100\"}]},{\"item_"
            + "id\":100918814,\"quality_level\":1,\"unfinished_task\":[{\"issue_type\":"
            + "1,\"suggestion\":\"Add at least 3 images\"},{\"issue_type\":3,\"suggesti"
            + "on\":\"Add at least 1 attribute\"}]}],\"warning\":\"\"}}";

    private static final String DIAGNOSIS_LIST_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"7c2998c41e6e2f21b60ed29ffb786100\","
                    + "\"response\":{\"item_list\":[{\"item_id\":2150094574,\"quality_level\":2,"
                    + "\"unfinished_task\":[{\"issue_type\":10,\"suggestion\":\"Add video\"},"
                    + "{\"issue_type\":6,\"suggestion\":\"Add brand info\"}]}],"
                    + "\"total_count\":3,\"has_next_page\":true,"
                    + "\"next_offset\":\"2150094574\"}}";

    private static final String ATTR_VALUE_LIST_OK =
            "{\"error\":\"\",\"msg\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"req-attr-1\",\"debug_message\":\"\","
                    + "\"response\":{\"value_list\":[{\"value_id\":38173,"
                    + "\"value_name\":\"Red\"},{\"value_id\":38174,\"value_name\":\"Red wine\"}],"
                    + "\"page_info\":{\"cursor\":123456,\"has_next\":true}}}";

    private static final String CERT_RULE_OK =
            "{\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"326527603d034fd1b2dd6a74d70ade54\","
                    + "\"response\":{\"certification_rule_list\":["
                    + "{\"certification_type\":3,\"is_mandatory\":true}]},\"error\":\"\"}";

    private static final String UNPACKAGED_MODEL_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"e3e3e7f3385f4c70a0cb5b51a64a1001\","
                    + "\"response\":{\"total_count\":13,\"next_cursor\":\"1742200912,14254207168\","
                    + "\"model_list\":[{\"item_id\":844078646,\"item_name\":\"JIT Item 1\","
                    + "\"model_id\":14254207169,\"unpackaged_sku_id\":\"844078646_14254207169\"},"
                    + "{\"item_id\":844078646,\"item_name\":\"JIT Item 1\","
                    + "\"unpackaged_sku_id\":\"844078646_14254207168\","
                    + "\"model_id\":14254207168}]}}";

    private static final String KIT_IMAGE_OK =
            "{\"error\":\"\",\"message\":\"\","
                    + "\"request_id\":\"req-kit-image-1\","
                    + "\"response\":{\"kit_image\":\"https://cf.shopee.cn/file/kit-image-abc\"}}";

    private static final String TENURE_INFO_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"6b0dcb3e7c2f4a3d9fbc8a52c42a36c1\","
                    + "\"response\":{\"tenure_setting\":{\"toggle_status\":true,"
                    + "\"tenure_key\":12},"
                    + "\"metadata\":{\"allow_item_management\":true,"
                    + "\"sspl_possible_tenures\":[3,6,12],\"can_change_tenures\":true}}}";

    private static final String SET_TENURE_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\","
                    + "\"request_id\":\"7b9da0c6926642199c33ee9dd3a266f5\","
                    + "\"response\":{\"item_id\":123456789}}";

    private static final String MART_MAPPING_OK =
            "{\"error\":\"\",\"message\":\"\",\"request_id\":\"m1\",\"response\":{\"i"
            + "tem_mapping_list\":[{\"mart_item_id\":900001,\"outlet_item_id\":910001,"
            + "\"model_mapping\":[{\"mart_model_id\":8501462426,\"outlet_model_id\":850"
            + "1462427},{\"mart_model_id\":8501462428,\"outlet_model_id\":8501462429}]}"
            + ",{\"mart_item_id\":900002,\"outlet_item_id\":910002,\"model_mapping\":[]"
            + "}]}}";

    private static final String OUTLET_PRICE_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"98eae"
            + "35efff24dd0974c21a847127184\",\"response\":{\"task_id\":900000001}}";

    private static final String OUTLET_STOCK_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"d9f2c"
            + "3d4e5f6a7b8\",\"response\":{\"task_id\":900000002}}";

    private static final String OUTLET_PUBLISH_BATCH_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"e9f2c"
            + "3d4e5f6a7b8\",\"response\":{\"task_id\":900000003}}";

    private static final String OUTLET_PUBLISH_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"p1\","
            + "\"response\":{\"task_id\":900000005}}";

    private static final String BATCH_ADD_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"f9f2c"
            + "3d4e5f6a7b8\",\"response\":{\"task_id\":900000004}}";

    private static final String SSP_DETAIL_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"98eae"
            + "35efff24dd0974c21a847127184\",\"response\":{\"ssp_info\":{\"ssp_id\":100"
            + "0000000,\"title\":\"wireless headphones\",\"images\":[\"sg-11134201-exam"
            + "ple\"],\"category_path\":[{\"category_id\":100001,\"category_name\":\"Au"
            + "dio\",\"display_name\":\"Audio\"}],\"description\":\"Standardized produc"
            + "t description\",\"attributes\":[{\"attr_id\":10001,\"attr_name\":\"Color"
            + "\",\"attr_display_name\":\"Color\",\"attr_val_info\":[{\"attr_val_id\":1"
            + "0002,\"attr_val\":\"Black\",\"attr_val_display_name\":\"Black\",\"custom"
            + "_value\":\"\"}],\"input_type\":0,\"input_validator\":0,\"format_type\":0"
            + ",\"datetime_format\":0}],\"brand\":{\"brand_id\":10001,\"display_name\":"
            + "\"Audio\"},\"tier_variation\":[{\"name\":\"Color\",\"options\":[\"Black"
            + "\"],\"images\":[\"sg-11134201-example\"]}],\"cssps\":[{\"ssp_id\":100000"
            + "0000,\"cssp_id\":400012701718692,\"title\":\"wireless headphones\",\"ima"
            + "ges\":[\"sg-11134201-example\"],\"tier_indices\":[0],\"desc\":\"Country-"
            + "specific product description\",\"brand_id\":10001,\"attributes\":[{\"att"
            + "r_id\":10001,\"attr_name\":\"Color\",\"attr_display_name\":\"Color\",\"a"
            + "ttr_val_info\":[{\"attr_val_id\":10002,\"attr_val\":\"Black\",\"attr_val"
            + "_display_name\":\"Black\",\"custom_value\":\"\"}],\"input_type\":0,\"inp"
            + "ut_validator\":0,\"format_type\":0,\"datetime_format\":0}],\"tier_variat"
            + "ion\":[{\"name\":\"Color\",\"options\":[\"Black\"],\"images\":[\"sg-1113"
            + "4201-example\"]}],\"brand_name\":\"Audio\"}],\"profile_type\":1}}}";

    private static final String SSP_RECOMMEND_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"98eae"
            + "35efff24dd0974c21a847127184\",\"response\":{\"auto_enroll_items\":[{\"it"
            + "em_id\":1000000000,\"ssp_id\":1000000000,\"model_cssp\":{\"model_id\":10"
            + "00000001,\"cssp_id\":400012701718692,\"ssp_id\":1000000000}}],\"possible"
            + "_to_be_enroll_items\":[{\"item_id\":1000000002,\"ssp_id\":1000000000,\"m"
            + "odel_cssp\":{\"model_id\":1000000003,\"cssp_id\":400012701718692,\"ssp_i"
            + "d\":1000000000}}],\"auto_enroll_time\":1786588000}}";

    private static final String SSP_SEARCH_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"98eae"
            + "35efff24dd0974c21a847127184\",\"response\":{\"ssp_list\":[{\"ssp_id\":10"
            + "00000000,\"title\":\"wireless headphones\",\"images\":[\"sg-11134201-exa"
            + "mple\"],\"category_path\":[{\"category_id\":100001,\"category_name\":\"A"
            + "udio\",\"display_name\":\"Audio\"}],\"description\":\"Standardized produ"
            + "ct description\",\"attributes\":[{\"attr_id\":10001,\"attr_name\":\"Colo"
            + "r\",\"attr_display_name\":\"Color\",\"attr_val_info\":[{\"attr_val_id\":"
            + "10002,\"attr_val\":\"Black\",\"attr_val_display_name\":\"Black\",\"custo"
            + "m_value\":\"\"}],\"input_type\":0,\"input_validator\":0,\"format_type\":"
            + "0,\"datetime_format\":0}],\"brand\":{\"brand_id\":10001,\"display_name\""
            + ":\"Audio\"},\"tier_variation\":[{\"name\":\"Color\",\"options\":[\"Black"
            + "\"],\"images\":[\"sg-11134201-example\"]}],\"cssps\":[{\"ssp_id\":100000"
            + "0000,\"cssp_id\":400012701718692,\"title\":\"wireless headphones\",\"ima"
            + "ges\":[\"sg-11134201-example\"],\"tier_indices\":[0],\"desc\":\"Country-"
            + "specific product description\",\"brand_id\":10001,\"attributes\":[{\"att"
            + "r_id\":10001,\"attr_name\":\"Color\",\"attr_display_name\":\"Color\",\"a"
            + "ttr_val_info\":[{\"attr_val_id\":10002,\"attr_val\":\"Black\",\"attr_val"
            + "_display_name\":\"Black\",\"custom_value\":\"\"}],\"input_type\":0,\"inp"
            + "ut_validator\":0,\"format_type\":0,\"datetime_format\":0}],\"tier_variat"
            + "ion\":[{\"name\":\"Color\",\"options\":[\"Black\"],\"images\":[\"sg-1113"
            + "4201-example\"]}],\"brand_name\":\"Audio\"}],\"profile_type\":1}]}}";

    private static final String LINK_SSP_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"98eae"
            + "35efff24dd0974c21a847127184\"}";

    private static final String UNLINK_SSP_OK =
            "{\"error\":\"\",\"message\":\"\",\"warning\":\"\",\"request_id\":\"98eae"
            + "35efff24dd0974c21a847127184\"}";

    private static final String ADD_ITEM_OK =
            "{\"message\":\"\",\"warning\":\"\",\"request_id\":\"98eae35efff24dd0974c"
            + "21a847127184\",\"response\":{\"description\":\"description\",\"weight\":"
            + "1,\"pre_order\":{\"days_to_ship\":1,\"is_pre_order\":true},\"item_name\""
            + ":\"Hello Product\",\"images\":{\"image_id_list\":[\"br-11134207\"],\"ima"
            + "ge_url_list\":[\"https://cf.shopee.sg/file/image-1\"]},\"item_status\":"
            + "\"NORMAL\",\"price_info\":{\"current_price\":148.02,\"original_price\":1"
            + "48.02},\"logistic_info\":[{\"size_id\":0,\"shipping_fee\":0.1,\"enabled"
            + "\":true,\"logistic_id\":88014,\"is_free\":true}],\"item_id\":3000142341,"
            + "\"attributes\":[{\"attribute_id\":4990,\"attribute_value_list\":[{\"orig"
            + "inal_value_name\":\"Samsung ID\",\"value_id\":32142,\"value_unit\":\"kg"
            + "\"}]}],\"category_id\":14695,\"dimension\":{\"package_width\":11,\"packa"
            + "ge_length\":11,\"package_height\":11},\"condition\":\"NEW\",\"video_info"
            + "\":[{\"video_url\":\"https://cvf.shopee.sg/file/c67b847c954fd710e0d35ef1"
            + "e22378d1\",\"thumbnail_url\":\"https://cf.shopee.sg/file/6fc53c203151635"
            + "da72151cfbad03cdf\",\"duration\":15}],\"wholesale\":[{\"min_count\":1,\""
            + "max_count\":100,\"unit_price\":13.3}],\"brand\":{\"brand_id\":0,\"origin"
            + "al_brand_name\":\"nike\"},\"item_dangerous\":0,\"description_info\":{\"e"
            + "xtended_description\":{\"field_list\":[{\"field_type\":\"\",\"text\":\""
            + "\",\"image_info\":{\"image_id\":\"\"}}]}},\"description_type\":\"\",\"co"
            + "mplaint_policy\":{\"warranty_time\":\"ONE_YEAR\",\"exclude_entrepreneur_"
            + "warranty\":true,\"complaint_address_id\":0,\"additional_information\":\""
            + "\"},\"seller_stock\":[{\"location_id\":\"\",\"stock\":0}]},\"error\":\""
            + "\"}";

    private static final String UPDATE_ITEM_OK =
            "{\"message\":\"\",\"warning\":\"\",\"request_id\":\"326527603d034fd1b2dd"
            + "6a74d70ade54\",\"response\":{\"description\":\"Hello product product 6xn"
            + "hI3ug5D2rFpH3QoJSNNOrfUSP8rw5\",\"weight\":0.9,\"pre_order\":{\"days_to_"
            + "ship\":2,\"is_pre_order\":true},\"item_name\":\"Hello QdlHimD4nto0OGIQ\""
            + ",\"item_status\":\"UNLIST\",\"images\":{\"image_id_list\":[\"br-11134207"
            + "\"],\"image_url_list\":[\"https://cf.shopee.sg/file/image-1\"]},\"logist"
            + "ic_info\":[{\"estimated_shipping_fee\":1.49,\"logistic_name\":\"Ninja Va"
            + "n\",\"enabled\":true,\"logistic_id\":10007,\"is_free\":true}],\"item_id"
            + "\":2800143058,\"category_id\":34106,\"dimension\":{\"package_width\":14,"
            + "\"package_length\":12,\"package_height\":13},\"condition\":\"USED\",\"br"
            + "and\":{\"brand_id\":0,\"original_brand_name\":\"nike\"},\"item_dangerous"
            + "\":0,\"complaint_policy\":{\"warranty_time\":\"\",\"exclude_entrepreneur"
            + "_warranty\":true,\"additional_information\":\"\"},\"description_info\":{"
            + "\"extended_description\":{\"field_list\":[{\"field_type\":\"\",\"text\":"
            + "\"\",\"image_info\":{\"image_id\":\"\"}}]}},\"description_type\":\"\"},"
            + "\"error\":\"\"}";

    // ------------------------------------------------------------------
    // local mock server
    // ------------------------------------------------------------------

    private static final class CapturedRequest {
        String method;
        String path;
        String query;
        String body;
        String contentType;
    }

    private HttpServer server;
    private String host;
    private final List<CapturedRequest> captured = new ArrayList<CapturedRequest>();
    private final Map<String, String> cannedBodies = new HashMap<String, String>();

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handleCanned);
        server.start();
        host = "http://127.0.0.1:" + server.getAddress().getPort();
        cannedBodies.put("/api/v2/product/get_category", CATEGORY_OK);
        cannedBodies.put("/api/v2/product/get_brand_list", BRAND_LIST_OK);
        cannedBodies.put("/api/v2/product/get_item_limit", ITEM_LIMIT_OK);
        cannedBodies.put("/api/v2/product/get_item_list", ITEM_LIST_OK);
        cannedBodies.put("/api/v2/product/get_main_item_list", MAIN_ITEM_LIST_OK);
        cannedBodies.put("/api/v2/product/get_direct_item_list", DIRECT_ITEM_LIST_OK);
        cannedBodies.put("/api/v2/product/search_item", SEARCH_ITEM_OK);
        cannedBodies.put("/api/v2/product/get_boosted_list", BOOSTED_LIST_OK);
        cannedBodies.put("/api/v2/product/category_recommend", CATEGORY_RECOMMEND_OK);
        cannedBodies.put("/api/v2/product/delete_item", DELETE_ITEM_OK);
        cannedBodies.put("/api/v2/product/unlist_item", UNLIST_ITEM_OK);
        cannedBodies.put("/api/v2/product/update_price", UPDATE_PRICE_OK);
        cannedBodies.put("/api/v2/product/update_stock", UPDATE_STOCK_OK);
        cannedBodies.put("/api/v2/product/update_sip_item_price", UPDATE_SIP_OK);
        cannedBodies.put("/api/v2/product/get_comment", GET_COMMENT_OK);
        cannedBodies.put("/api/v2/product/reply_comment", REPLY_COMMENT_OK);
        cannedBodies.put("/api/v2/product/boost_item", BOOST_ITEM_OK);
        cannedBodies.put("/api/v2/product/get_item_extra_info", ITEM_EXTRA_OK);
        cannedBodies.put("/api/v2/product/get_direct_shop_recommended_price", DIRECT_PRICE_OK);
        cannedBodies.put("/api/v2/product/get_attribute_tree", ATTRIBUTE_TREE_OK);
        cannedBodies.put("/api/v2/product/register_brand", REGISTER_BRAND_OK);
        cannedBodies.put("/api/v2/product/get_item_promotion", ITEM_PROMOTION_OK);
        cannedBodies.put("/api/v2/product/get_item_violation_info", ITEM_VIOLATION_OK);
        cannedBodies.put("/api/v2/product/get_weight_recommendation", WEIGHT_RECOMMEND_OK);
        cannedBodies.put("/api/v2/product/get_recommend_attribute", RECOMMEND_ATTRIBUTE_OK);
        cannedBodies.put("/api/v2/product/get_all_vehicle_list", ALL_VEHICLE_OK);
        cannedBodies.put("/api/v2/product/get_vehicle_list_by_compatibility_detail",
                VEHICLE_BY_DETAIL_OK);
        cannedBodies.put("/api/v2/product/get_aitem_by_pitem_id", AITEM_BY_PITEM_OK);
        cannedBodies.put("/api/v2/product/get_batch_task_result", BATCH_TASK_OK);
        cannedBodies.put("/api/v2/product/get_model_list", MODEL_LIST_OK);
        cannedBodies.put("/api/v2/product/add_model", ADD_MODEL_OK);
        cannedBodies.put("/api/v2/product/update_model", UPDATE_MODEL_OK);
        cannedBodies.put("/api/v2/product/delete_model", DELETE_MODEL_OK);
        cannedBodies.put("/api/v2/product/init_tier_variation", INIT_TIER_VARIATION_OK);
        cannedBodies.put("/api/v2/product/update_tier_variation", UPDATE_TIER_VARIATION_OK);
        cannedBodies.put("/api/v2/product/get_item_base_info", ITEM_BASE_OK);
        cannedBodies.put("/api/v2/product/get_kit_item_info", KIT_INFO_OK);
        cannedBodies.put("/api/v2/product/get_kit_item_limit", KIT_LIMIT_OK);
        cannedBodies.put("/api/v2/product/add_kit_item", ADD_KIT_ITEM_OK);
        cannedBodies.put("/api/v2/product/update_kit_item", UPDATE_KIT_ITEM_OK);
        cannedBodies.put("/api/v2/product/get_size_chart_list", SIZE_CHART_LIST_OK);
        cannedBodies.put("/api/v2/product/get_size_chart_detail", SIZE_CHART_DETAIL_OK);
        cannedBodies.put("/api/v2/product/get_variation_tree", VARIATIONS_OK);
        cannedBodies.put("/api/v2/product/get_item_content_diagnosis_result", CONTENT_DIAGNOSIS_OK);
        cannedBodies.put("/api/v2/product/get_item_list_by_content_diagnosis", DIAGNOSIS_LIST_OK);
        cannedBodies.put("/api/v2/product/search_attribute_value_list", ATTR_VALUE_LIST_OK);
        cannedBodies.put("/api/v2/product/get_product_certification_rule", CERT_RULE_OK);
        cannedBodies.put("/api/v2/product/search_unpackaged_model_list", UNPACKAGED_MODEL_OK);
        cannedBodies.put("/api/v2/product/generate_kit_image", KIT_IMAGE_OK);
        cannedBodies.put("/api/v2/product/get_item_tenure_info", TENURE_INFO_OK);
        cannedBodies.put("/api/v2/product/set_item_tenure_info", SET_TENURE_OK);
        cannedBodies.put("/api/v2/product/get_mart_item_mapping_by_id", MART_MAPPING_OK);
        cannedBodies.put("/api/v2/product/get_mart_item_by_outlet_item_id", MART_MAPPING_OK);
        cannedBodies.put("/api/v2/product/batch_update_outlet_price", OUTLET_PRICE_OK);
        cannedBodies.put("/api/v2/product/batch_update_outlet_stock", OUTLET_STOCK_OK);
        cannedBodies.put("/api/v2/product/batch_publish_item_to_outlet_shop", OUTLET_PUBLISH_BATCH_OK);
        cannedBodies.put("/api/v2/product/publish_item_to_outlet_shop", OUTLET_PUBLISH_OK);
        cannedBodies.put("/api/v2/product/batch_add_item", BATCH_ADD_OK);
        cannedBodies.put("/api/v2/product/get_ssp_detail", SSP_DETAIL_OK);
        cannedBodies.put("/api/v2/product/get_ssp_recommendation", SSP_RECOMMEND_OK);
        cannedBodies.put("/api/v2/product/search_ssp_list", SSP_SEARCH_OK);
        cannedBodies.put("/api/v2/product/link_item_to_ssp", LINK_SSP_OK);
        cannedBodies.put("/api/v2/product/unlink_item_from_ssp", UNLINK_SSP_OK);
        cannedBodies.put("/api/v2/product/add_item", ADD_ITEM_OK);
        cannedBodies.put("/api/v2/product/update_item", UPDATE_ITEM_OK);
    }

    @AfterEach
    void stopServer() {
        server.stop(0);
    }

    private void handleCanned(HttpExchange ex) throws IOException {
        CapturedRequest c = capture(ex);
        byte[] resp = cannedBodies.get(c.path).getBytes(Charset.forName("UTF-8"));
        ex.getResponseHeaders().add("Content-Type", "application/json");
        ex.sendResponseHeaders(200, resp.length == 0 ? -1 : resp.length);
        OutputStream os = ex.getResponseBody();
        os.write(resp);
        os.close();
    }

    private CapturedRequest capture(HttpExchange ex) throws IOException {
        CapturedRequest c = new CapturedRequest();
        c.method = ex.getRequestMethod();
        c.path = ex.getRequestURI().getPath();
        c.query = ex.getRequestURI().getQuery();
        c.contentType = ex.getRequestHeaders().getFirst("Content-Type");
        StringBuilder sb = new StringBuilder();
        InputStream in = ex.getRequestBody();
        byte[] buf = new byte[4096];
        int n;
        while ((n = in.read(buf)) > 0) {
            sb.append(new String(buf, 0, n, "UTF-8"));
        }
        c.body = sb.toString();
        captured.add(c);
        return c;
    }

    private ShopeeClient newClient() {
        return new ShopeeClientBuilder()
                .partnerId(PARTNER_ID)
                .apiPartnerKey(PARTNER_KEY)
                .host(host)
                .build();
    }

    private static Map<String, String> splitQuery(String query) {
        Map<String, String> m = new LinkedHashMap<String, String>();
        if (query == null) {
            return m;
        }
        for (String pair : query.split("&")) {
            int i = pair.indexOf('=');
            if (i > 0) {
                m.put(pair.substring(0, i), pair.substring(i + 1));
            }
        }
        return m;
    }

    private static Map<String, String> commonParams(Map<String, String> q) {
        assertEquals(String.valueOf(PARTNER_ID), q.get("partner_id"));
        assertEquals(String.valueOf(SHOP_ID), q.get("shop_id"));
        assertEquals(SHOP_TOKEN, q.get("access_token"));
        assertNotNull(q.get("timestamp"));
        assertNotNull(q.get("sign"));
        return q;
    }

    // ------------------------------------------------------------------
    // GET endpoints
    // ------------------------------------------------------------------

    @Test
    void getCategoryEndToEnd() {
        ShopeeApiResponse<GetCategoryResult> resp = new ShopeeProductApi(newClient())
                .getCategory(GetCategoryRequest.builder().language("zh-hans").build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetCategoryResult data = resp.requireData();
        assertEquals(1, data.getCategoryList().size());
        GetCategoryResult.CategoryEntry entry = data.getCategoryList().get(0);
        assertEquals(Long.valueOf(123L), entry.getCategoryId());
        assertEquals(Long.valueOf(456L), entry.getParentCategoryId());
        assertEquals("aaa", entry.getOriginalCategoryName());
        assertEquals("bbb", entry.getDisplayCategoryName());
        assertEquals(Boolean.FALSE, entry.getHasChildren());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertEquals("/api/v2/product/get_category", c.path);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("zh-hans", q.get("language"));
    }

    @Test
    void getBrandListEndToEnd() {
        GetBrandListRequest req = GetBrandListRequest.builder()
                .offset(0)
                .pageSize(10)
                .categoryId(12345L)
                .status(1)
                .language("zh-hans")
                .build();
        ShopeeApiResponse<GetBrandListResult> resp = new ShopeeProductApi(newClient())
                .getBrandList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBrandListResult data = resp.requireData();
        assertEquals(1, data.getBrandList().size());
        assertEquals(Long.valueOf(2500139861L), data.getBrandList().get(0).getBrandId());
        assertEquals("nike", data.getBrandList().get(0).getDisplayBrandName());
        assertEquals(Boolean.TRUE, data.getHasNextPage());
        assertEquals(Long.valueOf(10L), data.getNextOffset());
        assertEquals(Boolean.FALSE, data.getIsMandatory());
        assertEquals("TEXT_FILED", data.getInputType());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("0", q.get("offset"));
        assertEquals("10", q.get("page_size"));
        assertEquals("12345", q.get("category_id"));
        assertEquals("1", q.get("status"));
        assertEquals("zh-hans", q.get("language"));
    }

    @Test
    void getItemLimitEndToEnd() {
        ShopeeApiResponse<GetItemLimitResult> resp = new ShopeeProductApi(newClient())
                .getItemLimit(GetItemLimitRequest.builder().categoryId(113275L).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemLimitResult data = resp.requireData();
        assertEquals(Double.valueOf(0), data.getPriceLimit().getMinLimit());
        assertEquals(Double.valueOf(999999), data.getPriceLimit().getMaxLimit());
        assertEquals(Long.valueOf(50L),
                data.getWholesalePriceThresholdPercentage().getMaxLimit());
        assertEquals(Long.valueOf(250L), data.getItemCountLimit().getMaxLimit());
        assertEquals(Integer.valueOf(15),
                data.getExtendedDescriptionLimit().getDescriptionImageNumMax());
        assertEquals(Integer.valueOf(7), data.getDtsLimit().getNonPreOrderDaysToShip());
        assertEquals(Boolean.TRUE, data.getWeightLimit().getWeightMandatory());
        assertEquals(Boolean.FALSE, data.getDimensionLimit().getDimensionMandatory());
        assertEquals(Boolean.TRUE, data.getSizeChartLimit().getSupportImageSizeChart());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("113275", q.get("category_id"));
    }

    @Test
    void getItemListSendsRepeatedItemStatus() {
        GetItemListRequest req = GetItemListRequest.builder()
                .offset(0)
                .pageSize(10)
                .updateTimeFrom(1611311600L)
                .updateTimeTo(1611311631L)
                .itemStatus(Arrays.asList(ItemStatus.NORMAL, ItemStatus.BANNED))
                .build();
        ShopeeApiResponse<GetItemListResult> resp = new ShopeeProductApi(newClient())
                .getItemList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemListResult data = resp.requireData();
        assertEquals(1, data.getItem().size());
        GetItemListResult.ItemEntry item = data.getItem().get(0);
        assertEquals(Long.valueOf(2500139861L), item.getItemId());
        assertEquals(ItemStatus.NORMAL, item.getItemStatus());
        assertEquals(Long.valueOf(1608128470L), item.getUpdateTime());
        assertEquals(Boolean.FALSE, item.getTag().getKit());
        assertEquals(Long.valueOf(19L), data.getTotalCount());
        assertEquals(Boolean.TRUE, data.getHasNextPage());
        assertEquals(Long.valueOf(10L), data.getNextOffset());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        // repeated params: item_status=NORMAL&item_status=BANNED
        assertTrue(c.query.contains("item_status=NORMAL&item_status=BANNED"), c.query);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("0", q.get("offset"));
        assertEquals("10", q.get("page_size"));
        assertEquals("1611311600", q.get("update_time_from"));
        assertEquals("1611311631", q.get("update_time_to"));
    }

    @Test
    void getMainItemListEndToEnd() {
        GetMainItemListRequest req = GetMainItemListRequest.builder()
                .directItemId(801931707L).build();
        ShopeeApiResponse<GetMainItemListResult> resp = new ShopeeProductApi(newClient())
                .getMainItemList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetMainItemListResult data = resp.requireData();
        assertEquals(1, data.getList().size());
        GetMainItemListResult.MappingEntry entry = data.getList().get(0);
        assertEquals(Long.valueOf(801931707L), entry.getDirectItemId());
        assertEquals(Long.valueOf(223009453L), entry.getMainShopId());
        assertEquals(Long.valueOf(843997552L), entry.getMainItemId());

        CapturedRequest c = captured.get(0);
        // JSON-style array value (sent percent-encoded; the local server's
        // getQuery() returns it decoded)
        assertTrue(c.query.contains("direct_item_id=[801931707]"),
                "query was: " + c.query);
        commonParams(splitQuery(c.query));
    }

    @Test
    void getDirectItemListEndToEnd() {
        GetDirectItemListRequest req = GetDirectItemListRequest.builder()
                .mainItemId(801931707L).build();
        ShopeeApiResponse<GetDirectItemListResult> resp = new ShopeeProductApi(newClient())
                .getDirectItemList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetDirectItemListResult data = resp.requireData();
        assertEquals(1, data.getList().size());
        GetDirectItemListResult.MainItemEntry entry = data.getList().get(0);
        assertEquals(Long.valueOf(801931707L), entry.getMainItemId());
        assertEquals(1, entry.getDirectItemList().size());
        assertEquals(Long.valueOf(224499453L), entry.getDirectItemList().get(0).getDirectShopId());
        assertEquals(Long.valueOf(843997552L), entry.getDirectItemList().get(0).getDirectItemId());

        CapturedRequest c = captured.get(0);
        assertTrue(c.query.contains("main_item_id=[801931707]"),
                "query was: " + c.query);
        commonParams(splitQuery(c.query));
    }

    @Test
    void searchItemEndToEnd() {
        SearchItemRequest req = SearchItemRequest.builder()
                .itemName("apple")
                .pageSize(10)
                .attributeStatus(2)
                .itemStatus(Arrays.asList(ItemStatus.NORMAL, ItemStatus.UNLIST))
                .deboostOnly(true)
                .build();
        ShopeeApiResponse<SearchItemResult> resp = new ShopeeProductApi(newClient())
                .searchItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        SearchItemResult data = resp.requireData();
        assertEquals(Arrays.asList(653211L, 564331L), data.getItemIdList());
        assertEquals("xsszxjcdeahx", data.getNextOffset());
        assertEquals(Long.valueOf(100L), data.getTotalCount());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertTrue(c.query.contains("item_status=NORMAL&item_status=UNLIST"), c.query);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("apple", q.get("item_name"));
        assertEquals("10", q.get("page_size"));
        assertEquals("2", q.get("attribute_status"));
        assertEquals("true", q.get("deboost_only"));
    }

    @Test
    void getBoostedListEndToEnd() {
        ShopeeApiResponse<GetBoostedListResult> resp = new ShopeeProductApi(newClient())
                .getBoostedList(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBoostedListResult data = resp.requireData();
        assertEquals(2, data.getItemList().size());
        assertEquals(Long.valueOf(3200139749L), data.getItemList().get(0).getItemId());
        assertEquals(Long.valueOf(59L), data.getItemList().get(0).getCoolDownSecond());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        // no business params, only the 5 common ones
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals(5, q.size());
    }

    @Test
    void categoryRecommendEndToEnd() {
        CategoryRecommendRequest req = CategoryRecommendRequest.builder()
                .itemName("海飞丝洗发水").build();
        ShopeeApiResponse<CategoryRecommendResult> resp = new ShopeeProductApi(newClient())
                .categoryRecommend(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        CategoryRecommendResult data = resp.requireData();
        assertEquals(Arrays.asList(1000734L, 1000382L, 100093L), data.getCategoryId());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("海飞丝洗发水", q.get("item_name"));
    }

    // ------------------------------------------------------------------
    // POST write endpoints (all against the local mock - no real data touched)
    // ------------------------------------------------------------------

    @Test
    void deleteItemEndToEnd() {
        ShopeeApiResponse<Void> resp = new ShopeeProductApi(newClient())
                .deleteItem(DeleteItemRequest.builder().itemId(34001L).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("application/json;charset=UTF-8", c.contentType);
        assertEquals("{\"item_id\":34001}", c.body);
        commonParams(splitQuery(c.query));
    }

    @Test
    void unlistItemEndToEnd() {
        UnlistItemRequest req = UnlistItemRequest.builder()
                .itemList(Arrays.asList(
                        UnlistItemEntry.builder().itemId(2300069665L).unlist(true).build(),
                        UnlistItemEntry.builder().itemId(2400143710L).unlist(false).build()))
                .build();
        ShopeeApiResponse<UnlistItemResult> resp = new ShopeeProductApi(newClient())
                .unlistItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        UnlistItemResult data = resp.requireData();
        assertEquals(1, data.getFailureList().size());
        assertEquals("Can't unlist item when item is under promotion",
                data.getFailureList().get(0).getFailedReason());
        assertEquals(Boolean.FALSE, data.getSuccessList().get(0).getUnlist());

        CapturedRequest c = captured.get(0);
        assertEquals(
                "{\"item_list\":[{\"item_id\":2300069665,\"unlist\":true},"
                        + "{\"item_id\":2400143710,\"unlist\":false}]}",
                c.body);
    }

    @Test
    void updatePriceEndToEnd() {
        UpdatePriceRequest req = UpdatePriceRequest.builder()
                .itemId(1000L)
                .priceList(Arrays.asList(
                        PriceUpdateEntry.builder().modelId(0L).originalPrice(11.11).build(),
                        PriceUpdateEntry.builder().modelId(3456L).originalPrice(22.22).build()))
                .build();
        ShopeeApiResponse<UpdatePriceResult> resp = new ShopeeProductApi(newClient())
                .updatePrice(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        UpdatePriceResult data = resp.requireData();
        assertEquals(Long.valueOf(3456L), data.getFailureList().get(0).getModelId());
        assertEquals(Double.valueOf(11.11), data.getSuccessList().get(0).getOriginalPrice());

        CapturedRequest c = captured.get(0);
        assertEquals(
                "{\"item_id\":1000,\"price_list\":[{\"model_id\":0,\"original_price\":11.11},"
                        + "{\"model_id\":3456,\"original_price\":22.22}]}",
                c.body);
    }

    @Test
    void updateStockEndToEnd() {
        UpdateStockRequest req = UpdateStockRequest.builder()
                .itemId(1000L)
                .stockList(Collections.singletonList(StockUpdateEntry.builder()
                        .modelId(0L)
                        .sellerStock(Collections.singletonList(SellerStockEntry.builder()
                                .locationId("VN10XX2UZ").stock(50L).build()))
                        .build()))
                .build();
        ShopeeApiResponse<UpdateStockResult> resp = new ShopeeProductApi(newClient())
                .updateStock(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        UpdateStockResult data = resp.requireData();
        assertEquals("VN10XX2UZ", data.getSuccessList().get(0).getLocationId());
        assertEquals(Long.valueOf(50L), data.getSuccessList().get(0).getStock());

        CapturedRequest c = captured.get(0);
        assertEquals(
                "{\"item_id\":1000,\"stock_list\":[{\"model_id\":0,\"seller_stock\":"
                        + "[{\"location_id\":\"VN10XX2UZ\",\"stock\":50}]}]}",
                c.body);
    }

    @Test
    void updateSipItemPriceEndToEnd() {
        UpdateSipItemPriceRequest req = UpdateSipItemPriceRequest.builder()
                .itemId(1000L)
                .sipItemPrice(Collections.singletonList(SipItemPriceEntry.builder()
                        .modelId(0L).sipItemPrice(99.5).build()))
                .build();
        ShopeeApiResponse<Void> resp = new ShopeeProductApi(newClient())
                .updateSipItemPrice(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals(
                "{\"item_id\":1000,\"sip_item_price\":[{\"model_id\":0,\"sip_item_price\":99.5}]}",
                c.body);
    }

    @Test
    void getCommentEndToEnd() {
        GetCommentRequest req = GetCommentRequest.builder()
                .itemId(16509872L)
                .commentId(120590834L)
                .pageSize(10)
                .build();
        ShopeeApiResponse<GetCommentResult> resp = new ShopeeProductApi(newClient())
                .getComment(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetCommentResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getMore());
        assertEquals("20", data.getNextCursor());
        assertEquals(1, data.getItemCommentList().size());
        GetCommentResult.ItemCommentEntry comment = data.getItemCommentList().get(0);
        assertEquals("120590834", comment.getCommentId());
        assertEquals("Very nice", comment.getComment());
        assertEquals(Integer.valueOf(5), comment.getRatingStar());
        assertEquals("EDITABLE", comment.getEditable());
        assertEquals(Boolean.FALSE, comment.getHidden());
        assertEquals("Thank you for your support.", comment.getCmtReply().getReply());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("16509872", q.get("item_id"));
        assertEquals("120590834", q.get("comment_id"));
        assertEquals("10", q.get("page_size"));
        assertNull(q.get("cursor"));
    }

    @Test
    void replyCommentEndToEnd() {
        ReplyCommentRequest req = ReplyCommentRequest.builder()
                .commentList(Collections.singletonList(ReplyCommentEntry.builder()
                        .commentId(1540927L)
                        .comment("Your smile is the direction of our efforts")
                        .build()))
                .build();
        ShopeeApiResponse<ReplyCommentResult> resp = new ShopeeProductApi(newClient())
                .replyComment(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        ReplyCommentResult data = resp.requireData();
        assertEquals(1, data.getResultList().size());
        assertEquals(Long.valueOf(1540927L), data.getResultList().get(0).getCommentId());

        CapturedRequest c = captured.get(0);
        assertEquals(
                "{\"comment_list\":[{\"comment_id\":1540927,"
                        + "\"comment\":\"Your smile is the direction of our efforts\"}]}",
                c.body);
    }

    @Test
    void boostItemEndToEnd() {
        BoostItemRequest req = BoostItemRequest.builder()
                .itemIdList(Arrays.asList(2300069665L, 3400138725L)).build();
        ShopeeApiResponse<BoostItemResult> resp = new ShopeeProductApi(newClient())
                .boostItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        BoostItemResult data = resp.requireData();
        assertEquals(Long.valueOf(2300069665L), data.getFailureList().get(0).getItemId());
        // success_list is an object with the item id list
        assertEquals(Collections.singletonList(3400138725L),
                data.getSuccessList().getItemIdList());

        CapturedRequest c = captured.get(0);
        assertEquals("{\"item_id_list\":[2300069665,3400138725]}", c.body);
    }

    @Test
    void getItemExtraInfoEndToEnd() {
        GetItemExtraInfoRequest req = GetItemExtraInfoRequest.builder()
                .itemIdList(Arrays.asList(2500139861L, 2400140868L)).build();
        ShopeeApiResponse<GetItemExtraInfoResult> resp = new ShopeeProductApi(newClient())
                .getItemExtraInfo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemExtraInfoResult data = resp.requireData();
        assertEquals(1, data.getItemList().size());
        GetItemExtraInfoResult.ItemExtraEntry entry = data.getItemList().get(0);
        assertEquals(Long.valueOf(2500139861L), entry.getItemId());
        assertEquals(Integer.valueOf(1), entry.getSale());
        assertEquals(Integer.valueOf(2), entry.getViews());
        assertEquals(Integer.valueOf(3), entry.getLikes());
        assertEquals(Double.valueOf(4), entry.getRatingStar());
        assertEquals(Integer.valueOf(5), entry.getCommentCount());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2500139861,2400140868", q.get("item_id_list"));
    }

    @Test
    void getDirectShopRecommendedPriceEndToEnd() {
        GetDirectShopRecommendedPriceRequest req = GetDirectShopRecommendedPriceRequest.builder()
                .mainItemId(843997552L)
                .directShopRegions("SG")
                .categoryId(1234L)
                .modelList(Collections.singletonList(DirectShopModelEntry.builder()
                        .modelId(1234L)
                        .tierIndex(Arrays.asList(0L, 1L))
                        .inputPrice(1000L)
                        .weight(1.1)
                        .build()))
                .enabledChannelIdList(28016L)
                .build();
        ShopeeApiResponse<GetDirectShopRecommendedPriceResult> resp = new ShopeeProductApi(newClient())
                .getDirectShopRecommendedPrice(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetDirectShopRecommendedPriceResult data = resp.requireData();
        assertEquals(1, data.getDirectItemPrice().size());
        GetDirectShopRecommendedPriceResult.DirectItemPrice price = data.getDirectItemPrice().get(0);
        assertEquals("SG", price.getRegion());
        assertEquals(Double.valueOf(1000.5),
                price.getItemModelPriceList().get(0).getPrice());
        assertEquals(Arrays.asList(0L, 1L), price.getItemModelPriceList().get(0).getTierIndex());

        CapturedRequest c = captured.get(0);
        // decoded by the local server: JSON array values
        assertTrue(c.query.contains("direct_shop_regions=[\"SG\"]"), c.query);
        assertTrue(c.query.contains("enabled_channel_id_list=[28016]"), c.query);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("843997552", q.get("main_item_id"));
        assertEquals("1234", q.get("category_id"));
    }

    @Test
    void getAttributeTreeEndToEnd() {
        GetAttributeTreeRequest req = GetAttributeTreeRequest.builder()
                .categoryIdList(1000734L, 1000382L)
                .language("en")
                .build();
        ShopeeApiResponse<GetAttributeTreeResult> resp = new ShopeeProductApi(newClient())
                .getAttributeTree(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetAttributeTreeResult data = resp.requireData();
        assertEquals(1, data.getList().size());
        GetAttributeTreeResult.CategoryAttributeEntry cat = data.getList().get(0);
        assertEquals(Long.valueOf(1000734L), cat.getCategoryId());
        GetAttributeTreeResult.AttributeNode node = cat.getAttributeTree().get(0);
        assertEquals(Long.valueOf(10000011L), node.getAttributeId());
        assertEquals("Brand", node.getName());
        assertEquals(Boolean.TRUE, node.getAttributeInfo().getSupportSearchValue());
        assertEquals("Nike", node.getAttributeValueList().get(0).getName());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1000734,1000382", q.get("category_ids"));
        assertEquals("en", q.get("language"));
    }

    @Test
    void registerBrandEndToEnd() {
        RegisterBrandRequest req = RegisterBrandRequest.builder()
                .originalBrandName("Nike")
                .categoryList(Collections.singletonList(1000734L))
                .productImage(BrandProductImage.builder()
                        .imageIdList(Collections.singletonList("a478a5b31c04f21f62026116b621687f"))
                        .build())
                .appLogoImageId("e04584942474784e99f6545316b0b82d")
                .brandWebsite("http://nike.com")
                .brandDescription("Nike, Inc. is a multinational corporation")
                .additionalInformation("Nike is the largest shoe manufacturer in the US")
                .pcLogoImageId("e04584942474784e99f6545316b0b82d")
                .brandRegion("US")
                .brandRegistrationWebsite("http://nike.com/registration")
                .build();
        ShopeeApiResponse<RegisterBrandResult> resp = new ShopeeProductApi(newClient())
                .registerBrand(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        RegisterBrandResult data = resp.requireData();
        assertEquals(Long.valueOf(1000795L), data.getBrandId());
        assertEquals("Nike", data.getOriginalBrandName());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertEquals("application/json;charset=UTF-8", c.contentType);
        // samples-win: the region field is wire-named brand_country
        assertTrue(c.body.contains("\"brand_country\":\"US\""), c.body);
        assertTrue(c.body.contains("\"product_image\":{\"image_id_list\":"
                + "[\"a478a5b31c04f21f62026116b621687f\"]}"), c.body);
    }

    @Test
    void getItemPromotionEndToEnd() {
        GetItemPromotionRequest req = GetItemPromotionRequest.builder()
                .itemIdList(2300069665L, 2400143710L).build();
        ShopeeApiResponse<GetItemPromotionResult> resp = new ShopeeProductApi(newClient())
                .getItemPromotion(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemPromotionResult data = resp.requireData();
        GetItemPromotionResult.SuccessEntry ok = data.getSuccessList().get(0);
        GetItemPromotionResult.PromotionEntry promo = ok.getPromotion().get(0);
        assertEquals(Long.valueOf(1540927L), promo.getPromotionId());
        assertEquals("ongoing", promo.getPromotionStaging());
        assertEquals(Double.valueOf(3600), promo.getPromotionPriceInfo().get(0).getPromotionPrice());
        assertEquals(Integer.valueOf(32),
                promo.getPromotionStockInfoV2().getSummaryInfo().getTotalReservedStock());
        assertEquals(Long.valueOf(2400143710L), data.getFailureList().get(0).getItemId());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("2300069665,2400143710", q.get("item_id_list"));
    }

    @Test
    void getItemViolationInfoEndToEnd() {
        GetItemViolationInfoRequest req = GetItemViolationInfoRequest.builder()
                .itemIdList(2300069665L).build();
        ShopeeApiResponse<GetItemViolationInfoResult> resp = new ShopeeProductApi(newClient())
                .getItemViolationInfo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemViolationInfoResult data = resp.requireData();
        GetItemViolationInfoResult.ItemViolationEntry entry = data.getItemList().get(0);
        assertEquals(ItemStatus.BANNED, entry.getItemStatus());
        assertEquals(Boolean.TRUE, entry.getDeboost());
        GetItemViolationInfoResult.ViolationDetail deboost = entry.getDeboostDetails().get(0);
        assertEquals("Wrong Category", deboost.getViolationReason());
        assertEquals("Health", deboost.getSuggestedCategory().get(0).getCategoryName());

        CapturedRequest c = captured.get(0);
        // decoded by the local server: bracketed array value
        assertTrue(c.query.contains("item_id_list=[2300069665]"), c.query);
    }

    @Test
    void getWeightRecommendationEndToEnd() {
        GetWeightRecommendationRequest req = GetWeightRecommendationRequest.builder()
                .itemName("paper")
                .coverImageId("e9a76cf159c3e7f12510a7017e120467")
                .categoryId(100061L)
                .attributeList(Collections.singletonList(WeightAttributeEntry.builder()
                        .attributeId(100019L)
                        .attributeValueList(Collections.singletonList(
                                WeightAttributeValueEntry.builder()
                                        .valueId(1009L)
                                        .originalValueName("value")
                                        .valueUnit("kg")
                                        .build()))
                        .build()))
                .brandId(100021L)
                .descriptionType("normal")
                .description("some description")
                .build();
        ShopeeApiResponse<GetWeightRecommendationResult> resp = new ShopeeProductApi(newClient())
                .getWeightRecommendation(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetWeightRecommendationResult data = resp.requireData();
        assertEquals(Arrays.asList(0.1, 0.5), data.getNormalWeightRange());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertTrue(c.body.contains("\"item_name\":\"paper\""), c.body);
        assertTrue(c.body.contains("\"brand_id\":100021"), c.body);
        assertTrue(c.body.contains("\"value_unit\":\"kg\""), c.body);
    }

    @Test
    void getRecommendAttributeEndToEnd() {
        GetRecommendAttributeRequest req = GetRecommendAttributeRequest.builder()
                .itemName("Ipone 11")
                .coverImageId("e9a76cf159c3e7f12510a7017e120467")
                .categoryId(14695L)
                .build();
        ShopeeApiResponse<GetRecommendAttributeResult> resp = new ShopeeProductApi(newClient())
                .getRecommendAttribute(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetRecommendAttributeResult data = resp.requireData();
        assertEquals(1, data.getAttributeList().size());
        GetRecommendAttributeResult.RecommendAttributeEntry attr = data.getAttributeList().get(0);
        assertEquals("Version", attr.getDisplayAttributeName());
        assertEquals("DROP_DOWN", attr.getInputType());
        assertEquals("Model Y", attr.getAttributeValueList().get(0).getDisplayValueName());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        // the client uses form-style query encoding: space -> '+'
        assertEquals("Ipone+11", q.get("item_name"));
        assertEquals("14695", q.get("category_id"));
    }

    @Test
    void getAllVehicleListEndToEnd() {
        GetAllVehicleListRequest req = GetAllVehicleListRequest.builder()
                .pageSize(10).offset(0).language("pt-br").build();
        ShopeeApiResponse<GetAllVehicleListResult> resp = new ShopeeProductApi(newClient())
                .getAllVehicleList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetAllVehicleListResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getHasNextPage());
        assertEquals(Long.valueOf(1L), data.getNextOffset());
        VehicleEntry vehicle = data.getVehicleList().get(0);
        assertEquals("Toyota", vehicle.getBrandName());
        assertEquals("Etios", vehicle.getModelName());
        assertEquals("2023", vehicle.getYearName());
        assertEquals("1.0", vehicle.getVersionName());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("10", q.get("page_size"));
        assertEquals("0", q.get("offset"));
        assertEquals("pt-br", q.get("language"));
    }

    @Test
    void getVehicleListByCompatibilityDetailEndToEnd() {
        GetVehicleListByCompatibilityDetailRequest req =
                GetVehicleListByCompatibilityDetailRequest.builder()
                        .compatibilityDetails("Brand")
                        .brandId(1234L).modelId(0L).yearId(0L)
                        .language("pt-br")
                        .build();
        ShopeeApiResponse<GetVehicleListByCompatibilityDetailResult> resp =
                new ShopeeProductApi(newClient())
                        .getVehicleListByCompatibilityDetail(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetVehicleListByCompatibilityDetailResult data = resp.requireData();
        assertEquals(3, data.getVehicleList().size());
        assertEquals("Chevrolet", data.getVehicleList().get(2).getBrandName());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("Brand", q.get("compatibility_details"));
        assertEquals("1234", q.get("brand_id"));
    }

    @Test
    void getAitemByPitemIdEndToEnd() {
        GetAitemByPitemIdRequest req = GetAitemByPitemIdRequest.builder()
                .pitemId(843997615L).build();
        ShopeeApiResponse<GetAitemByPitemIdResult> resp = new ShopeeProductApi(newClient())
                .getAitemByPitemId(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetAitemByPitemIdResult data = resp.requireData();
        assertEquals(2, data.getAitemList().size());
        GetAitemByPitemIdResult.AitemEntry aitem = data.getAitemList().get(0);
        assertEquals("SG", aitem.getAshopRegion());
        assertEquals(Long.valueOf(11055093L),
                aitem.getModelMappingList().get(0).getAmodelId());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("843997615", q.get("pitem_id"));
    }

    @Test
    void getBatchTaskResultEndToEnd() {
        GetBatchTaskResultRequest req = GetBatchTaskResultRequest.builder()
                .taskType(GetBatchTaskResultRequest.TaskType.PUBLISH_OUTLET)
                .taskId(900000001L)
                .build();
        ShopeeApiResponse<GetBatchTaskResultResult> resp = new ShopeeProductApi(newClient())
                .getBatchTaskResult(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetBatchTaskResultResult data = resp.requireData();
        assertEquals(Integer.valueOf(2), data.getPublishStatus());
        assertEquals(1, data.getSuccessList().size());
        assertEquals("model price is invalid", data.getFailedList().get(0).getFailedReason());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("3", q.get("task_type"));
        assertEquals("900000001", q.get("task_id"));
    }

    @Test
    void getModelListEndToEnd() {
        ShopeeApiResponse<GetModelListResult> resp = new ShopeeProductApi(newClient())
                .getModelList(GetModelListRequest.builder().itemId(178312L).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetModelListResult data = resp.requireData();
        assertEquals("color", data.getTierVariation().get(0).getName());
        GetModelListResult.ModelEntry model = data.getModel().get(0);
        assertEquals("blue bag", model.getModelSku());
        assertEquals("MODEL_NORMAL", model.getModelStatus());
        assertEquals(Arrays.asList(0), model.getTierIndex());
        assertEquals(Double.valueOf(100), model.getPriceInfo().get(0).getCurrentPrice());
        assertEquals("CNY", model.getPriceInfo().get(0).getSipItemPriceCurrency());
        assertEquals(Boolean.TRUE,
                model.getStockInfoV2().getSellerStock().get(0).getIfSaleable());
        assertEquals("0", model.getStockInfoV2().getShopeeStock().get(0).getStock());
        assertEquals(Integer.valueOf(11), model.getDimension().getPackageLength());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("178312", q.get("item_id"));
    }

    @Test
    void addModelEndToEnd() {
        AddModelRequest req = AddModelRequest.builder()
                .itemId(1000L)
                .modelList(Collections.singletonList(AddModelEntry.builder()
                        .tierIndex(Collections.singletonList(0))
                        .originalPrice(38.3)
                        .modelSku("SKU")
                        .sellerStock(Collections.singletonList(
                                AddModelEntry.AddModelStockEntry.builder().stock(0).build()))
                        .build()))
                .build();
        ShopeeApiResponse<AddModelResult> resp = new ShopeeProductApi(newClient())
                .addModel(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        AddModelResult data = resp.requireData();
        assertEquals(Long.valueOf(400001L), data.getModel().get(0).getModelId());
        assertEquals(Double.valueOf(52.4),
                data.getModel().get(0).getPriceInfo().get(0).getOriginalPrice());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertTrue(c.body.contains("\"item_id\":1000"), c.body);
        assertTrue(c.body.contains("\"tier_index\":[0]"), c.body);
        assertTrue(c.body.contains("\"original_price\":38.3"), c.body);
        assertTrue(c.body.contains("\"model_sku\":\"SKU\""), c.body);
    }

    @Test
    void updateModelEndToEnd() {
        UpdateModelRequest req = UpdateModelRequest.builder()
                .itemId(1000L)
                .model(Collections.singletonList(UpdateModelEntry.builder()
                        .modelId(1625698439L)
                        .modelSku("abc")
                        .weight(1.1)
                        .build()))
                .build();
        ShopeeApiResponse<Void> resp = new ShopeeProductApi(newClient())
                .updateModel(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"model_id\":1625698439"), c.body);
        assertTrue(c.body.contains("\"model\":[{\"model_id\""), c.body);
    }

    @Test
    void deleteModelEndToEnd() {
        ShopeeApiResponse<Void> resp = new ShopeeProductApi(newClient())
                .deleteModel(DeleteModelRequest.builder()
                        .itemId(1000L).modelId(3456L).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertEquals("{\"item_id\":1000,\"model_id\":3456}", c.body);
    }

    @Test
    void initTierVariationEndToEnd() {
        InitTierVariationRequest req = InitTierVariationRequest.builder()
                .itemId(43464493923L)
                .model(Collections.singletonList(AddModelEntry.builder()
                        .tierIndex(Collections.singletonList(0))
                        .originalPrice(38.3)
                        .modelSku("SKU")
                        .build()))
                .tierVariation(Collections.singletonList(TierVariationEntry.builder()
                        .name("Color")
                        .optionList(Collections.singletonList(
                                TierVariationEntry.TierVariationOptionEntry.builder()
                                        .option("Red")
                                        .build()))
                        .build()))
                .build();
        ShopeeApiResponse<InitTierVariationResult> resp = new ShopeeProductApi(newClient())
                .initTierVariation(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        InitTierVariationResult data = resp.requireData();
        assertEquals(Long.valueOf(43464493923L), data.getItemId());
        assertEquals("Color", data.getTierVariation().get(0).getName());
        assertEquals(Long.valueOf(43464493931L), data.getModel().get(0).getModelId());
        assertEquals(Arrays.asList(0, 0), data.getModel().get(0).getTierIndex());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"tier_variation\":[{\"name\":\"Color\""), c.body);
    }

    @Test
    void updateTierVariationEndToEnd() {
        UpdateTierVariationRequest req = UpdateTierVariationRequest.builder()
                .itemId(1000L)
                .tierVariation(Collections.singletonList(TierVariationEntry.builder()
                        .name("Color")
                        .optionList(Collections.singletonList(
                                TierVariationEntry.TierVariationOptionEntry.builder()
                                        .option("Red")
                                        .build()))
                        .build()))
                .build();
        ShopeeApiResponse<Void> resp = new ShopeeProductApi(newClient())
                .updateTierVariation(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"item_id\":1000"), c.body);
        assertTrue(c.body.contains("\"option\":\"Red\""), c.body);
    }

    @Test
    void getItemBaseInfoEndToEnd() {
        GetItemBaseInfoRequest req = GetItemBaseInfoRequest.builder()
                .itemIdList(34001L, 34002L)
                .needTaxInfo(true)
                .needComplaintPolicy(true)
                .build();
        ShopeeApiResponse<GetItemBaseInfoResult> resp = new ShopeeProductApi(newClient())
                .getItemBaseInfo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemBaseInfoResult data = resp.requireData();
        GetItemBaseInfoResult.ItemBaseEntry item = data.getItemList().get(0);
        assertEquals(Long.valueOf(34002L), item.getItemId());
        assertEquals(ItemStatus.NORMAL, item.getItemStatus());
        assertEquals("nike", item.getBrand().getOriginalBrandName());
        assertEquals(Boolean.TRUE, item.getPreOrder().getIsPreOrder());
        assertEquals(Double.valueOf(122.02), item.getPriceInfo().get(0).getOriginalPrice());
        // sample nests tax info inside the item entry
        assertEquals("", item.getTaxInfo().getNcm());

        CapturedRequest c = captured.get(0);
        // decoded by the local server: bracketed array value
        assertTrue(c.query.contains("item_id_list=[34001,34002]"), c.query);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("true", q.get("need_tax_info"));
        assertEquals("true", q.get("need_complaint_policy"));
    }

    @Test
    void getKitItemInfoEndToEnd() {
        ShopeeApiResponse<GetKitItemInfoResult> resp = new ShopeeProductApi(newClient())
                .getKitItemInfo(GetKitItemInfoRequest.builder().itemId(885138291L).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetKitItemInfoResult.KitProductInfo info = resp.requireData().getProductInfo();
        assertEquals(Long.valueOf(885138291L), info.getItemId());
        assertEquals(ItemStatus.NORMAL, info.getItemStatus());
        assertEquals("1:1", info.getImage().getImageRatio());
        assertEquals(Long.valueOf(107290L), info.getCategoryId());
        GetKitItemInfoResult.KitModelInfoEntry model = info.getModelList().get(0);
        assertEquals(Long.valueOf(19250366170L), model.getModelId());
        assertEquals(Boolean.FALSE,
                model.getComponentList().get(0).getMainComponent());
        assertEquals(Boolean.FALSE, info.getSyncSetting().getAutoSyncDts());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("885138291", q.get("item_id"));
    }

    @Test
    void getKitItemLimitEndToEnd() {
        ShopeeApiResponse<GetKitItemLimitResult> resp = new ShopeeProductApi(newClient())
                .getKitItemLimit(GetKitItemLimitRequest.builder().categoryId(400055L).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetKitItemLimitResult data = resp.requireData();
        assertEquals(Double.valueOf(5.5), data.getPriceLimit().getMinLimit());
        assertEquals(Long.valueOf(99L), data.getItemNameLengthLimit().getMaxLimit());
        assertEquals(Long.valueOf(10L), data.getItemImageCountLimit().getMaxLimit());
        assertEquals(Double.valueOf(32),
                data.getDescriptionLimit().getDescriptionImageAspectRatioMax());
        assertEquals(Boolean.TRUE, data.getWeightLimit().getWeightMandatory());
        assertEquals(Integer.valueOf(30),
                data.getDtsLimit().getDaysToShipLimit().getMaxLimit());
        assertEquals(Integer.valueOf(10),
                data.getComponentCountLimitOfSingleModel().getMaxLimit());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("400055", q.get("category_id"));
    }

    @Test
    void addKitItemEndToEnd() {
        AddKitItemRequest req = AddKitItemRequest.builder()
                .itemSetting(KitItemSetting.builder()
                        .itemName("item name sample")
                        .images(KitImageEntry.builder()
                                .imageIdList(Collections.singletonList("br-11134207"))
                                .build())
                        .descriptionType("normal")
                        .description("item description sample")
                        .modelList(Collections.singletonList(KitModelEntry.builder()
                                .tierIndex(Collections.singletonList(0))
                                .modelSku("model sku sample")
                                .originalPrice(38.3)
                                .componentList(Collections.singletonList(KitComponentEntry.builder()
                                        .componentItemId(892568916L)
                                        .componentModelId(8501462426L)
                                        .quantity(2)
                                        .mainComponent(true)
                                        .build()))
                                .build()))
                        .build())
                .syncSetting(KitSyncSetting.builder().autoSyncDts(true).build())
                .build();
        ShopeeApiResponse<AddKitItemResult> resp = new ShopeeProductApi(newClient())
                .addKitItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(892571491L), resp.requireData().getItemId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertTrue(c.body.contains("\"item_setting\":{\"item_name\":\"item name sample\""),
                c.body);
        assertTrue(c.body.contains("\"component_item_id\":892568916"), c.body);
        assertTrue(c.body.contains("\"sync_setting\":{\"auto_sync_dts\":true}"), c.body);
    }

    @Test
    void updateKitItemEndToEnd() {
        UpdateKitItemRequest req = UpdateKitItemRequest.builder()
                .itemId(28001430L)
                .itemSetting(KitItemSetting.builder()
                        .itemName("item name sample")
                        .images(KitImageEntry.builder()
                                .imageIdList(Collections.singletonList("br-11134207"))
                                .build())
                        .descriptionType("normal")
                        .description("item description sample")
                        .modelList(Collections.singletonList(KitModelEntry.builder()
                                .modelId(19250366170L)
                                .tierIndex(Collections.singletonList(0))
                                .modelSku("model sku sample")
                                .originalPrice(38.3)
                                .componentList(Collections.singletonList(KitComponentEntry.builder()
                                        .componentItemId(892568916L)
                                        .componentModelId(8501462426L)
                                        .quantity(2)
                                        .mainComponent(true)
                                        .build()))
                                .build()))
                        .build())
                .build();
        ShopeeApiResponse<Void> resp = new ShopeeProductApi(newClient())
                .updateKitItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"item_id\":28001430"), c.body);
        assertTrue(c.body.contains("\"model_id\":19250366170"), c.body);
    }

    @Test
    void getSizeChartListEndToEnd() {
        ShopeeApiResponse<GetSizeChartListResult> resp = new ShopeeProductApi(newClient())
                .getSizeChartList(GetSizeChartListRequest.builder()
                        .categoryId(100087L).pageSize(10).build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetSizeChartListResult data = resp.requireData();
        assertEquals(Integer.valueOf(3), data.getTotalCount());
        assertEquals(Long.valueOf(700024641L), data.getSizeChartList().get(0).getSizeChartId());
        assertEquals("", data.getNextCursor());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("100087", q.get("category_id"));
        assertEquals("10", q.get("page_size"));
        // empty values are omitted from the wire query
        assertNull(q.get("cursor"));
    }

    @Test
    void getSizeChartDetailEndToEnd() {
        ShopeeApiResponse<GetSizeChartDetailResult> resp = new ShopeeProductApi(newClient())
                .getSizeChartDetail(GetSizeChartDetailRequest.builder()
                        .sizeChartId(700024639L).build(), SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetSizeChartDetailResult data = resp.requireData();
        assertEquals(Long.valueOf(700024639L), data.getSizeChartId());
        assertEquals("testtestt", data.getSizeChartName());
        GetSizeChartDetailResult.SizeChartColumnEntry first =
                data.getSizeChartTable().getColumnList().get(0);
        assertEquals("Input Single Number", first.getMeasurement().getInputType());
        assertEquals(Double.valueOf(1),
                first.getMeasurementValueList().get(0).getValue());
        GetSizeChartDetailResult.SizeChartColumnEntry second =
                data.getSizeChartTable().getColumnList().get(1);
        assertEquals(Double.valueOf(12),
                second.getMeasurementValueList().get(0).getMinValue());
        assertEquals(Double.valueOf(13),
                second.getMeasurementValueList().get(0).getMaxValue());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("700024639", q.get("size_chart_id"));
    }

    @Test
    void getVariationsEndToEnd() {
        ShopeeApiResponse<GetVariationsResult> resp = new ShopeeProductApi(newClient())
                .getVariations(GetVariationsRequest.builder().categoryId(14646L).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        // payload lives under the "data" envelope field
        GetVariationsResult data = resp.requireData();
        assertEquals("color", data.getStandardiseVariationList().get(0).getVariationName());
        GetVariationsResult.StandardiseVariationGroupEntry group =
                data.getStandardiseVariationList().get(0).getVariationGroupList().get(0);
        assertEquals(Long.valueOf(849982774362112L), group.getVariationGroupId());
        assertEquals("color-Green",
                group.getVariationOptionList().get(0).getVariationOptionName());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("14646", q.get("category_id"));
    }

    @Test
    void getItemContentDiagnosisResultEndToEnd() {
        GetItemContentDiagnosisResultRequest req = GetItemContentDiagnosisResultRequest.builder()
                .itemIdList(Arrays.asList(10760653L, 843988729L))
                .build();
        ShopeeApiResponse<GetItemContentDiagnosisResult> resp = new ShopeeProductApi(newClient())
                .getItemContentDiagnosisResult(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemContentDiagnosisResult data = resp.requireData();
        assertEquals(Integer.valueOf(3),
                data.getSuccessItemList().get(0).getQualityLevel());
        assertEquals(2, data.getSuccessItemList().get(1).getUnfinishedTask().size());
        assertEquals(Integer.valueOf(10),
                data.getSuccessItemList().get(1).getUnfinishedTask().get(0).getIssueType());
        assertEquals("Add video",
                data.getSuccessItemList().get(1).getUnfinishedTask().get(0).getSuggestion());
        assertEquals(Long.valueOf(843988729L),
                data.getFailureItemList().get(0).getItemId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertTrue(c.body.contains("\"item_id_list\":[10760653,843988729]"), c.body);
    }

    @Test
    void getItemListByContentDiagnosisEndToEnd() {
        GetItemListByContentDiagnosisRequest req = GetItemListByContentDiagnosisRequest.builder()
                .pageSize(5)
                .qualityLevel(Arrays.asList(1, 2))
                .issueType(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11))
                .build();
        ShopeeApiResponse<GetItemListByContentDiagnosisResult> resp =
                new ShopeeProductApi(newClient()).getItemListByContentDiagnosis(req,
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemListByContentDiagnosisResult data = resp.requireData();
        assertEquals(Long.valueOf(3L), data.getTotalCount());
        assertEquals(Boolean.TRUE, data.getHasNextPage());
        assertEquals("2150094574", data.getNextOffset());
        assertEquals(Long.valueOf(2150094574L), data.getItemList().get(0).getItemId());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"page_size\":5"), c.body);
        assertTrue(c.body.contains("\"quality_level\":[1,2]"), c.body);
        assertTrue(c.body.contains("\"issue_type\":[1,2,3,4,5,6,7,8,9,10,11]"), c.body);
    }

    @Test
    void searchAttributeValueListEndToEnd() {
        SearchAttributeValueListRequest req = SearchAttributeValueListRequest.builder()
                .attributeId(5357L)
                .valueName("red")
                .limit(100L)
                .build();
        ShopeeApiResponse<SearchAttributeValueListResult> resp =
                new ShopeeProductApi(newClient()).searchAttributeValueList(req,
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        SearchAttributeValueListResult data = resp.requireData();
        assertEquals(Long.valueOf(38173L), data.getValueList().get(0).getValueId());
        assertEquals("Red wine", data.getValueList().get(1).getValueName());
        assertEquals(Long.valueOf(123456L), data.getPageInfo().getCursor());
        assertEquals(Boolean.TRUE, data.getPageInfo().getHasNext());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"attribute_id\":5357"), c.body);
        assertTrue(c.body.contains("\"value_name\":\"red\""), c.body);
        assertTrue(c.body.contains("\"cursor\":0"), c.body);
        assertTrue(c.body.contains("\"limit\":100"), c.body);
    }

    @Test
    void getProductCertificationRuleEndToEnd() {
        GetProductCertificationRuleRequest req = GetProductCertificationRuleRequest.builder()
                .categoryId(14646L)
                .attributeList(Collections.singletonList(
                        CertificationAttributeEntry.builder()
                                .attributeId(5357L)
                                .attributeValueList(Collections.singletonList(
                                        CertificationAttributeValueEntry.builder()
                                                .valueId(38173L)
                                                .originalValueName("Red")
                                                .valueUnit("kg")
                                                .build()))
                                .build()))
                .build();
        ShopeeApiResponse<GetProductCertificationRuleResult> resp =
                new ShopeeProductApi(newClient()).getProductCertificationRule(req,
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetProductCertificationRuleResult data = resp.requireData();
        assertEquals(Long.valueOf(3L),
                data.getCertificationRuleList().get(0).getCertificationType());
        assertEquals(Boolean.TRUE,
                data.getCertificationRuleList().get(0).getIsMandatory());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"category_id\":14646"), c.body);
        assertTrue(c.body.contains("\"attribute_id\":5357"), c.body);
        assertTrue(c.body.contains("\"value_id\":38173"), c.body);
        assertTrue(c.body.contains("\"original_value_name\":\"Red\""), c.body);
    }

    @Test
    void searchUnpackagedModelListEndToEnd() {
        SearchUnpackagedModelListRequest req = SearchUnpackagedModelListRequest.builder()
                .pageSize(2)
                .itemName("JIT")
                .build();
        ShopeeApiResponse<SearchUnpackagedModelListResult> resp =
                new ShopeeProductApi(newClient()).searchUnpackagedModelList(req,
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        SearchUnpackagedModelListResult data = resp.requireData();
        assertEquals(Integer.valueOf(13), data.getTotalCount());
        assertEquals("1742200912,14254207168", data.getNextCursor());
        assertEquals(Long.valueOf(14254207169L), data.getModelList().get(0).getModelId());
        assertEquals("844078646_14254207169",
                data.getModelList().get(0).getUnpackagedSkuId());

        CapturedRequest c = captured.get(0);
        // filters omitted when null
        assertTrue(c.body.contains("\"page_size\":2"), c.body);
        assertTrue(c.body.contains("\"item_name\":\"JIT\""), c.body);
        assertFalse(c.body.contains("item_id"), c.body);
    }

    @Test
    void generateKitImageEndToEnd() {
        GenerateKitImageRequest req = GenerateKitImageRequest.builder()
                .componentList(Collections.singletonList(KitImageComponentEntry.builder()
                        .componentItemId(892568916L)
                        .componentModelId(8501462426L)
                        .build()))
                .build();
        ShopeeApiResponse<GenerateKitImageResult> resp = new ShopeeProductApi(newClient())
                .generateKitImage(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals("https://cf.shopee.cn/file/kit-image-abc",
                resp.requireData().getKitImage());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"component_item_id\":892568916"), c.body);
        assertTrue(c.body.contains("\"component_model_id\":8501462426"), c.body);
    }

    @Test
    void getItemTenureInfoEndToEnd() {
        ShopeeApiResponse<GetItemTenureInfoResult> resp = new ShopeeProductApi(newClient())
                .getItemTenureInfo(GetItemTenureInfoRequest.builder().itemId(123456L).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetItemTenureInfoResult data = resp.requireData();
        assertEquals(Boolean.TRUE, data.getTenureSetting().getToggleStatus());
        assertEquals(Integer.valueOf(12), data.getTenureSetting().getTenureKey());
        assertEquals(Arrays.asList(3, 6, 12), data.getMetadata().getSsplPossibleTenures());
        assertEquals(Boolean.TRUE, data.getMetadata().getCanChangeTenures());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"item_id\":123456"), c.body);
    }

    @Test
    void setItemTenureInfoEndToEnd() {
        SetItemTenureInfoRequest req = SetItemTenureInfoRequest.builder()
                .itemId(123456789L)
                .tenureKey(3)
                .optOut(true)
                .build();
        ShopeeApiResponse<SetItemTenureInfoResult> resp = new ShopeeProductApi(newClient())
                .setItemTenureInfo(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(123456789L), resp.requireData().getItemId());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"item_id\":123456789"), c.body);
        assertTrue(c.body.contains("\"tenure_key\":3"), c.body);
        assertTrue(c.body.contains("\"opt_out\":true"), c.body);
    }

    @Test
    void getMartItemMappingByIdEndToEnd() {
        GetMartItemMappingByIdRequest req = GetMartItemMappingByIdRequest.builder()
                .martItemId(900001L)
                .outletShopIdList(Arrays.asList(100001L))
                .build();
        ShopeeApiResponse<GetMartItemMappingResult> resp = new ShopeeProductApi(newClient())
                .getMartItemMappingById(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetMartItemMappingResult data = resp.requireData();
        GetMartItemMappingResult.MartItemMappingEntry mapping = data.getItemMappingList().get(0);
        assertEquals(Long.valueOf(900001L), mapping.getMartItemId());
        assertEquals(Long.valueOf(910001L), mapping.getOutletItemId());
        assertEquals(2, mapping.getModelMapping().size());
        assertEquals(Long.valueOf(8501462426L),
                mapping.getModelMapping().get(0).getMartModelId());
        assertTrue(data.getItemMappingList().get(1).getModelMapping().isEmpty());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"mart_item_id\":900001"), c.body);
        assertTrue(c.body.contains("\"outlet_shop_id_list\":[100001]"), c.body);
    }

    @Test
    void getMartItemByOutletItemIdEndToEnd() {
        ShopeeApiResponse<GetMartItemMappingResult> resp = new ShopeeProductApi(newClient())
                .getMartItemByOutletItemId(
                        GetMartItemByOutletItemIdRequest.builder().outletItemId(910001L).build(),
                        SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(900001L),
                resp.requireData().getItemMappingList().get(0).getMartItemId());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"outlet_item_id\":910001"), c.body);
    }

    @Test
    void batchUpdateOutletPriceEndToEnd() {
        BatchUpdateOutletPriceRequest req = BatchUpdateOutletPriceRequest.builder()
                .itemList(Collections.singletonList(
                        BatchUpdateOutletPriceRequest.BatchUpdateOutletPriceItemEntry.builder()
                                .outletShopId(100001L)
                                .itemId(910001L)
                                .priceList(Collections.singletonList(
                                        BatchUpdateOutletPriceRequest
                                                .BatchUpdateOutletPriceModelEntry.builder()
                                                .modelId(0L)
                                                .originalPrice(52.4)
                                                .build()))
                                .build()))
                .build();
        ShopeeApiResponse<BatchTaskIdResult> resp = new ShopeeProductApi(newClient())
                .batchUpdateOutletPrice(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(900000001L), resp.requireData().getTaskId());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertTrue(c.body.contains("\"outlet_shop_id\":100001"), c.body);
        assertTrue(c.body.contains("\"original_price\":52.4"), c.body);
    }

    @Test
    void batchUpdateOutletStockEndToEnd() {
        BatchUpdateOutletStockRequest req = BatchUpdateOutletStockRequest.builder()
                .itemList(Collections.singletonList(
                        BatchUpdateOutletStockRequest.BatchUpdateOutletStockItemEntry.builder()
                                .outletShopId(100001L)
                                .itemId(910001L)
                                .stockList(Collections.singletonList(
                                        BatchUpdateOutletStockRequest
                                                .BatchUpdateOutletStockModelEntry.builder()
                                                .modelId(0L)
                                                .sellerStock(Collections.singletonList(
                                                        SellerStockEntry.builder()
                                                                .locationId("")
                                                                .stock(10L)
                                                                .build()))
                                                .build()))
                                .build()))
                .build();
        ShopeeApiResponse<BatchTaskIdResult> resp = new ShopeeProductApi(newClient())
                .batchUpdateOutletStock(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(900000002L), resp.requireData().getTaskId());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"stock_list\""), c.body);
        assertTrue(c.body.contains("\"stock\":10"), c.body);
    }

    @Test
    void batchPublishItemToOutletShopEndToEnd() {
        BatchPublishItemToOutletShopRequest.OutletPublishItemEntry publish =
                BatchPublishItemToOutletShopRequest.OutletPublishItemEntry.builder()
                        .outletItemId(910001L)
                        .model(Collections.singletonList(
                                BatchPublishItemToOutletShopRequest.OutletPublishModelEntry
                                        .builder()
                                        .relateMartModelId(8501462426L)
                                        .modelStatus("MODEL_NORMAL")
                                        .originalPrice(52.4)
                                        .sellerStock(Collections.singletonList(
                                                SellerStockEntry.builder()
                                                        .locationId("").stock(10L).build()))
                                        .preOrder(ModelPreOrderEntry.builder()
                                                .isPreOrder(false).daysToShip(3).build())
                                        .build()))
                        .logisticInfo(Collections.singletonList(
                                BatchPublishItemToOutletShopRequest.OutletLogisticEntry
                                        .builder().logisticId(90003L).enabled(true)
                                        .shippingFee(5.0).sizeId(0L).isFree(false).build()))
                        .purchaseLimitInfo(
                                BatchPublishItemToOutletShopRequest.PurchaseLimitInfoEntry
                                        .builder().minPurchaseLimit(1)
                                        .maxPurchaseLimit(
                                                BatchPublishItemToOutletShopRequest
                                                        .MaxPurchaseLimitEntry.builder()
                                                        .purchaseLimit(10).build())
                                        .build())
                        .build();
        BatchPublishItemToOutletShopRequest req =
                BatchPublishItemToOutletShopRequest.builder()
                        .itemList(Collections.singletonList(
                                BatchPublishItemToOutletShopRequest
                                        .BatchPublishItemToOutletShopItemEntry.builder()
                                        .martItemId(900001L)
                                        .outletShopId(100001L)
                                        .publishItem(publish)
                                        .build()))
                        .build();
        ShopeeApiResponse<BatchTaskIdResult> resp = new ShopeeProductApi(newClient())
                .batchPublishItemToOutletShop(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(900000003L), resp.requireData().getTaskId());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"mart_item_id\":900001"), c.body);
        assertTrue(c.body.contains("\"relate_mart_model_id\":8501462426"), c.body);
        assertTrue(c.body.contains("\"purchase_limit\":10"), c.body);
    }

    @Test
    void publishItemToOutletShopEndToEnd() {
        BatchPublishItemToOutletShopRequest.OutletPublishItemEntry publish =
                BatchPublishItemToOutletShopRequest.OutletPublishItemEntry.builder()
                        .outletItemId(910001L)
                        .model(Collections.singletonList(
                                BatchPublishItemToOutletShopRequest.OutletPublishModelEntry
                                        .builder()
                                        .relateMartModelId(8501462426L)
                                        .modelStatus("MODEL_NORMAL")
                                        .originalPrice(52.4)
                                        .sellerStock(Collections.singletonList(
                                                SellerStockEntry.builder()
                                                        .locationId("").stock(10L).build()))
                                        .preOrder(ModelPreOrderEntry.builder()
                                                .isPreOrder(false).daysToShip(3).build())
                                        .build()))
                        .logisticInfo(Collections.singletonList(
                                BatchPublishItemToOutletShopRequest.OutletLogisticEntry
                                        .builder().logisticId(90003L).enabled(true).build()))
                        .purchaseLimitInfo(
                                BatchPublishItemToOutletShopRequest.PurchaseLimitInfoEntry
                                        .builder().minPurchaseLimit(1)
                                        .maxPurchaseLimit(
                                                BatchPublishItemToOutletShopRequest
                                                        .MaxPurchaseLimitEntry.builder()
                                                        .purchaseLimit(10).build())
                                        .build())
                        .build();
        PublishItemToOutletShopRequest req = PublishItemToOutletShopRequest.builder()
                .martItemId(900001L)
                .outletShopId(100001L)
                .publishItem(publish)
                .build();
        ShopeeApiResponse<BatchTaskIdResult> resp = new ShopeeProductApi(newClient())
                .publishItemToOutletShop(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(900000005L), resp.requireData().getTaskId());

        CapturedRequest c = captured.get(0);
        // single item, not wrapped in item_list
        assertTrue(c.body.contains("\"mart_item_id\":900001"), c.body);
        assertFalse(c.body.contains("item_list"), c.body);
    }

    @Test
    void batchAddItemEndToEnd() {
        BatchAddItemRequest req = BatchAddItemRequest.builder()
                .itemList(Collections.singletonList(
                        BatchAddItemRequest.BatchAddItemEntry.builder()
                                .itemName("Item Name Example")
                                .originalPrice(123.3)
                                .weight(1.1)
                                .itemStatus("UNLIST")
                                .condition("NEW")
                                .categoryId(14695L)
                                .description("item description test")
                                .image(BatchAddItemRequest.ItemImageEntry.builder()
                                        .imageIdList(Collections.singletonList("br-11134207"))
                                        .imageRatio("1:1")
                                        .build())
                                .logisticInfo(Collections.singletonList(
                                        BatchAddItemRequest.LogisticChannelEntry.builder()
                                                .logisticId(80101L)
                                                .enabled(true)
                                                .shippingFee(23.12)
                                                .sizeId(0L)
                                                .isFree(false)
                                                .build()))
                                .sellerStock(Collections.singletonList(
                                        SellerStockEntry.builder().locationId("").stock(10L).build()))
                                .dimension(ModelDimensionEntry.builder()
                                        .packageHeight(11).packageLength(11)
                                        .packageWidth(11).build())
                                .build()))
                .build();
        ShopeeApiResponse<BatchTaskIdResult> resp = new ShopeeProductApi(newClient())
                .batchAddItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertEquals(Long.valueOf(900000004L), resp.requireData().getTaskId());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"item_name\":\"Item Name Example\""), c.body);
        assertTrue(c.body.contains("\"category_id\":14695"), c.body);
        assertTrue(c.body.contains("\"package_length\":11"), c.body);
    }

    @Test
    void getSspDetailEndToEnd() {
        GetSspDetailRequest req = GetSspDetailRequest.builder()
                .sspId(1000000000L)
                .csspId(400012701718692L)
                .build();
        ShopeeApiResponse<GetSspDetailResult> resp = new ShopeeProductApi(newClient())
                .getSspDetail(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        SspInfoEntry info = resp.requireData().getSspInfo();
        assertEquals("wireless headphones", info.getTitle());
        assertEquals(Long.valueOf(100001L),
                info.getCategoryPath().get(0).getCategoryId());
        assertEquals("Black", info.getAttributes().get(0)
                .getAttrValInfo().get(0).getAttrVal());
        assertEquals(Long.valueOf(400012701718692L),
                info.getCssps().get(0).getCsspId());
        assertEquals(Collections.singletonList(0),
                info.getCssps().get(0).getTierIndices());
        assertEquals("Audio", info.getCssps().get(0).getBrandName());
        assertEquals(Integer.valueOf(1), info.getProfileType());

        CapturedRequest c = captured.get(0);
        Map<String, String> q = commonParams(splitQuery(c.query));
        assertEquals("1000000000", q.get("ssp_id"));
        assertEquals("400012701718692", q.get("cssp_id"));
    }

    @Test
    void getSspRecommendationEndToEnd() {
        ShopeeApiResponse<GetSspRecommendationResult> resp = new ShopeeProductApi(newClient())
                .getSspRecommendation(SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        GetSspRecommendationResult data = resp.requireData();
        assertEquals(Long.valueOf(1000000000L),
                data.getAutoEnrollItems().get(0).getItemId());
        assertEquals(Long.valueOf(1000000001L),
                data.getAutoEnrollItems().get(0).getModelCssp().getModelId());
        assertEquals(1, data.getPossibleToBeEnrollItems().size());
        assertEquals(Integer.valueOf(1786588000), data.getAutoEnrollTime());

        CapturedRequest c = captured.get(0);
        assertEquals("GET", c.method);
        assertTrue(c.body.isEmpty(), c.body);
    }

    @Test
    void searchSspListEndToEnd() {
        SearchSspListRequest req = SearchSspListRequest.builder()
                .title("wireless headphones")
                .build();
        ShopeeApiResponse<SearchSspListResult> resp = new ShopeeProductApi(newClient())
                .searchSspList(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        SspInfoEntry ssp = resp.requireData().getSspList().get(0);
        assertEquals(Long.valueOf(1000000000L), ssp.getSspId());
        assertEquals("Standardized product description", ssp.getDescription());
        assertEquals("Color", ssp.getTierVariation().get(0).getName());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertTrue(c.body.contains("\"title\":\"wireless headphones\""), c.body);
        assertFalse(c.body.contains("image_id_list"), c.body);
    }

    @Test
    void linkItemToSspEndToEnd() {
        LinkItemToSspRequest req = LinkItemToSspRequest.builder()
                .itemId(3603897037L)
                .modelCsspPairs(Collections.singletonList(ModelCsspPairEntry.builder()
                        .modelId(260003143310L)
                        .csspId(8122415000010099L)
                        .sspId(22865L)
                        .build()))
                .build();
        ShopeeApiResponse<Void> resp = new ShopeeProductApi(newClient())
                .linkItemToSsp(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"item_id\":3603897037"), c.body);
        assertTrue(c.body.contains("\"model_cssp_pairs\":[{\"model_id\":260003143310,"
                + "\"cssp_id\":8122415000010099,\"ssp_id\":22865}]"), c.body);
    }

    @Test
    void unlinkItemFromSspEndToEnd() {
        UnlinkItemFromSspRequest req = UnlinkItemFromSspRequest.builder()
                .itemId(3944904935L)
                .modelCsspPairs(Collections.singletonList(ModelCsspPairEntry.builder()
                        .modelId(260003143310L)
                        .csspId(8122415000010099L)
                        .sspId(22865L)
                        .build()))
                .build();
        ShopeeApiResponse<Void> resp = new ShopeeProductApi(newClient())
                .unlinkItemFromSsp(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        assertNull(resp.getData());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"item_id\":3944904935"), c.body);
        assertTrue(c.body.contains("\"cssp_id\":8122415000010099"), c.body);
    }

    @Test
    void addItemEndToEnd() {
        AddItemRequest req = AddItemRequest.builder()
                .itemName("Item Name Example")
                .originalPrice(123.3)
                .weight(1.1)
                .itemStatus("UNLIST")
                .condition("NEW")
                .categoryId(14695L)
                .description("item description test")
                .image(BatchAddItemRequest.ItemImageEntry.builder()
                        .imageIdList(Collections.singletonList("br-11134207"))
                        .imageRatio("1:1")
                        .build())
                .logisticInfo(Collections.singletonList(
                        BatchAddItemRequest.LogisticChannelEntry.builder()
                                .logisticId(80101L)
                                .enabled(true)
                                .shippingFee(23.12)
                                .sizeId(0L)
                                .isFree(false)
                                .build()))
                .attributeList(Collections.singletonList(
                        CertificationAttributeEntry.builder()
                                .attributeId(4990L)
                                .attributeValueList(Collections.singletonList(
                                        CertificationAttributeValueEntry.builder()
                                                .valueId(32142L)
                                                .originalValueName("Brand")
                                                .valueUnit("kg")
                                                .build()))
                                .build()))
                .sellerStock(Collections.singletonList(
                        SellerStockEntry.builder().locationId("").stock(10L).build()))
                .dimension(ModelDimensionEntry.builder()
                        .packageHeight(11).packageLength(11).packageWidth(11).build())
                .build();
        ShopeeApiResponse<AddItemResult> resp = new ShopeeProductApi(newClient())
                .addItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        AddItemResult data = resp.requireData();
        assertEquals(Long.valueOf(3000142341L), data.getItemId());
        assertEquals("Hello Product", data.getItemName());
        assertEquals("NORMAL", data.getItemStatus());
        assertEquals(Double.valueOf(148.02), data.getPriceInfo().getCurrentPrice());
        assertEquals(1, data.getAttributes().size());
        assertEquals("Samsung ID", data.getAttributes().get(0)
                .getAttributeValueList().get(0).getOriginalValueName());
        assertEquals(Long.valueOf(88014L),
                data.getLogisticInfo().get(0).getLogisticId());
        assertEquals(Integer.valueOf(15), data.getVideoInfo().get(0).getDuration());
        assertEquals("ONE_YEAR", data.getComplaintPolicy().getWarrantyTime());

        CapturedRequest c = captured.get(0);
        assertEquals("POST", c.method);
        assertTrue(c.body.contains("\"item_name\":\"Item Name Example\""), c.body);
        assertTrue(c.body.contains("\"category_id\":14695"), c.body);
        assertTrue(c.body.contains("\"original_price\":123.3"), c.body);
        assertTrue(c.body.contains("\"attribute_id\":4990"), c.body);
        assertTrue(c.body.contains("\"image_ratio\":\"1:1\""), c.body);
    }

    @Test
    void updateItemEndToEnd() {
        UpdateItemRequest req = UpdateItemRequest.builder()
                .itemId(2800143058L)
                .itemName("Hello QdlHimD4nto0OGIQ")
                .description("Hello product product WlQPdMV4SlVoG7QD1v0fEecNoCVEBNx6")
                .weight(0.9)
                .categoryId(34106L)
                .itemStatus("UNLIST")
                .condition("USED")
                .itemSku("abc")
                .image(BatchAddItemRequest.ItemImageEntry.builder()
                        .imageIdList(Collections.singletonList("br-11134207"))
                        .imageRatio("3:4")
                        .build())
                .preOrder(ModelPreOrderEntry.builder()
                        .isPreOrder(true).daysToShip(7).build())
                .dimension(ModelDimensionEntry.builder()
                        .packageHeight(13).packageLength(12).packageWidth(14).build())
                .isBcrs(true)
                .bcrsSetting(BcrsSettingEntry.builder()
                        .containerUnitList(Collections.singletonList(
                                BcrsSettingEntry.BcrsContainerUnitEntry.builder()
                                        .quantityPerPack(12)
                                        .volume(600)
                                        .build()))
                        .build())
                .build();
        ShopeeApiResponse<UpdateItemResult> resp = new ShopeeProductApi(newClient())
                .updateItem(req, SHOP_ID, SHOP_TOKEN);

        assertTrue(resp.isSuccess());
        UpdateItemResult data = resp.requireData();
        assertEquals(Long.valueOf(2800143058L), data.getItemId());
        assertEquals("UNLIST", data.getItemStatus());
        assertEquals("USED", data.getCondition());
        assertEquals(Double.valueOf(0.9), data.getWeight());
        assertEquals("Ninja Van", data.getLogisticInfo().get(0).getLogisticName());
        assertEquals(Double.valueOf(1.49),
                data.getLogisticInfo().get(0).getEstimatedShippingFee());
        assertEquals(Integer.valueOf(13), data.getDimension().getPackageHeight());

        CapturedRequest c = captured.get(0);
        assertTrue(c.body.contains("\"item_id\":2800143058"), c.body);
        assertTrue(c.body.contains("\"is_bcrs\":true"), c.body);
        assertTrue(c.body.contains("\"quantity_per_pack\":12"), c.body);
        // partial update: price fields are absent
        assertFalse(c.body.contains("original_price"), c.body);
        assertFalse(c.body.contains("seller_stock"), c.body);
    }

    @Test
    void productApiRejectsNullClient() {
        assertThrows(IllegalArgumentException.class, () -> new ShopeeProductApi(null));
    }
}






