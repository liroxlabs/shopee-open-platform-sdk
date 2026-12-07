package io.github.liroxlabs.shopee.api.ads.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ads.get_recommended_keyword_list}: keywords
 * suggested by Shopee for a product and an input keyword.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetRecommendedKeywordListRequest {

    /** Shopee's unique identifier for an item. Required. */
    private Integer itemId;

    /** The keyword the seller typed in the manually add keyword window. */
    private String inputKeyword;

    private GetRecommendedKeywordListRequest(Builder b) {
        this.itemId = b.itemId;
        this.inputKeyword = b.inputKeyword;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters for the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("item_id", String.valueOf(itemId));
        if (inputKeyword != null) {
            m.put("input_keyword", inputKeyword);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer itemId;
        private String inputKeyword;

        public Builder itemId(Integer itemId) {
            this.itemId = itemId;
            return this;
        }

        public Builder inputKeyword(String inputKeyword) {
            this.inputKeyword = inputKeyword;
            return this;
        }

        public GetRecommendedKeywordListRequest build() {
            GetRecommendedKeywordListRequest request =
                    new GetRecommendedKeywordListRequest(this);
            request.validate();
            return request;
        }
    }
}