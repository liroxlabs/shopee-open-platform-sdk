package io.github.liroxlabs.shopee.api.shopflashsale.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.shop_flash_sale.create_shop_flash_sale}
 * ({@code POST /api/v2/shop_flash_sale/create_shop_flash_sale}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CreateShopFlashSaleRequest {

    /** The timeslot (from {@code get_time_slot_id}) whose start_time is in the future. */
    private Long timeslotId;

    private CreateShopFlashSaleRequest(Builder b) {
        this.timeslotId = b.timeslotId;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("timeslot_id", timeslotId);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (timeslotId == null || timeslotId <= 0L) {
            throw new IllegalArgumentException("timeslotId is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long timeslotId;

        public Builder timeslotId(Long timeslotId) {
            this.timeslotId = timeslotId;
            return this;
        }

        public CreateShopFlashSaleRequest build() {
            CreateShopFlashSaleRequest request = new CreateShopFlashSaleRequest(this);
            request.validate();
            return request;
        }
    }
}