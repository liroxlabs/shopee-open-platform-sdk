package io.github.liroxlabs.shopee.api.ams.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of
 * {@code v2.ams.get_auto_add_new_product_toggle_status}: the current state
 * of the auto add new product feature of open campaigns.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class AutoAddNewProductToggleStatusResult {

    /** Whether the auto add new product feature is open. */
    private Boolean isOpen;

    /**
     * Commission rate applied to auto-added products; 1.11 means 1.11%,
     * two decimal places supported.
     */
    private Float commissionRate;
}