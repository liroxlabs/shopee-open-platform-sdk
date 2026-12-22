package io.github.liroxlabs.shopee.api.globalproduct.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.global_product.delete_global_model}: the deleted
 * model id and the shops whose related models failed to delete.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteGlobalModelResult {

    /** Global model id. */
    private Long globalModelId;

    /** Failed shop/model entries. */
    private List<FailureEntry> failures;

    /** One failed shop/model. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class FailureEntry {

        /** Failed shop id. */
        private Integer shopId;

        /** Failed item id. */
        private Integer itemId;

        /** Failed model id. */
        private Integer modelId;

        public FailureEntry() {
        }
    }
}