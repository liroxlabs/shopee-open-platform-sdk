package io.github.liroxlabs.shopee.api.addondeal.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result shared by {@code v2.add_on_deal.add_add_on_deal},
 * {@code delete_add_on_deal} and {@code end_add_on_deal}: the add on deal id.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AddOnDealIdResult {

    /** Shopee's unique identifier for the add on deal activity. */
    private Long addOnDealId;
}