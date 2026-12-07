package io.github.liroxlabs.shopee.api.shop.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop.update_profile}
 * ({@code POST /api/v2/shop/update_profile}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateProfileRequest {

    /** The new shop name. */
    private String shopName;

    /**
     * The new shop logo url. Recommend to use the image returned by the
     * image upload endpoint.
     */
    private String shopLogo;

    /** The new shop description. */
    private String description;

    private UpdateProfileRequest(Builder b) {
        this.shopName = b.shopName;
        this.shopLogo = b.shopLogo;
        this.description = b.description;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request (null fields omitted). */
    public Object toPayload() {
        return this;
    }

    /**
     * Validates the required fields.
     *
     * @throws IllegalArgumentException when a required field is missing
     */
    public void validate() {
        if (shopName == null || shopName.isEmpty()) {
            throw new IllegalArgumentException("shopName is required");
        }
        if (shopLogo == null || shopLogo.isEmpty()) {
            throw new IllegalArgumentException("shopLogo is required");
        }
        if (description == null) {
            throw new IllegalArgumentException("description is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String shopName;
        private String shopLogo;
        private String description;

        public Builder shopName(String shopName) {
            this.shopName = shopName;
            return this;
        }

        public Builder shopLogo(String shopLogo) {
            this.shopLogo = shopLogo;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public UpdateProfileRequest build() {
            UpdateProfileRequest request = new UpdateProfileRequest(this);
            request.validate();
            return request;
        }
    }
}