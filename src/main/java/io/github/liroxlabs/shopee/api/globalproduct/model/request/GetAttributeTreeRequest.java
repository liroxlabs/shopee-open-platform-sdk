package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.global_product.get_attribute_tree}: get the
 * attribute trees of up to 20 categories.
 */
@Builder(builderClassName = "Builder")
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

    private GetAttributeTreeRequest(List<Long> categoryIdList, String language) {
        this.categoryIdList = categoryIdList;
        this.language = language;
        validate();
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
}