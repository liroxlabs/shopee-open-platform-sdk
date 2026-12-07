package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.download_to_label_filelink}
 * ({@code POST /api/v2/logistics/download_to_label_filelink}): get the
 * download link of the TO label file instead of the binary itself.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DownloadToLabelFilelinkRequest {

    private static final int MAX_QUANTITY = 100;

    /** Sorting group of the TO: 1 = North, 2 = South. */
    private Integer sortingGroup;

    /** The TO quantity, up to 100 per request (default 1). */
    private Integer quantity = 1;

    private DownloadToLabelFilelinkRequest(Builder b) {
        this.sortingGroup = b.sortingGroup;
        this.quantity = b.quantity;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Integer sortingGroup;
        private Integer quantity = 1;

        public Builder sortingGroup(Integer sortingGroup) {
            this.sortingGroup = sortingGroup;
            return this;
        }

        public Builder quantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }

        public DownloadToLabelFilelinkRequest build() {
            DownloadToLabelFilelinkRequest request = new DownloadToLabelFilelinkRequest(this);
            request.validate();
            return request;
        }
    }
}