package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One entry of the {@code licenses} list of {@code v2.product.register_brand}
 * (brand registration certificates, for blacklisted brands).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BrandLicenseEntry {

    /** Required: certificate image name (length &lt; 254). */
    private String fileName;

    /** Required: certificate image id / hash (length &lt;= 498). */
    private String fileHash;

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (fileName == null || fileName.isEmpty()) {
            throw new IllegalArgumentException("fileName is required");
        }
        if (fileHash == null || fileHash.isEmpty()) {
            throw new IllegalArgumentException("fileHash is required");
        }
    }
}