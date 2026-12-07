package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.delete_special_operating_hour}
 * ({@code POST /api/v2/logistics/delete_special_operating_hour}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteSpecialOperatingHourRequest {

    /**
     * Name of the special operating hour (from get_operating_hours).
     */
    private String name;

    private DeleteSpecialOperatingHourRequest(Builder b) {
        this.name = b.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when the name is missing
     */
    public void validate() {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("name is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String name;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public DeleteSpecialOperatingHourRequest build() {
            DeleteSpecialOperatingHourRequest request = new DeleteSpecialOperatingHourRequest(this);
            request.validate();
            return request;
        }
    }
}