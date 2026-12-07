package io.github.liroxlabs.shopee.api.logistics.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.logistics.set_pause_status}
 * ({@code POST /api/v2/logistics/set_pause_status}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SetPauseStatusRequest {

    /**
     * The target pause status: true = trigger pause (all relevant
     * channels paused), false = resume.
     */
    private Boolean isPaused;

    private SetPauseStatusRequest(Builder b) {
        this.isPaused = b.isPaused;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when the pause flag is missing
     */
    public void validate() {
        if (isPaused == null) {
            throw new IllegalArgumentException("isPaused is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Boolean isPaused;

        public Builder isPaused(Boolean isPaused) {
            this.isPaused = isPaused;
            return this;
        }

        public SetPauseStatusRequest build() {
            SetPauseStatusRequest request = new SetPauseStatusRequest(this);
            request.validate();
            return request;
        }
    }
}