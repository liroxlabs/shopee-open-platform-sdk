package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Request of {@code v2.global_product.create_publish_task}: create a
 * task that publishes a global item to one shop.
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreatePublishTaskRequest {

    /** Allowed {@code item_status} values. */
    public static final List<String> ITEM_STATUSES =
            Arrays.asList("NORMAL", "UNAVAILABLE");

    /** Id of global item (required). */
    private Long globalItemId;

    /** Id of shop to publish to (required). */
    private Integer shopId;

    /** Region of shop (required). */
    private String shopRegion;

    /** Item information. */
    private PublishItemEntry item;

    private CreatePublishTaskRequest(
            Long globalItemId,
            Integer shopId,
            String shopRegion,
            PublishItemEntry item) {
        this.globalItemId = globalItemId;
        this.shopId = shopId;
        this.shopRegion = shopRegion;
        this.item = item;
        validate();
    }

    /** JSON payload of the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("global_item_id", globalItemId);
        m.put("shop_id", shopId);
        m.put("shop_region", shopRegion);
        if (item != null) {
            m.put("item", item);
        }
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (globalItemId == null) {
            throw new IllegalArgumentException("globalItemId is required");
        }
        if (shopId == null) {
            throw new IllegalArgumentException("shopId is required");
        }
        if (shopRegion == null || shopRegion.trim().isEmpty()) {
            throw new IllegalArgumentException("shopRegion is required");
        }
    }

    /** Item information of the publish task. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PublishItemEntry {

        /** Name of item. */
        private String itemName;

        /** Description of item. */
        private String description;

        /** Status of item: "NORMAL" or "UNAVAILABLE". */
        private String itemStatus;

        /** Original price of item. */
        private Float originalPrice;

        /** Image information of item. */
        private ImageInfoEntry image;

        /** Model information of item. */
        private List<PublishModelEntry> model;

        /** Size chart image id of item. */
        private String sizeChart;

        /** Logistic information of item. */
        private List<LogisticEntry> logistic;

        /** Preorder information of item. */
        private ItemPreOrderEntry preOrder;

        /** New description field (whitelist sellers only). */
        private DescriptionInfoEntry descriptionInfo;

        /** Standardise tier variation list. */
        private List<StandardiseTierVariationEntry> standardiseTierVariation;

        public PublishItemEntry() {
        }
    }

    /** One model of the publish task. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PublishModelEntry {

        /** Tier index of model. */
        private List<Integer> tierIndex;

        /** Original price of model. */
        private Float originalPrice;

        /** "NORMAL" or "UNAVAILABLE". */
        private String modelStatus;

        public PublishModelEntry() {
        }
    }

    /** One logistic channel of the publish task. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class LogisticEntry {

        /** Logistic id. */
        private Integer logisticId;

        /** If this logistic channel is enabled. */
        private Boolean enabled;

        /** Shipping fee. */
        private Float shippingFee;

        /** Size id. */
        private Integer sizeId;

        /** If this logistic channel is free. */
        private Boolean isFree;

        public LogisticEntry() {
        }
    }

    /** Preorder information of the publish task item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemPreOrderEntry {

        /** If this item is preorder. */
        private Boolean isPreOrder;

        /** Days to ship (mandatory when isPreOrder is true). */
        private Integer daysToShip;

        public ItemPreOrderEntry() {
        }
    }
}