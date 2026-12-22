package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Package dimension block ({@code dimension} parameter) shared by
 * {@code add_global_item}, {@code update_global_item},
 * {@code add_global_model}, {@code update_global_model} and
 * {@code init_tier_variation}. Units are centimetres.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DimensionEntry {

    /** Length of package in CM. */
    private Long packageLength;

    /** Width of package in CM. */
    private Long packageWidth;

    /** Height of package in CM. */
    private Long packageHeight;

    public DimensionEntry(Long packageLength, Long packageWidth, Long packageHeight) {
        this.packageLength = packageLength;
        this.packageWidth = packageWidth;
        this.packageHeight = packageHeight;
    }
}