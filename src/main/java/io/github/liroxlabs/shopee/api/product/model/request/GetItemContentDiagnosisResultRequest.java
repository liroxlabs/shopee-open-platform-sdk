package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_item_content_diagnosis_result}
 * ({@code POST /api/v2/product/get_item_content_diagnosis_result}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemContentDiagnosisResultRequest {

    /** Item ids; limit [1, 48]. */
    private List<Long> itemIdList;

    private GetItemContentDiagnosisResultRequest(Builder b) {
        this.itemIdList = b.itemIdList == null ? null : new ArrayList<Long>(b.itemIdList);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (itemIdList == null || itemIdList.isEmpty()) {
            throw new IllegalArgumentException("itemIdList is required");
        }
        if (itemIdList.size() > 48) {
            throw new IllegalArgumentException("itemIdList must contain at most 48 items");
        }
        for (Long id : itemIdList) {
            if (id == null) {
                throw new IllegalArgumentException("itemIdList must not contain null entries");
            }
        }
    }

    public static final class Builder {

        private List<Long> itemIdList;

        /** Required: item ids, limit [1, 48]. */
        public Builder itemIdList(List<Long> itemIdList) {
            this.itemIdList = itemIdList;
            return this;
        }

        public GetItemContentDiagnosisResultRequest build() {
            GetItemContentDiagnosisResultRequest request =
                    new GetItemContentDiagnosisResultRequest(this);
            request.validate();
            return request;
        }
    }
}