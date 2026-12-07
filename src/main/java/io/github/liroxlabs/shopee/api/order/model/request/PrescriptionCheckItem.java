package io.github.liroxlabs.shopee.api.order.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One item entry of the {@code items} list of
 * {@code v2.order.handle_prescription_check}: an invalid item that makes the
 * prescription get rejected.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionCheckItem {

    /** Required: Shopee's unique identifier for an item. */
    private Long itemId;

    /** Required: Shopee's unique identifier for a model of an item. */
    private Long modelId;

    /**
     * Required: the identity of the product promotion. For items in one same
     * add-on deal promotion the group id should share the same id; for items
     * not in an add-on deal promotion it should be 0 (from
     * {@code v2.order.get_order_detail}).
     */
    private Long groupId;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (itemId == null) {
            throw new IllegalArgumentException("itemId is required");
        }
        if (modelId == null) {
            throw new IllegalArgumentException("modelId is required");
        }
        if (groupId == null) {
            throw new IllegalArgumentException("groupId is required (0 when not in an add-on deal)");
        }
    }
}