package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.global_product.get_published_list}: the shops a
 * global item has been published to.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetPublishedListResult {

    /** Detail of published items. */
    private List<PublishedItemEntry> publishedItem;

    /** One published item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PublishedItemEntry {

        /** Shop id corresponding to the published item. */
        private Integer shopId;

        /** Region of shop. */
        private String shopRegion;

        /** Id of published item. */
        private Integer itemId;

        /**
         * Status of published item: 0 = DELETED, 1 = NORMAL, 2 = BANNED,
         * 3 = REVIEWING, ...
         */
        private Integer itemStatus;

        public PublishedItemEntry() {
        }
    }
}