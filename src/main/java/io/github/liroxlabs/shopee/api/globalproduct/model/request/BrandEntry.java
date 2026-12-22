package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Brand block ({@code brand} parameter) shared by
 * {@code add_global_item} and {@code update_global_item}.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class BrandEntry {

    /** Id of brand. */
    private Long brandId;

    /** Original name of brand. */
    private String originalBrandName;

    public BrandEntry(Long brandId, String originalBrandName) {
        this.brandId = brandId;
        this.originalBrandName = originalBrandName;
    }
}