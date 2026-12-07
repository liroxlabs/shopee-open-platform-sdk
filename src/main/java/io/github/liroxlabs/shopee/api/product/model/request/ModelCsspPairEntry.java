package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * One model/CSSP pair of {@code v2.product.link_item_to_ssp} and
 * {@code v2.product.unlink_item_from_ssp}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModelCsspPairEntry {

    private Long modelId;

    private Long csspId;

    /** Optional: id of the parent SSP. */
    private Long sspId;

    public void validate() {
        if (modelId == null) {
            throw new IllegalArgumentException("modelId is required");
        }
        if (csspId == null) {
            throw new IllegalArgumentException("csspId is required");
        }
    }
}