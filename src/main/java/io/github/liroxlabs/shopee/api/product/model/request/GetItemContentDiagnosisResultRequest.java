package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * Request of {@code v2.product.get_item_content_diagnosis_result}
 * ({@code POST /api/v2/product/get_item_content_diagnosis_result}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemContentDiagnosisResultRequest {

    /** Item ids; limit [1, 48]. */
    private List<Long> itemIdList;

    private GetItemContentDiagnosisResultRequest(List<Long> itemIdList) {
        this.itemIdList = itemIdList == null ? null : new ArrayList<Long>(itemIdList);
        validate();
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
}