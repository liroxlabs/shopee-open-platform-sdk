package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.liroxlabs.shopee.core.json.JsonMapper;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_direct_shop_recommended_price}
 * ({@code GET /api/v2/product/get_direct_shop_recommended_price}).
 *
 * <p>List-valued query parameters are sent as JSON-array strings
 * ({@code direct_shop_regions=["SG"]}, {@code enabled_channel_id_list=[28016]},
 * {@code model_list=[{...}]}); the official sample shows a Go-style dump for
 * {@code model_list}, so the standard JSON form is used here.
 */
@Getter
@ToString
@EqualsAndHashCode
public final class GetDirectShopRecommendedPriceRequest {

    /** Project mapper (snake_case) so the array strings match the wire field names. */
    private static final JsonMapper JSON = new JsonMapper();

    private final long mainItemId;
    private final List<String> directShopRegions;
    private final long categoryId;
    private final List<DirectShopModelEntry> modelList;
    private final List<Long> enabledChannelIdList;

    private GetDirectShopRecommendedPriceRequest(Builder b) {
        this.mainItemId = b.mainItemId;
        this.directShopRegions = b.directShopRegions;
        this.categoryId = b.categoryId;
        this.modelList = b.modelList;
        this.enabledChannelIdList = b.enabledChannelIdList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Business query parameters (null fields omitted). */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new LinkedHashMap<String, String>();
        m.put("main_item_id", String.valueOf(mainItemId));
        if (directShopRegions != null && !directShopRegions.isEmpty()) {
            m.put("direct_shop_regions", toJson(directShopRegions));
        }
        m.put("category_id", String.valueOf(categoryId));
        if (modelList != null && !modelList.isEmpty()) {
            m.put("model_list", toJson(modelList));
        }
        if (enabledChannelIdList != null && !enabledChannelIdList.isEmpty()) {
            m.put("enabled_channel_id_list", toJson(enabledChannelIdList));
        }
        return m;
    }

    private static String toJson(Object value) {
        return JSON.writeValueAsString(value);
    }

    public void validate() {
        if (mainItemId <= 0) {
            throw new IllegalArgumentException("mainItemId is required");
        }
        if (categoryId <= 0) {
            throw new IllegalArgumentException("categoryId is required");
        }
        if (directShopRegions == null || directShopRegions.isEmpty()) {
            throw new IllegalArgumentException("directShopRegions is required");
        }
        if (modelList == null || modelList.isEmpty()) {
            throw new IllegalArgumentException("modelList is required");
        }
        for (DirectShopModelEntry entry : modelList) {
            if (entry == null) {
                throw new IllegalArgumentException("modelList must not contain null entries");
            }
            entry.validate();
        }
        if (enabledChannelIdList == null || enabledChannelIdList.isEmpty()) {
            throw new IllegalArgumentException("enabledChannelIdList is required");
        }
    }

    public static final class Builder {

        private long mainItemId;
        private List<String> directShopRegions;
        private long categoryId;
        private List<DirectShopModelEntry> modelList;
        private List<Long> enabledChannelIdList;

        /** Required: id of the main item. */
        public Builder mainItemId(long mainItemId) {
            this.mainItemId = mainItemId;
            return this;
        }

        /** Required: direct shop regions, e.g. {@code ["SG"]}. */
        public Builder directShopRegions(List<String> directShopRegions) {
            this.directShopRegions = directShopRegions;
            return this;
        }

        public Builder directShopRegions(String... directShopRegions) {
            return directShopRegions(directShopRegions == null ? null : java.util.Arrays.asList(directShopRegions));
        }

        /** Required: the main item's category. */
        public Builder categoryId(long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        /** Required: the main model info. */
        public Builder modelList(List<DirectShopModelEntry> modelList) {
            this.modelList = modelList;
            return this;
        }

        /** Required: the direct shop enabled channels. */
        public Builder enabledChannelIdList(List<Long> enabledChannelIdList) {
            this.enabledChannelIdList = enabledChannelIdList;
            return this;
        }

        public Builder enabledChannelIdList(Long... enabledChannelIdList) {
            return enabledChannelIdList(enabledChannelIdList == null ? null
                    : java.util.Arrays.asList(enabledChannelIdList));
        }

        public GetDirectShopRecommendedPriceRequest build() {
            GetDirectShopRecommendedPriceRequest request = new GetDirectShopRecommendedPriceRequest(this);
            request.validate();
            return request;
        }
    }
}