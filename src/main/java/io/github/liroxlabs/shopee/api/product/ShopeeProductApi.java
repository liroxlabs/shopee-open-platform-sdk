package io.github.liroxlabs.shopee.api.product;

import io.github.liroxlabs.shopee.api.product.model.request.BoostItemRequest;
import io.github.liroxlabs.shopee.api.product.model.response.BoostItemResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemBaseInfoRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemBaseInfoResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetKitItemInfoRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetKitItemInfoResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetKitItemLimitRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetKitItemLimitResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetModelListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetModelListResult;
import io.github.liroxlabs.shopee.api.product.model.request.InitTierVariationRequest;
import io.github.liroxlabs.shopee.api.product.model.response.InitTierVariationResult;
import io.github.liroxlabs.shopee.api.product.model.request.UpdateKitItemRequest;
import io.github.liroxlabs.shopee.api.product.model.request.UpdateModelRequest;
import io.github.liroxlabs.shopee.api.product.model.request.UpdateTierVariationRequest;
import io.github.liroxlabs.shopee.api.product.model.request.GetAttributeTreeRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetAttributeTreeResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemPromotionRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemPromotionResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemViolationInfoRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemViolationInfoResult;
import io.github.liroxlabs.shopee.api.product.model.request.RegisterBrandRequest;
import io.github.liroxlabs.shopee.api.product.model.response.RegisterBrandResult;
import io.github.liroxlabs.shopee.api.product.model.request.AddKitItemRequest;
import io.github.liroxlabs.shopee.api.product.model.response.AddKitItemResult;
import io.github.liroxlabs.shopee.api.product.model.request.AddModelRequest;
import io.github.liroxlabs.shopee.api.product.model.response.AddModelResult;
import io.github.liroxlabs.shopee.api.product.model.request.DeleteModelRequest;
import io.github.liroxlabs.shopee.api.product.model.request.GetAitemByPitemIdRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetAitemByPitemIdResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetAllVehicleListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetAllVehicleListResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetBatchTaskResultRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetBatchTaskResultResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetRecommendAttributeRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetRecommendAttributeResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetVehicleListByCompatibilityDetailRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetVehicleListByCompatibilityDetailResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetWeightRecommendationRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetWeightRecommendationResult;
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
import io.github.liroxlabs.shopee.api.product.model.request.GetItemExtraInfoRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemExtraInfoResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemLimitRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemLimitResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemListResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetMainItemListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetMainItemListResult;
import io.github.liroxlabs.shopee.api.product.model.request.ReplyCommentRequest;
import io.github.liroxlabs.shopee.api.product.model.response.ReplyCommentResult;
import io.github.liroxlabs.shopee.api.product.model.request.SearchItemRequest;
import io.github.liroxlabs.shopee.api.product.model.response.SearchItemResult;
import io.github.liroxlabs.shopee.api.product.model.request.UnlistItemRequest;
import io.github.liroxlabs.shopee.api.product.model.response.UnlistItemResult;
import io.github.liroxlabs.shopee.api.product.model.request.UpdatePriceRequest;
import io.github.liroxlabs.shopee.api.product.model.response.UpdatePriceResult;
import io.github.liroxlabs.shopee.api.product.model.request.UpdateSipItemPriceRequest;
import io.github.liroxlabs.shopee.api.product.model.request.UpdateStockRequest;
import io.github.liroxlabs.shopee.api.product.model.response.UpdateStockResult;
import io.github.liroxlabs.shopee.api.product.model.request.GenerateKitImageRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GenerateKitImageResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemContentDiagnosisResultRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemContentDiagnosisResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemListByContentDiagnosisRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemListByContentDiagnosisResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetItemTenureInfoRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetItemTenureInfoResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetProductCertificationRuleRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetProductCertificationRuleResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetSizeChartDetailRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetSizeChartDetailResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetSizeChartListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetSizeChartListResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetVariationsRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetVariationsResult;
import io.github.liroxlabs.shopee.api.product.model.request.SearchAttributeValueListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.SearchAttributeValueListResult;
import io.github.liroxlabs.shopee.api.product.model.request.SearchUnpackagedModelListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.SearchUnpackagedModelListResult;
import io.github.liroxlabs.shopee.api.product.model.request.SetItemTenureInfoRequest;
import io.github.liroxlabs.shopee.api.product.model.response.SetItemTenureInfoResult;
import io.github.liroxlabs.shopee.api.product.model.request.AddItemRequest;
import io.github.liroxlabs.shopee.api.product.model.response.AddItemResult;
import io.github.liroxlabs.shopee.api.product.model.request.BatchAddItemRequest;
import io.github.liroxlabs.shopee.api.product.model.request.BatchPublishItemToOutletShopRequest;
import io.github.liroxlabs.shopee.api.product.model.request.BatchUpdateOutletPriceRequest;
import io.github.liroxlabs.shopee.api.product.model.request.BatchUpdateOutletStockRequest;
import io.github.liroxlabs.shopee.api.product.model.response.BatchTaskIdResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetMartItemByOutletItemIdRequest;
import io.github.liroxlabs.shopee.api.product.model.request.GetMartItemMappingByIdRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetMartItemMappingResult;
import io.github.liroxlabs.shopee.api.product.model.request.GetSspDetailRequest;
import io.github.liroxlabs.shopee.api.product.model.response.GetSspDetailResult;
import io.github.liroxlabs.shopee.api.product.model.response.GetSspRecommendationResult;
import io.github.liroxlabs.shopee.api.product.model.request.LinkItemToSspRequest;
import io.github.liroxlabs.shopee.api.product.model.request.PublishItemToOutletShopRequest;
import io.github.liroxlabs.shopee.api.product.model.request.SearchSspListRequest;
import io.github.liroxlabs.shopee.api.product.model.response.SearchSspListResult;
import io.github.liroxlabs.shopee.api.product.model.request.UnlinkItemFromSspRequest;
import io.github.liroxlabs.shopee.api.product.model.request.UpdateItemRequest;
import io.github.liroxlabs.shopee.api.product.model.response.UpdateItemResult;
import io.github.liroxlabs.shopee.core.ShopeeClient;
import io.github.liroxlabs.shopee.core.ShopTarget;
import io.github.liroxlabs.shopee.core.request.ApiType;
import io.github.liroxlabs.shopee.core.request.HttpMethod;
import io.github.liroxlabs.shopee.core.request.ShopeeApiRequest;
import io.github.liroxlabs.shopee.core.response.ShopeeApiResponse;

/**
 * Strongly-typed facade for the Shopee Product module ({@code v2.product.*}).
 *
 * <p>Every product endpoint maps 1:1 to one method of this class
 * (method name = endpoint name in camelCase). Three calling styles per
 * method:
 * <ul>
 *   <li>{@code (request, shopId, accessToken)} - explicit token, works
 *       without a ShopRegistry</li>
 *   <li>{@code (request, shopId)} - shop + token resolved from the ShopRegistry</li>
 *   <li>{@code (request, shopAlias)} - shop resolved from the ShopRegistry by name</li>
 * </ul>
 *
 * <p>Implements the following 65 endpoints:
 * <ul>
 *   <li>{@code v2.product.get_category}</li>
 *   <li>{@code v2.product.get_brand_list}</li>
 *   <li>{@code v2.product.get_item_limit}</li>
 *   <li>{@code v2.product.get_item_list}</li>
 *   <li>{@code v2.product.get_main_item_list}</li>
 *   <li>{@code v2.product.get_direct_item_list}</li>
 *   <li>{@code v2.product.search_item}</li>
 *   <li>{@code v2.product.get_boosted_list}</li>
 *   <li>{@code v2.product.category_recommend}</li>
 *   <li>{@code v2.product.delete_item}</li>
 *   <li>{@code v2.product.unlist_item}</li>
 *   <li>{@code v2.product.update_price}</li>
 *   <li>{@code v2.product.update_stock}</li>
 *   <li>{@code v2.product.update_sip_item_price}</li>
 *   <li>{@code v2.product.get_comment}</li>
 *   <li>{@code v2.product.reply_comment}</li>
 *   <li>{@code v2.product.boost_item}</li>
 *   <li>{@code v2.product.get_item_extra_info}</li>
 *   <li>{@code v2.product.get_direct_shop_recommended_price}</li>
 *   <li>{@code v2.product.get_attribute_tree}</li>
 *   <li>{@code v2.product.register_brand}</li>
 *   <li>{@code v2.product.get_item_promotion}</li>
 *   <li>{@code v2.product.get_item_violation_info}</li>
 *   <li>{@code v2.product.get_weight_recommendation}</li>
 *   <li>{@code v2.product.get_recommend_attribute}</li>
 *   <li>{@code v2.product.get_all_vehicle_list}</li>
 *   <li>{@code v2.product.get_vehicle_list_by_compatibility_detail}</li>
 *   <li>{@code v2.product.get_aitem_by_pitem_id}</li>
 *   <li>{@code v2.product.get_batch_task_result}</li>
 *   <li>{@code v2.product.get_model_list}</li>
 *   <li>{@code v2.product.add_model}</li>
 *   <li>{@code v2.product.update_model}</li>
 *   <li>{@code v2.product.delete_model}</li>
 *   <li>{@code v2.product.init_tier_variation}</li>
 *   <li>{@code v2.product.update_tier_variation}</li>
 *   <li>{@code v2.product.get_item_base_info}</li>
 *   <li>{@code v2.product.get_kit_item_info}</li>
 *   <li>{@code v2.product.get_kit_item_limit}</li>
 *   <li>{@code v2.product.add_kit_item}</li>
 *   <li>{@code v2.product.update_kit_item}</li>
 *   <li>{@code v2.product.get_size_chart_list}</li>
 *   <li>{@code v2.product.get_size_chart_detail}</li>
 *   <li>{@code v2.product.get_variations}</li>
 *   <li>{@code v2.product.get_item_content_diagnosis_result}</li>
 *   <li>{@code v2.product.get_item_list_by_content_diagnosis}</li>
 *   <li>{@code v2.product.search_attribute_value_list}</li>
 *   <li>{@code v2.product.get_product_certification_rule}</li>
 *   <li>{@code v2.product.search_unpackaged_model_list}</li>
 *   <li>{@code v2.product.generate_kit_image}</li>
 *   <li>{@code v2.product.get_item_tenure_info}</li>
 *   <li>{@code v2.product.set_item_tenure_info}</li>
 *   <li>{@code v2.product.get_mart_item_mapping_by_id}</li>
 *   <li>{@code v2.product.get_mart_item_by_outlet_item_id}</li>
 *   <li>{@code v2.product.batch_update_outlet_price}</li>
 *   <li>{@code v2.product.batch_update_outlet_stock}</li>
 *   <li>{@code v2.product.batch_publish_item_to_outlet_shop}</li>
 *   <li>{@code v2.product.publish_item_to_outlet_shop}</li>
 *   <li>{@code v2.product.batch_add_item}</li>
 *   <li>{@code v2.product.get_ssp_detail}</li>
 *   <li>{@code v2.product.get_ssp_recommendation}</li>
 *   <li>{@code v2.product.search_ssp_list}</li>
 *   <li>{@code v2.product.link_item_to_ssp}</li>
 *   <li>{@code v2.product.unlink_item_from_ssp}</li>
 *   <li>{@code v2.product.add_item}</li>
 *   <li>{@code v2.product.update_item}</li>
 * </ul>
 *
 * @author lizhibao
 */
public class ShopeeProductApi {

    private static final String PATH_GET_CATEGORY = "/api/v2/product/get_category";
    private static final String PATH_GET_BRAND_LIST = "/api/v2/product/get_brand_list";
    private static final String PATH_GET_ITEM_LIMIT = "/api/v2/product/get_item_limit";
    private static final String PATH_GET_ITEM_LIST = "/api/v2/product/get_item_list";
    private static final String PATH_GET_MAIN_ITEM_LIST = "/api/v2/product/get_main_item_list";
    private static final String PATH_GET_DIRECT_ITEM_LIST = "/api/v2/product/get_direct_item_list";
    private static final String PATH_SEARCH_ITEM = "/api/v2/product/search_item";
    private static final String PATH_GET_BOOSTED_LIST = "/api/v2/product/get_boosted_list";
    private static final String PATH_CATEGORY_RECOMMEND = "/api/v2/product/category_recommend";
    private static final String PATH_DELETE_ITEM = "/api/v2/product/delete_item";
    private static final String PATH_UNLIST_ITEM = "/api/v2/product/unlist_item";
    private static final String PATH_UPDATE_PRICE = "/api/v2/product/update_price";
    private static final String PATH_UPDATE_STOCK = "/api/v2/product/update_stock";
    private static final String PATH_UPDATE_SIP_ITEM_PRICE = "/api/v2/product/update_sip_item_price";
    private static final String PATH_GET_COMMENT = "/api/v2/product/get_comment";
    private static final String PATH_REPLY_COMMENT = "/api/v2/product/reply_comment";
    private static final String PATH_BOOST_ITEM = "/api/v2/product/boost_item";
    private static final String PATH_GET_ITEM_EXTRA_INFO = "/api/v2/product/get_item_extra_info";
    private static final String PATH_GET_DIRECT_SHOP_RECOMMENDED_PRICE =
            "/api/v2/product/get_direct_shop_recommended_price";
    private static final String PATH_GET_ATTRIBUTE_TREE = "/api/v2/product/get_attribute_tree";
    private static final String PATH_REGISTER_BRAND = "/api/v2/product/register_brand";
    private static final String PATH_GET_ITEM_PROMOTION = "/api/v2/product/get_item_promotion";
    private static final String PATH_GET_ITEM_VIOLATION_INFO = "/api/v2/product/get_item_violation_info";
    private static final String PATH_GET_WEIGHT_RECOMMENDATION =
            "/api/v2/product/get_weight_recommendation";
    private static final String PATH_GET_RECOMMEND_ATTRIBUTE = "/api/v2/product/get_recommend_attribute";
    private static final String PATH_GET_ALL_VEHICLE_LIST = "/api/v2/product/get_all_vehicle_list";
    private static final String PATH_GET_VEHICLE_LIST_BY_COMPATIBILITY_DETAIL =
            "/api/v2/product/get_vehicle_list_by_compatibility_detail";
    private static final String PATH_GET_AITEM_BY_PITEM_ID = "/api/v2/product/get_aitem_by_pitem_id";
    private static final String PATH_GET_BATCH_TASK_RESULT = "/api/v2/product/get_batch_task_result";
    private static final String PATH_GET_MODEL_LIST = "/api/v2/product/get_model_list";
    private static final String PATH_ADD_MODEL = "/api/v2/product/add_model";
    private static final String PATH_UPDATE_MODEL = "/api/v2/product/update_model";
    private static final String PATH_DELETE_MODEL = "/api/v2/product/delete_model";
    private static final String PATH_INIT_TIER_VARIATION = "/api/v2/product/init_tier_variation";
    private static final String PATH_UPDATE_TIER_VARIATION = "/api/v2/product/update_tier_variation";
    private static final String PATH_GET_ITEM_BASE_INFO = "/api/v2/product/get_item_base_info";
    private static final String PATH_GET_KIT_ITEM_INFO = "/api/v2/product/get_kit_item_info";
    private static final String PATH_GET_KIT_ITEM_LIMIT = "/api/v2/product/get_kit_item_limit";
    private static final String PATH_ADD_KIT_ITEM = "/api/v2/product/add_kit_item";
    private static final String PATH_UPDATE_KIT_ITEM = "/api/v2/product/update_kit_item";
    private static final String PATH_GET_SIZE_CHART_LIST = "/api/v2/product/get_size_chart_list";
    private static final String PATH_GET_SIZE_CHART_DETAIL = "/api/v2/product/get_size_chart_detail";
    private static final String PATH_GET_VARIATION_TREE = "/api/v2/product/get_variation_tree";
    private static final String PATH_GET_ITEM_CONTENT_DIAGNOSIS_RESULT =
            "/api/v2/product/get_item_content_diagnosis_result";
    private static final String PATH_GET_ITEM_LIST_BY_CONTENT_DIAGNOSIS =
            "/api/v2/product/get_item_list_by_content_diagnosis";
    private static final String PATH_SEARCH_ATTRIBUTE_VALUE_LIST =
            "/api/v2/product/search_attribute_value_list";
    private static final String PATH_GET_PRODUCT_CERTIFICATION_RULE =
            "/api/v2/product/get_product_certification_rule";
    private static final String PATH_SEARCH_UNPACKAGED_MODEL_LIST =
            "/api/v2/product/search_unpackaged_model_list";
    private static final String PATH_GENERATE_KIT_IMAGE = "/api/v2/product/generate_kit_image";
    private static final String PATH_GET_ITEM_TENURE_INFO = "/api/v2/product/get_item_tenure_info";
    private static final String PATH_SET_ITEM_TENURE_INFO = "/api/v2/product/set_item_tenure_info";
    private static final String PATH_GET_MART_ITEM_MAPPING_BY_ID =
            "/api/v2/product/get_mart_item_mapping_by_id";
    private static final String PATH_GET_MART_ITEM_BY_OUTLET_ITEM_ID =
            "/api/v2/product/get_mart_item_by_outlet_item_id";
    private static final String PATH_BATCH_UPDATE_OUTLET_PRICE =
            "/api/v2/product/batch_update_outlet_price";
    private static final String PATH_BATCH_UPDATE_OUTLET_STOCK =
            "/api/v2/product/batch_update_outlet_stock";
    private static final String PATH_BATCH_PUBLISH_ITEM_TO_OUTLET_SHOP =
            "/api/v2/product/batch_publish_item_to_outlet_shop";
    private static final String PATH_PUBLISH_ITEM_TO_OUTLET_SHOP =
            "/api/v2/product/publish_item_to_outlet_shop";
    private static final String PATH_BATCH_ADD_ITEM = "/api/v2/product/batch_add_item";
    private static final String PATH_GET_SSP_DETAIL = "/api/v2/product/get_ssp_detail";
    private static final String PATH_GET_SSP_RECOMMENDATION =
            "/api/v2/product/get_ssp_recommendation";
    private static final String PATH_SEARCH_SSP_LIST = "/api/v2/product/search_ssp_list";
    private static final String PATH_LINK_ITEM_TO_SSP = "/api/v2/product/link_item_to_ssp";
    private static final String PATH_UNLINK_ITEM_FROM_SSP =
            "/api/v2/product/unlink_item_from_ssp";
    private static final String PATH_ADD_ITEM = "/api/v2/product/add_item";
    private static final String PATH_UPDATE_ITEM = "/api/v2/product/update_item";

    private final ShopeeClient client;

    public ShopeeProductApi(ShopeeClient client) {
        if (client == null) {
            throw new IllegalArgumentException("client is required");
        }
        this.client = client;
    }

    // ------------------------------------------------------------------
    // v2.product.get_category - category tree
    // ------------------------------------------------------------------

    /** Get the category tree (explicit access token; client default host). */
    public ShopeeApiResponse<GetCategoryResult> getCategory(GetCategoryRequest request,
                                                            long shopId, String accessToken) {
        return getCategory(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the category tree; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetCategoryResult> getCategory(GetCategoryRequest request,
                                                            long shopId) {
        return getCategory(request, client.registry().target(shopId));
    }

    /** Get the category tree; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetCategoryResult> getCategory(GetCategoryRequest request,
                                                            String shopAlias) {
        return getCategory(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetCategoryResult> getCategory(GetCategoryRequest request,
                                                             ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_CATEGORY, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetCategoryResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_brand_list - brands of a category
    // ------------------------------------------------------------------

    /** List the brands of a category (explicit access token; client default host). */
    public ShopeeApiResponse<GetBrandListResult> getBrandList(GetBrandListRequest request,
                                                              long shopId, String accessToken) {
        return getBrandList(request, ShopTarget.of(shopId, accessToken));
    }

    /** List the brands of a category; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetBrandListResult> getBrandList(GetBrandListRequest request,
                                                              long shopId) {
        return getBrandList(request, client.registry().target(shopId));
    }

    /** List the brands of a category; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetBrandListResult> getBrandList(GetBrandListRequest request,
                                                              String shopAlias) {
        return getBrandList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBrandListResult> getBrandList(GetBrandListRequest request,
                                                               ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_BRAND_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetBrandListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_item_limit - category limits
    // ------------------------------------------------------------------

    /** Get the publish limits of a category (explicit access token; client default host). */
    public ShopeeApiResponse<GetItemLimitResult> getItemLimit(GetItemLimitRequest request,
                                                              long shopId, String accessToken) {
        return getItemLimit(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the publish limits of a category; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetItemLimitResult> getItemLimit(GetItemLimitRequest request,
                                                              long shopId) {
        return getItemLimit(request, client.registry().target(shopId));
    }

    /** Get the publish limits of a category; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetItemLimitResult> getItemLimit(GetItemLimitRequest request,
                                                              String shopAlias) {
        return getItemLimit(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetItemLimitResult> getItemLimit(GetItemLimitRequest request,
                                                               ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ITEM_LIMIT, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetItemLimitResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_item_list - items updated in a time window
    // ------------------------------------------------------------------

    /** List items updated in a time window (explicit access token; client default host). */
    public ShopeeApiResponse<GetItemListResult> getItemList(GetItemListRequest request,
                                                            long shopId, String accessToken) {
        return getItemList(request, ShopTarget.of(shopId, accessToken));
    }

    /** List items updated in a time window; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetItemListResult> getItemList(GetItemListRequest request,
                                                            long shopId) {
        return getItemList(request, client.registry().target(shopId));
    }

    /** List items updated in a time window; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetItemListResult> getItemList(GetItemListRequest request,
                                                            String shopAlias) {
        return getItemList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetItemListResult> getItemList(GetItemListRequest request,
                                                             ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.getMulti(PATH_GET_ITEM_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParamsMulti());
        return client.execute(target, apiRequest, GetItemListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_main_item_list - direct -> main mapping
    // ------------------------------------------------------------------

    /** Resolve main-shop items from direct-shop item ids (explicit access token). */
    public ShopeeApiResponse<GetMainItemListResult> getMainItemList(GetMainItemListRequest request,
                                                                    long shopId, String accessToken) {
        return getMainItemList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Resolve main-shop items from direct-shop item ids; shop resolved by shopId. */
    public ShopeeApiResponse<GetMainItemListResult> getMainItemList(GetMainItemListRequest request,
                                                                    long shopId) {
        return getMainItemList(request, client.registry().target(shopId));
    }

    /** Resolve main-shop items from direct-shop item ids; shop resolved by alias. */
    public ShopeeApiResponse<GetMainItemListResult> getMainItemList(GetMainItemListRequest request,
                                                                    String shopAlias) {
        return getMainItemList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetMainItemListResult> getMainItemList(GetMainItemListRequest request,
                                                                     ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_MAIN_ITEM_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetMainItemListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_direct_item_list - main -> direct mapping
    // ------------------------------------------------------------------

    /** Resolve direct-shop items from main-shop item ids (explicit access token). */
    public ShopeeApiResponse<GetDirectItemListResult> getDirectItemList(GetDirectItemListRequest request,
                                                                        long shopId, String accessToken) {
        return getDirectItemList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Resolve direct-shop items from main-shop item ids; shop resolved by shopId. */
    public ShopeeApiResponse<GetDirectItemListResult> getDirectItemList(GetDirectItemListRequest request,
                                                                        long shopId) {
        return getDirectItemList(request, client.registry().target(shopId));
    }

    /** Resolve direct-shop items from main-shop item ids; shop resolved by alias. */
    public ShopeeApiResponse<GetDirectItemListResult> getDirectItemList(GetDirectItemListRequest request,
                                                                        String shopAlias) {
        return getDirectItemList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetDirectItemListResult> getDirectItemList(GetDirectItemListRequest request,
                                                                         ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_DIRECT_ITEM_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetDirectItemListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.search_item - search by name / sku
    // ------------------------------------------------------------------

    /** Search items by name / sku (explicit access token; client default host). */
    public ShopeeApiResponse<SearchItemResult> searchItem(SearchItemRequest request,
                                                          long shopId, String accessToken) {
        return searchItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Search items by name / sku; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<SearchItemResult> searchItem(SearchItemRequest request,
                                                          long shopId) {
        return searchItem(request, client.registry().target(shopId));
    }

    /** Search items by name / sku; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<SearchItemResult> searchItem(SearchItemRequest request,
                                                          String shopAlias) {
        return searchItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SearchItemResult> searchItem(SearchItemRequest request,
                                                           ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.getMulti(PATH_SEARCH_ITEM, ApiType.SHOP,
                target.getScopeId(), request.toQueryParamsMulti());
        return client.execute(target, apiRequest, SearchItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_boosted_list - items waiting for a boost
    // ------------------------------------------------------------------

    /** List items waiting for a boost (explicit access token; client default host). */
    public ShopeeApiResponse<GetBoostedListResult> getBoostedList(long shopId, String accessToken) {
        return getBoostedList(ShopTarget.of(shopId, accessToken));
    }

    /** List items waiting for a boost; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetBoostedListResult> getBoostedList(long shopId) {
        return getBoostedList(client.registry().target(shopId));
    }

    /** List items waiting for a boost; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetBoostedListResult> getBoostedList(String shopAlias) {
        return getBoostedList(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBoostedListResult> getBoostedList(ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_BOOSTED_LIST, ApiType.SHOP,
                target.getScopeId(), null);
        return client.execute(target, apiRequest, GetBoostedListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.category_recommend - recommend categories
    // ------------------------------------------------------------------

    /** Recommend categories for an item name (explicit access token; client default host). */
    public ShopeeApiResponse<CategoryRecommendResult> categoryRecommend(CategoryRecommendRequest request,
                                                                        long shopId, String accessToken) {
        return categoryRecommend(request, ShopTarget.of(shopId, accessToken));
    }

    /** Recommend categories for an item name; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<CategoryRecommendResult> categoryRecommend(CategoryRecommendRequest request,
                                                                        long shopId) {
        return categoryRecommend(request, client.registry().target(shopId));
    }

    /** Recommend categories for an item name; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<CategoryRecommendResult> categoryRecommend(CategoryRecommendRequest request,
                                                                        String shopAlias) {
        return categoryRecommend(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<CategoryRecommendResult> categoryRecommend(CategoryRecommendRequest request,
                                                                         ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_CATEGORY_RECOMMEND, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, CategoryRecommendResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.delete_item - delete an item
    // ------------------------------------------------------------------

    /** Delete an item (explicit access token; client default host). */
    public ShopeeApiResponse<Void> deleteItem(DeleteItemRequest request,
                                              long shopId, String accessToken) {
        return deleteItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete an item; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<Void> deleteItem(DeleteItemRequest request, long shopId) {
        return deleteItem(request, client.registry().target(shopId));
    }

    /** Delete an item; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<Void> deleteItem(DeleteItemRequest request, String shopAlias) {
        return deleteItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> deleteItem(DeleteItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_ITEM, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.product.unlist_item - list / unlist items
    // ------------------------------------------------------------------

    /** List or unlist items (explicit access token; client default host). */
    public ShopeeApiResponse<UnlistItemResult> unlistItem(UnlistItemRequest request,
                                                          long shopId, String accessToken) {
        return unlistItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** List or unlist items; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<UnlistItemResult> unlistItem(UnlistItemRequest request, long shopId) {
        return unlistItem(request, client.registry().target(shopId));
    }

    /** List or unlist items; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<UnlistItemResult> unlistItem(UnlistItemRequest request, String shopAlias) {
        return unlistItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UnlistItemResult> unlistItem(UnlistItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UNLIST_ITEM, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UnlistItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.update_price - update model prices
    // ------------------------------------------------------------------

    /** Update model prices (explicit access token; client default host). */
    public ShopeeApiResponse<UpdatePriceResult> updatePrice(UpdatePriceRequest request,
                                                            long shopId, String accessToken) {
        return updatePrice(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update model prices; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<UpdatePriceResult> updatePrice(UpdatePriceRequest request, long shopId) {
        return updatePrice(request, client.registry().target(shopId));
    }

    /** Update model prices; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<UpdatePriceResult> updatePrice(UpdatePriceRequest request, String shopAlias) {
        return updatePrice(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UpdatePriceResult> updatePrice(UpdatePriceRequest request,
                                                             ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_PRICE, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UpdatePriceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.update_stock - update model stock
    // ------------------------------------------------------------------

    /** Update model stock (explicit access token; client default host). */
    public ShopeeApiResponse<UpdateStockResult> updateStock(UpdateStockRequest request,
                                                            long shopId, String accessToken) {
        return updateStock(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update model stock; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<UpdateStockResult> updateStock(UpdateStockRequest request, long shopId) {
        return updateStock(request, client.registry().target(shopId));
    }

    /** Update model stock; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<UpdateStockResult> updateStock(UpdateStockRequest request, String shopAlias) {
        return updateStock(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UpdateStockResult> updateStock(UpdateStockRequest request,
                                                             ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_STOCK, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UpdateStockResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.update_sip_item_price - update SIP prices
    // ------------------------------------------------------------------

    /** Update SIP item prices (explicit access token; client default host). */
    public ShopeeApiResponse<Void> updateSipItemPrice(UpdateSipItemPriceRequest request,
                                                      long shopId, String accessToken) {
        return updateSipItemPrice(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update SIP item prices; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<Void> updateSipItemPrice(UpdateSipItemPriceRequest request, long shopId) {
        return updateSipItemPrice(request, client.registry().target(shopId));
    }

    /** Update SIP item prices; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<Void> updateSipItemPrice(UpdateSipItemPriceRequest request, String shopAlias) {
        return updateSipItemPrice(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> updateSipItemPrice(UpdateSipItemPriceRequest request,
                                                       ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_SIP_ITEM_PRICE, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_comment - item comments
    // ------------------------------------------------------------------

    /** Get the comments of an item (explicit access token; client default host). */
    public ShopeeApiResponse<GetCommentResult> getComment(GetCommentRequest request,
                                                          long shopId, String accessToken) {
        return getComment(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the comments of an item; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetCommentResult> getComment(GetCommentRequest request, long shopId) {
        return getComment(request, client.registry().target(shopId));
    }

    /** Get the comments of an item; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetCommentResult> getComment(GetCommentRequest request, String shopAlias) {
        return getComment(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetCommentResult> getComment(GetCommentRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_COMMENT, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetCommentResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.reply_comment - reply to comments
    // ------------------------------------------------------------------

    /** Reply to comments (explicit access token; client default host). */
    public ShopeeApiResponse<ReplyCommentResult> replyComment(ReplyCommentRequest request,
                                                              long shopId, String accessToken) {
        return replyComment(request, ShopTarget.of(shopId, accessToken));
    }

    /** Reply to comments; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<ReplyCommentResult> replyComment(ReplyCommentRequest request, long shopId) {
        return replyComment(request, client.registry().target(shopId));
    }

    /** Reply to comments; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<ReplyCommentResult> replyComment(ReplyCommentRequest request, String shopAlias) {
        return replyComment(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<ReplyCommentResult> replyComment(ReplyCommentRequest request,
                                                               ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_REPLY_COMMENT, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, ReplyCommentResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.boost_item - boost items (1-5)
    // ------------------------------------------------------------------

    /** Boost items (explicit access token; client default host). */
    public ShopeeApiResponse<BoostItemResult> boostItem(BoostItemRequest request,
                                                        long shopId, String accessToken) {
        return boostItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Boost items; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<BoostItemResult> boostItem(BoostItemRequest request, long shopId) {
        return boostItem(request, client.registry().target(shopId));
    }

    /** Boost items; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<BoostItemResult> boostItem(BoostItemRequest request, String shopAlias) {
        return boostItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BoostItemResult> boostItem(BoostItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_BOOST_ITEM, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, BoostItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_item_extra_info - extra item info
    // ------------------------------------------------------------------

    /** Get extra info (sales / views / likes / rating) of items (explicit token). */
    public ShopeeApiResponse<GetItemExtraInfoResult> getItemExtraInfo(GetItemExtraInfoRequest request,
                                                                      long shopId, String accessToken) {
        return getItemExtraInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get extra info of items; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetItemExtraInfoResult> getItemExtraInfo(GetItemExtraInfoRequest request,
                                                                      long shopId) {
        return getItemExtraInfo(request, client.registry().target(shopId));
    }

    /** Get extra info of items; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetItemExtraInfoResult> getItemExtraInfo(GetItemExtraInfoRequest request,
                                                                      String shopAlias) {
        return getItemExtraInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetItemExtraInfoResult> getItemExtraInfo(GetItemExtraInfoRequest request,
                                                                       ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ITEM_EXTRA_INFO, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetItemExtraInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_direct_shop_recommended_price
    // ------------------------------------------------------------------

    /** Get the direct shop recommended prices (explicit access token). */
    public ShopeeApiResponse<GetDirectShopRecommendedPriceResult> getDirectShopRecommendedPrice(
            GetDirectShopRecommendedPriceRequest request, long shopId, String accessToken) {
        return getDirectShopRecommendedPrice(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the direct shop recommended prices; shop resolved by shopId. */
    public ShopeeApiResponse<GetDirectShopRecommendedPriceResult> getDirectShopRecommendedPrice(
            GetDirectShopRecommendedPriceRequest request, long shopId) {
        return getDirectShopRecommendedPrice(request, client.registry().target(shopId));
    }

    /** Get the direct shop recommended prices; shop resolved by alias. */
    public ShopeeApiResponse<GetDirectShopRecommendedPriceResult> getDirectShopRecommendedPrice(
            GetDirectShopRecommendedPriceRequest request, String shopAlias) {
        return getDirectShopRecommendedPrice(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetDirectShopRecommendedPriceResult> getDirectShopRecommendedPrice(
            GetDirectShopRecommendedPriceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_DIRECT_SHOP_RECOMMENDED_PRICE,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetDirectShopRecommendedPriceResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_attribute_tree - category attribute trees
    // ------------------------------------------------------------------

    /** Get the attribute trees of categories (explicit access token). */
    public ShopeeApiResponse<GetAttributeTreeResult> getAttributeTree(GetAttributeTreeRequest request,
                                                                      long shopId, String accessToken) {
        return getAttributeTree(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the attribute trees of categories; shop resolved by shopId. */
    public ShopeeApiResponse<GetAttributeTreeResult> getAttributeTree(GetAttributeTreeRequest request,
                                                                      long shopId) {
        return getAttributeTree(request, client.registry().target(shopId));
    }

    /** Get the attribute trees of categories; shop resolved by alias. */
    public ShopeeApiResponse<GetAttributeTreeResult> getAttributeTree(GetAttributeTreeRequest request,
                                                                      String shopAlias) {
        return getAttributeTree(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetAttributeTreeResult> getAttributeTree(GetAttributeTreeRequest request,
                                                                       ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ATTRIBUTE_TREE, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetAttributeTreeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.register_brand - register a brand
    // ------------------------------------------------------------------

    /** Register a brand (explicit access token; client default host). */
    public ShopeeApiResponse<RegisterBrandResult> registerBrand(RegisterBrandRequest request,
                                                                long shopId, String accessToken) {
        return registerBrand(request, ShopTarget.of(shopId, accessToken));
    }

    /** Register a brand; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<RegisterBrandResult> registerBrand(RegisterBrandRequest request,
                                                                long shopId) {
        return registerBrand(request, client.registry().target(shopId));
    }

    /** Register a brand; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<RegisterBrandResult> registerBrand(RegisterBrandRequest request,
                                                                String shopAlias) {
        return registerBrand(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<RegisterBrandResult> registerBrand(RegisterBrandRequest request,
                                                                 ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_REGISTER_BRAND, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, RegisterBrandResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_item_promotion - item promotions
    // ------------------------------------------------------------------

    /** Get the promotions of items (explicit access token; client default host). */
    public ShopeeApiResponse<GetItemPromotionResult> getItemPromotion(GetItemPromotionRequest request,
                                                                      long shopId, String accessToken) {
        return getItemPromotion(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the promotions of items; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetItemPromotionResult> getItemPromotion(GetItemPromotionRequest request,
                                                                      long shopId) {
        return getItemPromotion(request, client.registry().target(shopId));
    }

    /** Get the promotions of items; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetItemPromotionResult> getItemPromotion(GetItemPromotionRequest request,
                                                                      String shopAlias) {
        return getItemPromotion(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetItemPromotionResult> getItemPromotion(GetItemPromotionRequest request,
                                                                       ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ITEM_PROMOTION, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetItemPromotionResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_item_violation_info - violation / deboost info
    // ------------------------------------------------------------------

    /** Get the violation / deboost info of items (explicit access token). */
    public ShopeeApiResponse<GetItemViolationInfoResult> getItemViolationInfo(
            GetItemViolationInfoRequest request, long shopId, String accessToken) {
        return getItemViolationInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the violation / deboost info of items; shop resolved by shopId. */
    public ShopeeApiResponse<GetItemViolationInfoResult> getItemViolationInfo(
            GetItemViolationInfoRequest request, long shopId) {
        return getItemViolationInfo(request, client.registry().target(shopId));
    }

    /** Get the violation / deboost info of items; shop resolved by alias. */
    public ShopeeApiResponse<GetItemViolationInfoResult> getItemViolationInfo(
            GetItemViolationInfoRequest request, String shopAlias) {
        return getItemViolationInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetItemViolationInfoResult> getItemViolationInfo(
            GetItemViolationInfoRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ITEM_VIOLATION_INFO, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetItemViolationInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_weight_recommendation
    // ------------------------------------------------------------------

    /** Get the recommended weight range of an item (explicit access token). */
    public ShopeeApiResponse<GetWeightRecommendationResult> getWeightRecommendation(
            GetWeightRecommendationRequest request, long shopId, String accessToken) {
        return getWeightRecommendation(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the recommended weight range of an item; shop resolved by shopId. */
    public ShopeeApiResponse<GetWeightRecommendationResult> getWeightRecommendation(
            GetWeightRecommendationRequest request, long shopId) {
        return getWeightRecommendation(request, client.registry().target(shopId));
    }

    /** Get the recommended weight range of an item; shop resolved by alias. */
    public ShopeeApiResponse<GetWeightRecommendationResult> getWeightRecommendation(
            GetWeightRecommendationRequest request, String shopAlias) {
        return getWeightRecommendation(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetWeightRecommendationResult> getWeightRecommendation(
            GetWeightRecommendationRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_WEIGHT_RECOMMENDATION,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetWeightRecommendationResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_recommend_attribute
    // ------------------------------------------------------------------

    /** Get the recommended attributes of an item (explicit access token). */
    public ShopeeApiResponse<GetRecommendAttributeResult> getRecommendAttribute(
            GetRecommendAttributeRequest request, long shopId, String accessToken) {
        return getRecommendAttribute(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the recommended attributes of an item; shop resolved by shopId. */
    public ShopeeApiResponse<GetRecommendAttributeResult> getRecommendAttribute(
            GetRecommendAttributeRequest request, long shopId) {
        return getRecommendAttribute(request, client.registry().target(shopId));
    }

    /** Get the recommended attributes of an item; shop resolved by alias. */
    public ShopeeApiResponse<GetRecommendAttributeResult> getRecommendAttribute(
            GetRecommendAttributeRequest request, String shopAlias) {
        return getRecommendAttribute(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetRecommendAttributeResult> getRecommendAttribute(
            GetRecommendAttributeRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_RECOMMEND_ATTRIBUTE, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetRecommendAttributeResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_all_vehicle_list
    // ------------------------------------------------------------------

    /** Get the full vehicle list (explicit access token; client default host). */
    public ShopeeApiResponse<GetAllVehicleListResult> getAllVehicleList(GetAllVehicleListRequest request,
                                                                        long shopId, String accessToken) {
        return getAllVehicleList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the full vehicle list; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetAllVehicleListResult> getAllVehicleList(GetAllVehicleListRequest request,
                                                                        long shopId) {
        return getAllVehicleList(request, client.registry().target(shopId));
    }

    /** Get the full vehicle list; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetAllVehicleListResult> getAllVehicleList(GetAllVehicleListRequest request,
                                                                        String shopAlias) {
        return getAllVehicleList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetAllVehicleListResult> getAllVehicleList(
            GetAllVehicleListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ALL_VEHICLE_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetAllVehicleListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_vehicle_list_by_compatibility_detail
    // ------------------------------------------------------------------

    /** Get the vehicle list by compatibility detail (explicit access token). */
    public ShopeeApiResponse<GetVehicleListByCompatibilityDetailResult> getVehicleListByCompatibilityDetail(
            GetVehicleListByCompatibilityDetailRequest request, long shopId, String accessToken) {
        return getVehicleListByCompatibilityDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the vehicle list by compatibility detail; shop resolved by shopId. */
    public ShopeeApiResponse<GetVehicleListByCompatibilityDetailResult> getVehicleListByCompatibilityDetail(
            GetVehicleListByCompatibilityDetailRequest request, long shopId) {
        return getVehicleListByCompatibilityDetail(request, client.registry().target(shopId));
    }

    /** Get the vehicle list by compatibility detail; shop resolved by alias. */
    public ShopeeApiResponse<GetVehicleListByCompatibilityDetailResult> getVehicleListByCompatibilityDetail(
            GetVehicleListByCompatibilityDetailRequest request, String shopAlias) {
        return getVehicleListByCompatibilityDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetVehicleListByCompatibilityDetailResult> getVehicleListByCompatibilityDetail(
            GetVehicleListByCompatibilityDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_VEHICLE_LIST_BY_COMPATIBILITY_DETAIL,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetVehicleListByCompatibilityDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_aitem_by_pitem_id
    // ------------------------------------------------------------------

    /** Get the affiliate items by the P item id (explicit access token). */
    public ShopeeApiResponse<GetAitemByPitemIdResult> getAitemByPitemId(GetAitemByPitemIdRequest request,
                                                                         long shopId, String accessToken) {
        return getAitemByPitemId(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the affiliate items by the P item id; shop resolved by shopId. */
    public ShopeeApiResponse<GetAitemByPitemIdResult> getAitemByPitemId(GetAitemByPitemIdRequest request,
                                                                         long shopId) {
        return getAitemByPitemId(request, client.registry().target(shopId));
    }

    /** Get the affiliate items by the P item id; shop resolved by alias. */
    public ShopeeApiResponse<GetAitemByPitemIdResult> getAitemByPitemId(GetAitemByPitemIdRequest request,
                                                                         String shopAlias) {
        return getAitemByPitemId(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetAitemByPitemIdResult> getAitemByPitemId(GetAitemByPitemIdRequest request,
                                                                          ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_AITEM_BY_PITEM_ID, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetAitemByPitemIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_batch_task_result
    // ------------------------------------------------------------------

    /** Get the result of a batch task (explicit access token; client default host). */
    public ShopeeApiResponse<GetBatchTaskResultResult> getBatchTaskResult(GetBatchTaskResultRequest request,
                                                                           long shopId, String accessToken) {
        return getBatchTaskResult(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the result of a batch task; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetBatchTaskResultResult> getBatchTaskResult(GetBatchTaskResultRequest request,
                                                                           long shopId) {
        return getBatchTaskResult(request, client.registry().target(shopId));
    }

    /** Get the result of a batch task; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetBatchTaskResultResult> getBatchTaskResult(GetBatchTaskResultRequest request,
                                                                           String shopAlias) {
        return getBatchTaskResult(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetBatchTaskResultResult> getBatchTaskResult(
            GetBatchTaskResultRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_BATCH_TASK_RESULT, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetBatchTaskResultResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_model_list - models of an item
    // ------------------------------------------------------------------

    /** Get the model list of an item (explicit access token; client default host). */
    public ShopeeApiResponse<GetModelListResult> getModelList(GetModelListRequest request,
                                                              long shopId, String accessToken) {
        return getModelList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the model list of an item; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetModelListResult> getModelList(GetModelListRequest request,
                                                              long shopId) {
        return getModelList(request, client.registry().target(shopId));
    }

    /** Get the model list of an item; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetModelListResult> getModelList(GetModelListRequest request,
                                                              String shopAlias) {
        return getModelList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetModelListResult> getModelList(GetModelListRequest request,
                                                               ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_MODEL_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetModelListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.add_model - add models to an item
    // ------------------------------------------------------------------

    /** Add models to an item (explicit access token; client default host). */
    public ShopeeApiResponse<AddModelResult> addModel(AddModelRequest request,
                                                      long shopId, String accessToken) {
        return addModel(request, ShopTarget.of(shopId, accessToken));
    }

    /** Add models to an item; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<AddModelResult> addModel(AddModelRequest request, long shopId) {
        return addModel(request, client.registry().target(shopId));
    }

    /** Add models to an item; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<AddModelResult> addModel(AddModelRequest request, String shopAlias) {
        return addModel(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddModelResult> addModel(AddModelRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD_MODEL, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, AddModelResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.update_model - update models
    // ------------------------------------------------------------------

    /** Update models of an item (explicit access token; client default host). */
    public ShopeeApiResponse<Void> updateModel(UpdateModelRequest request,
                                               long shopId, String accessToken) {
        return updateModel(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update models of an item; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<Void> updateModel(UpdateModelRequest request, long shopId) {
        return updateModel(request, client.registry().target(shopId));
    }

    /** Update models of an item; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<Void> updateModel(UpdateModelRequest request, String shopAlias) {
        return updateModel(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> updateModel(UpdateModelRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_MODEL, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.product.delete_model - delete a model
    // ------------------------------------------------------------------

    /** Delete a model of an item (explicit access token; client default host). */
    public ShopeeApiResponse<Void> deleteModel(DeleteModelRequest request,
                                               long shopId, String accessToken) {
        return deleteModel(request, ShopTarget.of(shopId, accessToken));
    }

    /** Delete a model of an item; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<Void> deleteModel(DeleteModelRequest request, long shopId) {
        return deleteModel(request, client.registry().target(shopId));
    }

    /** Delete a model of an item; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<Void> deleteModel(DeleteModelRequest request, String shopAlias) {
        return deleteModel(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> deleteModel(DeleteModelRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_DELETE_MODEL, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.product.init_tier_variation - initialise tier variations
    // ------------------------------------------------------------------

    /** Initialise the tier variations of an item (explicit access token). */
    public ShopeeApiResponse<InitTierVariationResult> initTierVariation(
            InitTierVariationRequest request, long shopId, String accessToken) {
        return initTierVariation(request, ShopTarget.of(shopId, accessToken));
    }

    /** Initialise the tier variations of an item; shop resolved by shopId. */
    public ShopeeApiResponse<InitTierVariationResult> initTierVariation(
            InitTierVariationRequest request, long shopId) {
        return initTierVariation(request, client.registry().target(shopId));
    }

    /** Initialise the tier variations of an item; shop resolved by alias. */
    public ShopeeApiResponse<InitTierVariationResult> initTierVariation(
            InitTierVariationRequest request, String shopAlias) {
        return initTierVariation(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<InitTierVariationResult> initTierVariation(
            InitTierVariationRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_INIT_TIER_VARIATION, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, InitTierVariationResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.update_tier_variation - update tier variations
    // ------------------------------------------------------------------

    /** Update the tier variations of an item (explicit access token). */
    public ShopeeApiResponse<Void> updateTierVariation(UpdateTierVariationRequest request,
                                                       long shopId, String accessToken) {
        return updateTierVariation(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update the tier variations of an item; shop resolved by shopId. */
    public ShopeeApiResponse<Void> updateTierVariation(UpdateTierVariationRequest request,
                                                       long shopId) {
        return updateTierVariation(request, client.registry().target(shopId));
    }

    /** Update the tier variations of an item; shop resolved by alias. */
    public ShopeeApiResponse<Void> updateTierVariation(UpdateTierVariationRequest request,
                                                       String shopAlias) {
        return updateTierVariation(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> updateTierVariation(UpdateTierVariationRequest request,
                                                        ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_TIER_VARIATION, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_item_base_info - base info of items
    // ------------------------------------------------------------------

    /** Get the base info of items (explicit access token; client default host). */
    public ShopeeApiResponse<GetItemBaseInfoResult> getItemBaseInfo(GetItemBaseInfoRequest request,
                                                                    long shopId, String accessToken) {
        return getItemBaseInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the base info of items; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetItemBaseInfoResult> getItemBaseInfo(GetItemBaseInfoRequest request,
                                                                    long shopId) {
        return getItemBaseInfo(request, client.registry().target(shopId));
    }

    /** Get the base info of items; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetItemBaseInfoResult> getItemBaseInfo(GetItemBaseInfoRequest request,
                                                                    String shopAlias) {
        return getItemBaseInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetItemBaseInfoResult> getItemBaseInfo(GetItemBaseInfoRequest request,
                                                                     ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_ITEM_BASE_INFO, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetItemBaseInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_kit_item_info - kit item info
    // ------------------------------------------------------------------

    /** Get the info of a kit item (explicit access token; client default host). */
    public ShopeeApiResponse<GetKitItemInfoResult> getKitItemInfo(GetKitItemInfoRequest request,
                                                                  long shopId, String accessToken) {
        return getKitItemInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the info of a kit item; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetKitItemInfoResult> getKitItemInfo(GetKitItemInfoRequest request,
                                                                  long shopId) {
        return getKitItemInfo(request, client.registry().target(shopId));
    }

    /** Get the info of a kit item; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetKitItemInfoResult> getKitItemInfo(GetKitItemInfoRequest request,
                                                                  String shopAlias) {
        return getKitItemInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetKitItemInfoResult> getKitItemInfo(GetKitItemInfoRequest request,
                                                                   ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_KIT_ITEM_INFO, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetKitItemInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_kit_item_limit - kit item category limits
    // ------------------------------------------------------------------

    /** Get the kit item limits of a category (explicit access token). */
    public ShopeeApiResponse<GetKitItemLimitResult> getKitItemLimit(GetKitItemLimitRequest request,
                                                                    long shopId, String accessToken) {
        return getKitItemLimit(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the kit item limits of a category; shop resolved by shopId. */
    public ShopeeApiResponse<GetKitItemLimitResult> getKitItemLimit(GetKitItemLimitRequest request,
                                                                    long shopId) {
        return getKitItemLimit(request, client.registry().target(shopId));
    }

    /** Get the kit item limits of a category; shop resolved by alias. */
    public ShopeeApiResponse<GetKitItemLimitResult> getKitItemLimit(GetKitItemLimitRequest request,
                                                                    String shopAlias) {
        return getKitItemLimit(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetKitItemLimitResult> getKitItemLimit(GetKitItemLimitRequest request,
                                                                     ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_KIT_ITEM_LIMIT, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetKitItemLimitResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.add_kit_item - add a kit item
    // ------------------------------------------------------------------

    /** Add a kit item (explicit access token; client default host). */
    public ShopeeApiResponse<AddKitItemResult> addKitItem(AddKitItemRequest request,
                                                          long shopId, String accessToken) {
        return addKitItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Add a kit item; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<AddKitItemResult> addKitItem(AddKitItemRequest request, long shopId) {
        return addKitItem(request, client.registry().target(shopId));
    }

    /** Add a kit item; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<AddKitItemResult> addKitItem(AddKitItemRequest request, String shopAlias) {
        return addKitItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddKitItemResult> addKitItem(AddKitItemRequest request,
                                                           ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD_KIT_ITEM, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, AddKitItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.update_kit_item - update a kit item
    // ------------------------------------------------------------------

    /** Update a kit item (explicit access token; client default host). */
    public ShopeeApiResponse<Void> updateKitItem(UpdateKitItemRequest request,
                                                 long shopId, String accessToken) {
        return updateKitItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update a kit item; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<Void> updateKitItem(UpdateKitItemRequest request, long shopId) {
        return updateKitItem(request, client.registry().target(shopId));
    }

    /** Update a kit item; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<Void> updateKitItem(UpdateKitItemRequest request, String shopAlias) {
        return updateKitItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> updateKitItem(UpdateKitItemRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_KIT_ITEM, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_size_chart_list - list size charts of a category
    // ------------------------------------------------------------------

    /** List size charts (explicit access token; client default host). */
    public ShopeeApiResponse<GetSizeChartListResult> getSizeChartList(
            GetSizeChartListRequest request, long shopId, String accessToken) {
        return getSizeChartList(request, ShopTarget.of(shopId, accessToken));
    }

    /** List size charts; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetSizeChartListResult> getSizeChartList(
            GetSizeChartListRequest request, long shopId) {
        return getSizeChartList(request, client.registry().target(shopId));
    }

    /** List size charts; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetSizeChartListResult> getSizeChartList(
            GetSizeChartListRequest request, String shopAlias) {
        return getSizeChartList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetSizeChartListResult> getSizeChartList(
            GetSizeChartListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SIZE_CHART_LIST, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetSizeChartListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_size_chart_detail - size chart detail
    // ------------------------------------------------------------------

    /** Get size chart detail (explicit access token; client default host). */
    public ShopeeApiResponse<GetSizeChartDetailResult> getSizeChartDetail(
            GetSizeChartDetailRequest request, long shopId, String accessToken) {
        return getSizeChartDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get size chart detail; shop resolved from the ShopRegistry by shopId. */
    public ShopeeApiResponse<GetSizeChartDetailResult> getSizeChartDetail(
            GetSizeChartDetailRequest request, long shopId) {
        return getSizeChartDetail(request, client.registry().target(shopId));
    }

    /** Get size chart detail; shop resolved from the ShopRegistry by alias. */
    public ShopeeApiResponse<GetSizeChartDetailResult> getSizeChartDetail(
            GetSizeChartDetailRequest request, String shopAlias) {
        return getSizeChartDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetSizeChartDetailResult> getSizeChartDetail(
            GetSizeChartDetailRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SIZE_CHART_DETAIL,
                ApiType.SHOP, target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetSizeChartDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_variations - standardised variation tree of a category
    // ------------------------------------------------------------------

    /**
     * Get the standardised variation tree (explicit access token; client
     * default host). The payload lives in the {@code data} envelope field.
     */
    public ShopeeApiResponse<GetVariationsResult> getVariations(GetVariationsRequest request,
                                                                long shopId, String accessToken) {
        return getVariations(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the standardised variation tree; shop resolved by shopId. */
    public ShopeeApiResponse<GetVariationsResult> getVariations(GetVariationsRequest request,
                                                                long shopId) {
        return getVariations(request, client.registry().target(shopId));
    }

    /** Get the standardised variation tree; shop resolved by alias. */
    public ShopeeApiResponse<GetVariationsResult> getVariations(GetVariationsRequest request,
                                                                String shopAlias) {
        return getVariations(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetVariationsResult> getVariations(GetVariationsRequest request,
                                                                 ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.builder()
                .apiPath(PATH_GET_VARIATION_TREE).apiType(ApiType.SHOP)
                .method(HttpMethod.GET).scopeId(target.getScopeId())
                .queryParams(request.toQueryParams()).dataField("data").build();
        return client.execute(target, apiRequest, GetVariationsResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_item_content_diagnosis_result
    // ------------------------------------------------------------------

    /** Get content diagnosis results (explicit access token; client default host). */
    public ShopeeApiResponse<GetItemContentDiagnosisResult> getItemContentDiagnosisResult(
            GetItemContentDiagnosisResultRequest request, long shopId, String accessToken) {
        return getItemContentDiagnosisResult(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get content diagnosis results; shop resolved by shopId. */
    public ShopeeApiResponse<GetItemContentDiagnosisResult> getItemContentDiagnosisResult(
            GetItemContentDiagnosisResultRequest request, long shopId) {
        return getItemContentDiagnosisResult(request, client.registry().target(shopId));
    }

    /** Get content diagnosis results; shop resolved by alias. */
    public ShopeeApiResponse<GetItemContentDiagnosisResult> getItemContentDiagnosisResult(
            GetItemContentDiagnosisResultRequest request, String shopAlias) {
        return getItemContentDiagnosisResult(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetItemContentDiagnosisResult> getItemContentDiagnosisResult(
            GetItemContentDiagnosisResultRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_ITEM_CONTENT_DIAGNOSIS_RESULT,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetItemContentDiagnosisResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_item_list_by_content_diagnosis
    // ------------------------------------------------------------------

    /** List items by content diagnosis (explicit access token; client default host). */
    public ShopeeApiResponse<GetItemListByContentDiagnosisResult> getItemListByContentDiagnosis(
            GetItemListByContentDiagnosisRequest request, long shopId, String accessToken) {
        return getItemListByContentDiagnosis(request, ShopTarget.of(shopId, accessToken));
    }

    /** List items by content diagnosis; shop resolved by shopId. */
    public ShopeeApiResponse<GetItemListByContentDiagnosisResult> getItemListByContentDiagnosis(
            GetItemListByContentDiagnosisRequest request, long shopId) {
        return getItemListByContentDiagnosis(request, client.registry().target(shopId));
    }

    /** List items by content diagnosis; shop resolved by alias. */
    public ShopeeApiResponse<GetItemListByContentDiagnosisResult> getItemListByContentDiagnosis(
            GetItemListByContentDiagnosisRequest request, String shopAlias) {
        return getItemListByContentDiagnosis(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetItemListByContentDiagnosisResult> getItemListByContentDiagnosis(
            GetItemListByContentDiagnosisRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_ITEM_LIST_BY_CONTENT_DIAGNOSIS,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetItemListByContentDiagnosisResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.search_attribute_value_list
    // ------------------------------------------------------------------

    /** Search predefined attribute values (explicit access token; client default host). */
    public ShopeeApiResponse<SearchAttributeValueListResult> searchAttributeValueList(
            SearchAttributeValueListRequest request, long shopId, String accessToken) {
        return searchAttributeValueList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Search predefined attribute values; shop resolved by shopId. */
    public ShopeeApiResponse<SearchAttributeValueListResult> searchAttributeValueList(
            SearchAttributeValueListRequest request, long shopId) {
        return searchAttributeValueList(request, client.registry().target(shopId));
    }

    /** Search predefined attribute values; shop resolved by alias. */
    public ShopeeApiResponse<SearchAttributeValueListResult> searchAttributeValueList(
            SearchAttributeValueListRequest request, String shopAlias) {
        return searchAttributeValueList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SearchAttributeValueListResult> searchAttributeValueList(
            SearchAttributeValueListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SEARCH_ATTRIBUTE_VALUE_LIST,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, SearchAttributeValueListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_product_certification_rule
    // ------------------------------------------------------------------

    /** Get product certification rules (explicit access token; client default host). */
    public ShopeeApiResponse<GetProductCertificationRuleResult> getProductCertificationRule(
            GetProductCertificationRuleRequest request, long shopId, String accessToken) {
        return getProductCertificationRule(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get product certification rules; shop resolved by shopId. */
    public ShopeeApiResponse<GetProductCertificationRuleResult> getProductCertificationRule(
            GetProductCertificationRuleRequest request, long shopId) {
        return getProductCertificationRule(request, client.registry().target(shopId));
    }

    /** Get product certification rules; shop resolved by alias. */
    public ShopeeApiResponse<GetProductCertificationRuleResult> getProductCertificationRule(
            GetProductCertificationRuleRequest request, String shopAlias) {
        return getProductCertificationRule(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetProductCertificationRuleResult> getProductCertificationRule(
            GetProductCertificationRuleRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_PRODUCT_CERTIFICATION_RULE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetProductCertificationRuleResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.search_unpackaged_model_list
    // ------------------------------------------------------------------

    /** Search unpackaged models (explicit access token; client default host). */
    public ShopeeApiResponse<SearchUnpackagedModelListResult> searchUnpackagedModelList(
            SearchUnpackagedModelListRequest request, long shopId, String accessToken) {
        return searchUnpackagedModelList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Search unpackaged models; shop resolved by shopId. */
    public ShopeeApiResponse<SearchUnpackagedModelListResult> searchUnpackagedModelList(
            SearchUnpackagedModelListRequest request, long shopId) {
        return searchUnpackagedModelList(request, client.registry().target(shopId));
    }

    /** Search unpackaged models; shop resolved by alias. */
    public ShopeeApiResponse<SearchUnpackagedModelListResult> searchUnpackagedModelList(
            SearchUnpackagedModelListRequest request, String shopAlias) {
        return searchUnpackagedModelList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SearchUnpackagedModelListResult> searchUnpackagedModelList(
            SearchUnpackagedModelListRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SEARCH_UNPACKAGED_MODEL_LIST,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, SearchUnpackagedModelListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.generate_kit_image
    // ------------------------------------------------------------------

    /** Generate a kit image (explicit access token; client default host). */
    public ShopeeApiResponse<GenerateKitImageResult> generateKitImage(
            GenerateKitImageRequest request, long shopId, String accessToken) {
        return generateKitImage(request, ShopTarget.of(shopId, accessToken));
    }

    /** Generate a kit image; shop resolved by shopId. */
    public ShopeeApiResponse<GenerateKitImageResult> generateKitImage(
            GenerateKitImageRequest request, long shopId) {
        return generateKitImage(request, client.registry().target(shopId));
    }

    /** Generate a kit image; shop resolved by alias. */
    public ShopeeApiResponse<GenerateKitImageResult> generateKitImage(
            GenerateKitImageRequest request, String shopAlias) {
        return generateKitImage(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GenerateKitImageResult> generateKitImage(
            GenerateKitImageRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GENERATE_KIT_IMAGE, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GenerateKitImageResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_item_tenure_info
    // ------------------------------------------------------------------

    /** Get item tenure info (explicit access token; client default host). */
    public ShopeeApiResponse<GetItemTenureInfoResult> getItemTenureInfo(
            GetItemTenureInfoRequest request, long shopId, String accessToken) {
        return getItemTenureInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get item tenure info; shop resolved by shopId. */
    public ShopeeApiResponse<GetItemTenureInfoResult> getItemTenureInfo(
            GetItemTenureInfoRequest request, long shopId) {
        return getItemTenureInfo(request, client.registry().target(shopId));
    }

    /** Get item tenure info; shop resolved by alias. */
    public ShopeeApiResponse<GetItemTenureInfoResult> getItemTenureInfo(
            GetItemTenureInfoRequest request, String shopAlias) {
        return getItemTenureInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetItemTenureInfoResult> getItemTenureInfo(
            GetItemTenureInfoRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_ITEM_TENURE_INFO,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetItemTenureInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.set_item_tenure_info
    // ------------------------------------------------------------------

    /** Set item tenure info (explicit access token; client default host). */
    public ShopeeApiResponse<SetItemTenureInfoResult> setItemTenureInfo(
            SetItemTenureInfoRequest request, long shopId, String accessToken) {
        return setItemTenureInfo(request, ShopTarget.of(shopId, accessToken));
    }

    /** Set item tenure info; shop resolved by shopId. */
    public ShopeeApiResponse<SetItemTenureInfoResult> setItemTenureInfo(
            SetItemTenureInfoRequest request, long shopId) {
        return setItemTenureInfo(request, client.registry().target(shopId));
    }

    /** Set item tenure info; shop resolved by alias. */
    public ShopeeApiResponse<SetItemTenureInfoResult> setItemTenureInfo(
            SetItemTenureInfoRequest request, String shopAlias) {
        return setItemTenureInfo(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SetItemTenureInfoResult> setItemTenureInfo(
            SetItemTenureInfoRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SET_ITEM_TENURE_INFO,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, SetItemTenureInfoResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_mart_item_mapping_by_id
    // ------------------------------------------------------------------

    /** Get the Mart item mapping by Mart item id (explicit access token). */
    public ShopeeApiResponse<GetMartItemMappingResult> getMartItemMappingById(
            GetMartItemMappingByIdRequest request, long shopId, String accessToken) {
        return getMartItemMappingById(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the Mart item mapping by Mart item id; shop resolved by shopId. */
    public ShopeeApiResponse<GetMartItemMappingResult> getMartItemMappingById(
            GetMartItemMappingByIdRequest request, long shopId) {
        return getMartItemMappingById(request, client.registry().target(shopId));
    }

    /** Get the Mart item mapping by Mart item id; shop resolved by alias. */
    public ShopeeApiResponse<GetMartItemMappingResult> getMartItemMappingById(
            GetMartItemMappingByIdRequest request, String shopAlias) {
        return getMartItemMappingById(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetMartItemMappingResult> getMartItemMappingById(
            GetMartItemMappingByIdRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_MART_ITEM_MAPPING_BY_ID,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetMartItemMappingResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_mart_item_by_outlet_item_id
    // ------------------------------------------------------------------

    /** Get the Mart item by outlet item id (explicit access token). */
    public ShopeeApiResponse<GetMartItemMappingResult> getMartItemByOutletItemId(
            GetMartItemByOutletItemIdRequest request, long shopId, String accessToken) {
        return getMartItemByOutletItemId(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get the Mart item by outlet item id; shop resolved by shopId. */
    public ShopeeApiResponse<GetMartItemMappingResult> getMartItemByOutletItemId(
            GetMartItemByOutletItemIdRequest request, long shopId) {
        return getMartItemByOutletItemId(request, client.registry().target(shopId));
    }

    /** Get the Mart item by outlet item id; shop resolved by alias. */
    public ShopeeApiResponse<GetMartItemMappingResult> getMartItemByOutletItemId(
            GetMartItemByOutletItemIdRequest request, String shopAlias) {
        return getMartItemByOutletItemId(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetMartItemMappingResult> getMartItemByOutletItemId(
            GetMartItemByOutletItemIdRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_GET_MART_ITEM_BY_OUTLET_ITEM_ID,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, GetMartItemMappingResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.batch_update_outlet_price
    // ------------------------------------------------------------------

    /** Batch update outlet prices (explicit access token). */
    public ShopeeApiResponse<BatchTaskIdResult> batchUpdateOutletPrice(
            BatchUpdateOutletPriceRequest request, long shopId, String accessToken) {
        return batchUpdateOutletPrice(request, ShopTarget.of(shopId, accessToken));
    }

    /** Batch update outlet prices; shop resolved by shopId. */
    public ShopeeApiResponse<BatchTaskIdResult> batchUpdateOutletPrice(
            BatchUpdateOutletPriceRequest request, long shopId) {
        return batchUpdateOutletPrice(request, client.registry().target(shopId));
    }

    /** Batch update outlet prices; shop resolved by alias. */
    public ShopeeApiResponse<BatchTaskIdResult> batchUpdateOutletPrice(
            BatchUpdateOutletPriceRequest request, String shopAlias) {
        return batchUpdateOutletPrice(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BatchTaskIdResult> batchUpdateOutletPrice(
            BatchUpdateOutletPriceRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_BATCH_UPDATE_OUTLET_PRICE,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, BatchTaskIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.batch_update_outlet_stock
    // ------------------------------------------------------------------

    /** Batch update outlet stock (explicit access token). */
    public ShopeeApiResponse<BatchTaskIdResult> batchUpdateOutletStock(
            BatchUpdateOutletStockRequest request, long shopId, String accessToken) {
        return batchUpdateOutletStock(request, ShopTarget.of(shopId, accessToken));
    }

    /** Batch update outlet stock; shop resolved by shopId. */
    public ShopeeApiResponse<BatchTaskIdResult> batchUpdateOutletStock(
            BatchUpdateOutletStockRequest request, long shopId) {
        return batchUpdateOutletStock(request, client.registry().target(shopId));
    }

    /** Batch update outlet stock; shop resolved by alias. */
    public ShopeeApiResponse<BatchTaskIdResult> batchUpdateOutletStock(
            BatchUpdateOutletStockRequest request, String shopAlias) {
        return batchUpdateOutletStock(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BatchTaskIdResult> batchUpdateOutletStock(
            BatchUpdateOutletStockRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_BATCH_UPDATE_OUTLET_STOCK,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, BatchTaskIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.batch_publish_item_to_outlet_shop
    // ------------------------------------------------------------------

    /** Batch publish Mart items to outlet shops (explicit access token). */
    public ShopeeApiResponse<BatchTaskIdResult> batchPublishItemToOutletShop(
            BatchPublishItemToOutletShopRequest request, long shopId, String accessToken) {
        return batchPublishItemToOutletShop(request, ShopTarget.of(shopId, accessToken));
    }

    /** Batch publish Mart items to outlet shops; shop resolved by shopId. */
    public ShopeeApiResponse<BatchTaskIdResult> batchPublishItemToOutletShop(
            BatchPublishItemToOutletShopRequest request, long shopId) {
        return batchPublishItemToOutletShop(request, client.registry().target(shopId));
    }

    /** Batch publish Mart items to outlet shops; shop resolved by alias. */
    public ShopeeApiResponse<BatchTaskIdResult> batchPublishItemToOutletShop(
            BatchPublishItemToOutletShopRequest request, String shopAlias) {
        return batchPublishItemToOutletShop(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BatchTaskIdResult> batchPublishItemToOutletShop(
            BatchPublishItemToOutletShopRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest =
                ShopeeApiRequest.post(PATH_BATCH_PUBLISH_ITEM_TO_OUTLET_SHOP, ApiType.SHOP,
                        target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, BatchTaskIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.publish_item_to_outlet_shop
    // ------------------------------------------------------------------

    /**
     * Publish one Mart item to an outlet shop (explicit access token).
     * The endpoint has no published doc page; it mirrors the batch
     * variant with a single item.
     */
    public ShopeeApiResponse<BatchTaskIdResult> publishItemToOutletShop(
            PublishItemToOutletShopRequest request, long shopId, String accessToken) {
        return publishItemToOutletShop(request, ShopTarget.of(shopId, accessToken));
    }

    /** Publish one Mart item to an outlet shop; shop resolved by shopId. */
    public ShopeeApiResponse<BatchTaskIdResult> publishItemToOutletShop(
            PublishItemToOutletShopRequest request, long shopId) {
        return publishItemToOutletShop(request, client.registry().target(shopId));
    }

    /** Publish one Mart item to an outlet shop; shop resolved by alias. */
    public ShopeeApiResponse<BatchTaskIdResult> publishItemToOutletShop(
            PublishItemToOutletShopRequest request, String shopAlias) {
        return publishItemToOutletShop(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BatchTaskIdResult> publishItemToOutletShop(
            PublishItemToOutletShopRequest request, ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_PUBLISH_ITEM_TO_OUTLET_SHOP,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, BatchTaskIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.batch_add_item
    // ------------------------------------------------------------------

    /** Batch add items (explicit access token). */
    public ShopeeApiResponse<BatchTaskIdResult> batchAddItem(BatchAddItemRequest request,
                                                             long shopId, String accessToken) {
        return batchAddItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Batch add items; shop resolved by shopId. */
    public ShopeeApiResponse<BatchTaskIdResult> batchAddItem(BatchAddItemRequest request,
                                                             long shopId) {
        return batchAddItem(request, client.registry().target(shopId));
    }

    /** Batch add items; shop resolved by alias. */
    public ShopeeApiResponse<BatchTaskIdResult> batchAddItem(BatchAddItemRequest request,
                                                             String shopAlias) {
        return batchAddItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<BatchTaskIdResult> batchAddItem(BatchAddItemRequest request,
                                                              ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_BATCH_ADD_ITEM, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, BatchTaskIdResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_ssp_detail
    // ------------------------------------------------------------------

    /** Get SSP detail (explicit access token). */
    public ShopeeApiResponse<GetSspDetailResult> getSspDetail(GetSspDetailRequest request,
                                                              long shopId, String accessToken) {
        return getSspDetail(request, ShopTarget.of(shopId, accessToken));
    }

    /** Get SSP detail; shop resolved by shopId. */
    public ShopeeApiResponse<GetSspDetailResult> getSspDetail(GetSspDetailRequest request,
                                                              long shopId) {
        return getSspDetail(request, client.registry().target(shopId));
    }

    /** Get SSP detail; shop resolved by alias. */
    public ShopeeApiResponse<GetSspDetailResult> getSspDetail(GetSspDetailRequest request,
                                                              String shopAlias) {
        return getSspDetail(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetSspDetailResult> getSspDetail(GetSspDetailRequest request,
                                                               ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SSP_DETAIL, ApiType.SHOP,
                target.getScopeId(), request.toQueryParams());
        return client.execute(target, apiRequest, GetSspDetailResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.get_ssp_recommendation
    // ------------------------------------------------------------------

    /**
     * Get SSP enrollment recommendations (explicit access token).
     * Param-less endpoint.
     */
    public ShopeeApiResponse<GetSspRecommendationResult> getSspRecommendation(
            long shopId, String accessToken) {
        return getSspRecommendation(ShopTarget.of(shopId, accessToken));
    }

    /** Get SSP enrollment recommendations; shop resolved by shopId. */
    public ShopeeApiResponse<GetSspRecommendationResult> getSspRecommendation(long shopId) {
        return getSspRecommendation(client.registry().target(shopId));
    }

    /** Get SSP enrollment recommendations; shop resolved by alias. */
    public ShopeeApiResponse<GetSspRecommendationResult> getSspRecommendation(
            String shopAlias) {
        return getSspRecommendation(client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<GetSspRecommendationResult> getSspRecommendation(
            ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.get(PATH_GET_SSP_RECOMMENDATION,
                ApiType.SHOP, target.getScopeId(), null);
        return client.execute(target, apiRequest, GetSspRecommendationResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.search_ssp_list
    // ------------------------------------------------------------------

    /** Search SSPs by title or image (explicit access token). */
    public ShopeeApiResponse<SearchSspListResult> searchSspList(SearchSspListRequest request,
                                                                long shopId, String accessToken) {
        return searchSspList(request, ShopTarget.of(shopId, accessToken));
    }

    /** Search SSPs by title or image; shop resolved by shopId. */
    public ShopeeApiResponse<SearchSspListResult> searchSspList(SearchSspListRequest request,
                                                                long shopId) {
        return searchSspList(request, client.registry().target(shopId));
    }

    /** Search SSPs by title or image; shop resolved by alias. */
    public ShopeeApiResponse<SearchSspListResult> searchSspList(SearchSspListRequest request,
                                                                String shopAlias) {
        return searchSspList(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<SearchSspListResult> searchSspList(SearchSspListRequest request,
                                                                 ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_SEARCH_SSP_LIST, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, SearchSspListResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.link_item_to_ssp
    // ------------------------------------------------------------------

    /** Link item models to SSP CSSPs (explicit access token). */
    public ShopeeApiResponse<Void> linkItemToSsp(LinkItemToSspRequest request,
                                                 long shopId, String accessToken) {
        return linkItemToSsp(request, ShopTarget.of(shopId, accessToken));
    }

    /** Link item models to SSP CSSPs; shop resolved by shopId. */
    public ShopeeApiResponse<Void> linkItemToSsp(LinkItemToSspRequest request, long shopId) {
        return linkItemToSsp(request, client.registry().target(shopId));
    }

    /** Link item models to SSP CSSPs; shop resolved by alias. */
    public ShopeeApiResponse<Void> linkItemToSsp(LinkItemToSspRequest request, String shopAlias) {
        return linkItemToSsp(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> linkItemToSsp(LinkItemToSspRequest request,
                                                  ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_LINK_ITEM_TO_SSP, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.product.unlink_item_from_ssp
    // ------------------------------------------------------------------

    /** Unlink item models from SSP CSSPs (explicit access token). */
    public ShopeeApiResponse<Void> unlinkItemFromSsp(UnlinkItemFromSspRequest request,
                                                     long shopId, String accessToken) {
        return unlinkItemFromSsp(request, ShopTarget.of(shopId, accessToken));
    }

    /** Unlink item models from SSP CSSPs; shop resolved by shopId. */
    public ShopeeApiResponse<Void> unlinkItemFromSsp(UnlinkItemFromSspRequest request,
                                                     long shopId) {
        return unlinkItemFromSsp(request, client.registry().target(shopId));
    }

    /** Unlink item models from SSP CSSPs; shop resolved by alias. */
    public ShopeeApiResponse<Void> unlinkItemFromSsp(UnlinkItemFromSspRequest request,
                                                     String shopAlias) {
        return unlinkItemFromSsp(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<Void> unlinkItemFromSsp(UnlinkItemFromSspRequest request,
                                                      ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UNLINK_ITEM_FROM_SSP,
                ApiType.SHOP, target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, Void.class);
    }

    // ------------------------------------------------------------------
    // v2.product.add_item
    // ------------------------------------------------------------------

    /**
     * Add a single item (explicit access token).
     * Returns the created item, not a task id.
     */
    public ShopeeApiResponse<AddItemResult> addItem(AddItemRequest request,
                                                    long shopId, String accessToken) {
        return addItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Add a single item; shop resolved by shopId. */
    public ShopeeApiResponse<AddItemResult> addItem(AddItemRequest request, long shopId) {
        return addItem(request, client.registry().target(shopId));
    }

    /** Add a single item; shop resolved by alias. */
    public ShopeeApiResponse<AddItemResult> addItem(AddItemRequest request, String shopAlias) {
        return addItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<AddItemResult> addItem(AddItemRequest request,
                                                     ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_ADD_ITEM, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, AddItemResult.class);
    }

    // ------------------------------------------------------------------
    // v2.product.update_item
    // ------------------------------------------------------------------

    /**
     * Update a single item (explicit access token); partial update -
     * only the provided fields change.
     */
    public ShopeeApiResponse<UpdateItemResult> updateItem(UpdateItemRequest request,
                                                          long shopId, String accessToken) {
        return updateItem(request, ShopTarget.of(shopId, accessToken));
    }

    /** Update a single item; shop resolved by shopId. */
    public ShopeeApiResponse<UpdateItemResult> updateItem(UpdateItemRequest request,
                                                          long shopId) {
        return updateItem(request, client.registry().target(shopId));
    }

    /** Update a single item; shop resolved by alias. */
    public ShopeeApiResponse<UpdateItemResult> updateItem(UpdateItemRequest request,
                                                          String shopAlias) {
        return updateItem(request, client.registry().target(shopAlias));
    }

    private ShopeeApiResponse<UpdateItemResult> updateItem(UpdateItemRequest request,
                                                           ShopTarget target) {
        ShopeeApiRequest apiRequest = ShopeeApiRequest.post(PATH_UPDATE_ITEM, ApiType.SHOP,
                target.getScopeId(), request.toPayload());
        return client.execute(target, apiRequest, UpdateItemResult.class);
    }
}