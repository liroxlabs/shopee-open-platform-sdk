package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_attribute_tree}: get the
 * attribute trees of up to 20 categories.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetAttributeTreeRequest {

    /** Maximum number of categories per call. */
    public static final int MAX_CATEGORIES = 20;

    /** Category id list (required, max 20). */
    private List<Long> categoryIdList;

    /** Display language, e.g. "en", "zh-Hans". */
    private String language;

    private GetAttributeTreeRequest(Builder b) {
        this.categoryIdList = b.categoryIdList;
        this.language = b.language;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        m.put("category_id_list",
                GetPublishableShopRequest.join(categoryIdList));
        if (language != null && !language.isEmpty()) {
            m.put("language", language);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (categoryIdList == null || categoryIdList.isEmpty()) {
            throw new IllegalArgumentException(
                    "categoryIdList is required (max " + MAX_CATEGORIES + ")");
        }
        if (categoryIdList.size() > MAX_CATEGORIES) {
            throw new IllegalArgumentException(
                    "categoryIdList accepts at most " + MAX_CATEGORIES
                            + " ids");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<Long> categoryIdList;
        private String language;

        public Builder categoryIdList(List<Long> categoryIdList) {
            this.categoryIdList = categoryIdList;
            return this;
        }

        public Builder language(String language) {
            this.language = language;
            return this;
        }

        public GetAttributeTreeRequest build() {
            GetAttributeTreeRequest request =
                    new GetAttributeTreeRequest(this);
            request.validate();
            return request;
        }
    }
}