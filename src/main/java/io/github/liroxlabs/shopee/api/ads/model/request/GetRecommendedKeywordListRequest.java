package io.github.liroxlabs.shopee.api.ads.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.ads.get_recommended_keyword_list}: keywords
 * suggested by Shopee for a product and an input keyword.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetRecommendedKeywordListRequest {

    /** Shopee's unique identifier for an item. Required. */
    private Integer itemId;

    /** The keyword the seller typed in the manually add keyword window. */
    private String inputKeyword;

    private GetRecommendedKeywordListRequest(Integer itemId, String inputKeyword) {
        this.itemId = itemId;
        this.inputKeyword = inputKeyword;
        validate();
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
}