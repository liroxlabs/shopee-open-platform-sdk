package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.download_to_label}
 * ({@code POST /api/v2/logistics/download_to_label}), a binary waybill
 * download (TW TO labels).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DownloadToLabelRequest {

    private static final int MAX_QUANTITY = 100;

    /** Sorting group of the TO: 1 = North, 2 = South. */
    private Integer sortingGroup;

    /** The TO quantity, up to 100 per request (default 1). */
    @Builder.Default
    private Integer quantity = 1;

    private DownloadToLabelRequest(Integer sortingGroup, Integer quantity) {
        this.sortingGroup = sortingGroup;
        this.quantity = quantity;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (sortingGroup == null || (sortingGroup != 1 && sortingGroup != 2)) {
            throw new IllegalArgumentException("sortingGroup must be 1 (North) or 2 (South)");
        }
        if (quantity == null || quantity < 1 || quantity > MAX_QUANTITY) {
            throw new IllegalArgumentException("quantity must be 1-100");
        }
    }
}