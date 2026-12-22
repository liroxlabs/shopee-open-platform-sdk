package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.global_product.get_publishable_shop}: the shops
 * a global item can be published to.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPublishableShopResult {

    /** Detail of publishable shops. */
    private List<PublishableShopEntry> publishableShop;

    /** One publishable shop. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PublishableShopEntry {

        /** Id of publishable shop. */
        private Integer shopId;

        /** Region of published shop. */
        private String shopRegion;

        public PublishableShopEntry() {
        }
    }
}