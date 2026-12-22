package io.github.liroxlabs.shopee.api.shop.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop.update_profile}
 * ({@code POST /api/v2/shop/update_profile}).
 */
@Builder(builderClassName = "Builder")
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

    private UpdateProfileRequest(String shopName, String shopLogo, String description) {
        this.shopName = shopName;
        this.shopLogo = shopLogo;
        this.description = description;
        validate();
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
}