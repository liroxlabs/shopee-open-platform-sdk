package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_category}: list the category
 * tree of the global product catalog.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetCategoryRequest {

    /** Display language: "zh-hans" or "en". */
    private String language;

    private GetCategoryRequest(Builder b) {
        this.language = b.language;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        if (language != null && !language.isEmpty()) {
            m.put("language", language);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String language;

        public Builder language(String language) {
            this.language = language;
            return this;
        }

        public GetCategoryRequest build() {
            GetCategoryRequest request = new GetCategoryRequest(this);
            request.validate();
            return request;
        }
    }
}