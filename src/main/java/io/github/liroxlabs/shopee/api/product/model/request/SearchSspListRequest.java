package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.search_ssp_list}
 * ({@code POST /api/v2/product/search_ssp_list}).
 *
 * <p>Either a title (at least 3 unicode characters) or a non-empty image
 * id list must be provided; image search ignores the title.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SearchSspListRequest {

    private String title;

    private List<String> imageIdList;

    private SearchSspListRequest(Builder b) {
        this.title = b.title;
        this.imageIdList = b.imageIdList == null ? null : new ArrayList<String>(b.imageIdList);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        boolean hasImages = imageIdList != null && !imageIdList.isEmpty();
        if (!hasImages) {
            if (title == null || title.length() < 3) {
                throw new IllegalArgumentException(
                        "title must have at least 3 characters when imageIdList is empty");
            }
        }
    }

    public static final class Builder {

        private String title;
        private List<String> imageIdList;

        /** Required when imageIdList is empty: search title, at least 3 chars. */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /** Optional: image ids for visually similar search. */
        public Builder imageIdList(List<String> imageIdList) {
            this.imageIdList = imageIdList;
            return this;
        }

        public SearchSspListRequest build() {
            SearchSspListRequest request = new SearchSspListRequest(this);
            request.validate();
            return request;
        }
    }
}