package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result of {@code v2.global_product.delete_global_item}: when the
 * delete failed, the related shop items that were not deleted.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteGlobalItemResult {

    /** Related items that failed to delete. */
    private List<FailedItemEntry> failureDeleteItem;

    /** One related item that failed to delete. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FailedItemEntry {

        /** Id of the shop of the failed item. */
        private Integer shopId;

        /** Id of the related item failed to delete. */
        private Integer itemId;

        public FailedItemEntry() {
        }

        public FailedItemEntry(Integer shopId, Integer itemId) {
            this.shopId = shopId;
            this.itemId = itemId;
        }
    }
}