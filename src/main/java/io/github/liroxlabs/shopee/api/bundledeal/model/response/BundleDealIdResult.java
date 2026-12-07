package io.github.liroxlabs.shopee.api.bundledeal.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Result shared by {@code v2.bundle_deal.add_bundle_deal},
 * {@code end_bundle_deal} and {@code delete_bundle_deal}:
 * the bundle deal id.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BundleDealIdResult {

    /** Shopee's unique identifier for the bundle deal activity. */
    private Long bundleDealId;
}