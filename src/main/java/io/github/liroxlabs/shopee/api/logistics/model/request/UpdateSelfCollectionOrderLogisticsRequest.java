package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
import java.util.List;

/**
 * Request of {@code v2.logistics.update_self_collection_order_logistics}
 * ({@code POST /api/v2/logistics/update_self_collection_order_logistics}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateSelfCollectionOrderLogisticsRequest {

    private static final List<String> ACTIONS =
            Arrays.asList("ready_for_collection", "order_collected");

    /** Shopee's unique identifier for the package under the order. */
    private String packageNumber;

    /**
     * The order logistics action: ready_for_collection or
     * order_collected.
     */
    private String selfCollectionLogisticsAction;

    /**
     * Image ids proving the buyer collected the order at the store
     * (required when the action is {@code order_collected}).
     */
    private List<String> epocImageList;

    /**
     * PIN code required for prescription orders when the buyer collects
     * at the shop.
     */
    private String pin;

    private UpdateSelfCollectionOrderLogisticsRequest(
            String packageNumber,
            String selfCollectionLogisticsAction,
            List<String> epocImageList,
            String pin) {
        this.packageNumber = packageNumber;
        this.selfCollectionLogisticsAction = selfCollectionLogisticsAction;
        this.epocImageList = epocImageList;
        this.pin = pin;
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
        if (packageNumber == null || packageNumber.isEmpty()) {
            throw new IllegalArgumentException("packageNumber is required");
        }
        if (selfCollectionLogisticsAction == null || !ACTIONS.contains(
                selfCollectionLogisticsAction)) {
            throw new IllegalArgumentException(
                    "selfCollectionLogisticsAction must be ready_for_collection or order_collected");
        }
        if ("order_collected".equals(selfCollectionLogisticsAction)
                && (epocImageList == null || epocImageList.isEmpty())) {
            throw new IllegalArgumentException(
                    "epocImageList is required when selfCollectionLogisticsAction = order_collected");
        }
    }
}