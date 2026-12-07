package io.github.liroxlabs.shopee.api.logistics.model.request;

import java.util.Arrays;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.update_self_collection_order_logistics}
 * ({@code POST /api/v2/logistics/update_self_collection_order_logistics}).
 */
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

    private UpdateSelfCollectionOrderLogisticsRequest(Builder b) {
        this.packageNumber = b.packageNumber;
        this.selfCollectionLogisticsAction = b.selfCollectionLogisticsAction;
        this.epocImageList = b.epocImageList;
        this.pin = b.pin;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String packageNumber;
        private String selfCollectionLogisticsAction;
        private List<String> epocImageList;
        private String pin;

        public Builder packageNumber(String packageNumber) {
            this.packageNumber = packageNumber;
            return this;
        }

        public Builder selfCollectionLogisticsAction(String selfCollectionLogisticsAction) {
            this.selfCollectionLogisticsAction = selfCollectionLogisticsAction;
            return this;
        }

        public Builder epocImageList(List<String> epocImageList) {
            this.epocImageList = epocImageList;
            return this;
        }

        public Builder pin(String pin) {
            this.pin = pin;
            return this;
        }

        public UpdateSelfCollectionOrderLogisticsRequest build() {
            UpdateSelfCollectionOrderLogisticsRequest request =
                    new UpdateSelfCollectionOrderLogisticsRequest(this);
            request.validate();
            return request;
        }
    }
}