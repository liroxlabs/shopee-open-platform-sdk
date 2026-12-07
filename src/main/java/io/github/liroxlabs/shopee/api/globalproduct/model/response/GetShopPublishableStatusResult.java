package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.get_shop_publishable_status}: the
 * publishable status of the shops for a global item.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopPublishableStatusResult {

    /** Detail of publishable shops. */
    private List<ShopPublishableStatusEntry> shopPublishableStatusList;

    /** Whether there is a next page. */
    private Boolean hasNextPage;

    /** Offset for the next page. */
    private Integer nextOffset;

    /** One shop publishable status. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShopPublishableStatusEntry {

        /** Id of shop. */
        private Integer shopId;

        /** Region of shop. */
        private String region;

        /** Whether the shop is publishable. */
        private Boolean shopPublishableStatus;

        /** Unpublishable reason (empty when publishable). */
        private String unpublishableReason;

        public ShopPublishableStatusEntry() {
        }
    }
}