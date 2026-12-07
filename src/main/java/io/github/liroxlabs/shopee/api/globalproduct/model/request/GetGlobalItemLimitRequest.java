package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.get_global_item_limit}: get the
 * publish limits of a category.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetGlobalItemLimitRequest {

    /** Category id. */
    private Long categoryId;

    private GetGlobalItemLimitRequest(Builder b) {
        this.categoryId = b.categoryId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Query parameters of the GET request. */
    public Map<String, String> toQueryParams() {
        Map<String, String> m = new HashMap<String, String>();
        if (categoryId != null) {
            m.put("category_id", String.valueOf(categoryId));
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long categoryId;

        public Builder categoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        public GetGlobalItemLimitRequest build() {
            GetGlobalItemLimitRequest request =
                    new GetGlobalItemLimitRequest(this);
            request.validate();
            return request;
        }
    }
}