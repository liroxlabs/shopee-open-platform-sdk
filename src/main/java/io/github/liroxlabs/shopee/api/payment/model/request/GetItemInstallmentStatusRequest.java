package io.github.liroxlabs.shopee.api.payment.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.payment.get_item_installment_status}
 * ({@code POST /api/v2/payment/get_item_installment_status}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemInstallmentStatusRequest {

    /** Max item ids per request. */
    public static final int MAX_ITEM_COUNT = 100;

    /** The item id array (max 100). */
    private List<Long> itemIdList;

    private GetItemInstallmentStatusRequest(List<Long> itemIdList) {
        this.itemIdList = itemIdList;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (itemIdList == null || itemIdList.isEmpty()) {
            throw new IllegalArgumentException("itemIdList is required");
        }
        if (itemIdList.size() > MAX_ITEM_COUNT) {
            throw new IllegalArgumentException(
                    "itemIdList supports at most " + MAX_ITEM_COUNT + " entries");
        }
    }
}