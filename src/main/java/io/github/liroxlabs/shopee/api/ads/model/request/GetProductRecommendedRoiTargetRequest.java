package io.github.liroxlabs.shopee.api.ads.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ads.get_product_recommended_roi_target}: Shopee's
 * recommended ROI target bands for a product ad.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetProductRecommendedRoiTargetRequest {

    /** A random string used to prevent duplicate ads. Required. */
    private String referenceId;

    /** Unique identifier for a product. Required. */
    private Integer itemId;

    private GetProductRecommendedRoiTargetRequest(Builder b) {
        this.referenceId = b.referenceId;
        this.itemId = b.itemId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("reference_id", referenceId);
        m.put("item_id", String.valueOf(itemId));
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (referenceId == null || referenceId.trim().isEmpty()) {
            throw new IllegalArgumentException("referenceId is required");
        }
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String referenceId;
        private Integer itemId;

        public Builder referenceId(String referenceId) {
            this.referenceId = referenceId;
            return this;
        }

        public Builder itemId(Integer itemId) {
            this.itemId = itemId;
            return this;
        }

        public GetProductRecommendedRoiTargetRequest build() {
            GetProductRecommendedRoiTargetRequest request =
                    new GetProductRecommendedRoiTargetRequest(this);
            request.validate();
            return request;
        }
    }
}