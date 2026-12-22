package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.delete_special_operating_hour}
 * ({@code POST /api/v2/logistics/delete_special_operating_hour}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DeleteSpecialOperatingHourRequest {

    /**
     * Name of the special operating hour (from get_operating_hours).
     */
    private String name;

    private DeleteSpecialOperatingHourRequest(String name) {
        this.name = name;
        validate();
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
}