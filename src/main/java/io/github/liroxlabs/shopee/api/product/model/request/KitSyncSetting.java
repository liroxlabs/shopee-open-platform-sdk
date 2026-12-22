package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.*;

/**
 * The {@code sync_setting} object of add_kit_item / update_kit_item.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KitSyncSetting {

    /** Auto sync the pre_order setting from the main component or not. */
    private Boolean autoSyncDts;
}