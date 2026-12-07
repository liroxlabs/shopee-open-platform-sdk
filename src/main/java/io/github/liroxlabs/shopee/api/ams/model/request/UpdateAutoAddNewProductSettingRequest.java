package io.github.liroxlabs.shopee.api.ams.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.ams.update_auto_add_new_product_setting}: toggle the
 * auto-add-new-product feature of open campaigns.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateAutoAddNewProductSettingRequest {

    /** Whether the auto add new product feature is open. */
    private Boolean open;

    /**
     * Commission rate, in percent; 1.1 means 1.1%, two decimal places
     * supported.
     */
    private Float commissionRate;

    private UpdateAutoAddNewProductSettingRequest(Builder b) {
        this.open = b.open;
        this.commissionRate = b.commissionRate;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("open", open);
        m.put("commission_rate", commissionRate);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (open == null) {
            throw new IllegalArgumentException("open is required");
        }
        if (commissionRate == null || commissionRate <= 0f) {
            throw new IllegalArgumentException("commissionRate is required and must be positive");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Boolean open;
        private Float commissionRate;

        public Builder open(Boolean open) {
            this.open = open;
            return this;
        }

        public Builder commissionRate(Float commissionRate) {
            this.commissionRate = commissionRate;
            return this;
        }

        public UpdateAutoAddNewProductSettingRequest build() {
            UpdateAutoAddNewProductSettingRequest request =
                    new UpdateAutoAddNewProductSettingRequest(this);
            request.validate();
            return request;
        }
    }
}