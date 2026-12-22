package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * Request of {@code v2.product.search_ssp_list}
 * ({@code POST /api/v2/product/search_ssp_list}).
 *
 * <p>Either a title (at least 3 unicode characters) or a non-empty image
 * id list must be provided; image search ignores the title.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SearchSspListRequest {

    private String title;

    private List<String> imageIdList;

    private SearchSspListRequest(String title, List<String> imageIdList) {
        this.title = title;
        this.imageIdList = imageIdList == null ? null : new ArrayList<String>(imageIdList);
        validate();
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
}