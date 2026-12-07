package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.global_product.set_sync_field}: set which fields
 * sync from the global item to published shops (1..50 per call).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetSyncFieldRequest {

    /** Maximum number of shop entries per call. */
    public static final int MAX_SHOPS = 50;

    /** Shop sync settings (required, 1..50). */
    private List<ShopSyncEntry> shopSyncList;

    private SetSyncFieldRequest(Builder b) {
        this.shopSyncList = b.shopSyncList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("shop_sync_list", shopSyncList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopSyncList == null || shopSyncList.isEmpty()) {
            throw new IllegalArgumentException(
                    "shopSyncList is required (1.." + MAX_SHOPS + ")");
        }
        if (shopSyncList.size() > MAX_SHOPS) {
            throw new IllegalArgumentException(
                    "shopSyncList accepts at most " + MAX_SHOPS + " entries");
        }
        for (ShopSyncEntry e : shopSyncList) {
            if (e == null || e.getShopId() == null
                    || e.getShopRegion() == null
                    || e.getShopRegion().trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "each shopSyncList entry needs shopId and "
                                + "shopRegion");
            }
        }
    }

    /** One shop sync setting. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShopSyncEntry {

        /** Id of shop. */
        private Integer shopId;

        /** Region of shop: TW TH MY BR IN SG VN. */
        private String shopRegion;

        /** Sync name and description. */
        private Boolean nameAndDescription;

        /** Sync media information. */
        private Boolean mediaInformation;

        /** Sync tier variation name and option. */
        private Boolean tierVariationNameAndOption;

        /** Sync price. */
        private Boolean price;

        /** Sync days to ship info. */
        private Boolean daysToShip;

        public ShopSyncEntry() {
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<ShopSyncEntry> shopSyncList;

        public Builder shopSyncList(List<ShopSyncEntry> shopSyncList) {
            this.shopSyncList = shopSyncList;
            return this;
        }

        public SetSyncFieldRequest build() {
            SetSyncFieldRequest request = new SetSyncFieldRequest(this);
            request.validate();
            return request;
        }
    }
}