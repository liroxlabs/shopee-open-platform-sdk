package io.github.liroxlabs.shopee.api.firstmile.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.first_mile.get_waybill_filelink}: gets the download
 * link of the waybill file of the given first-mile tracking numbers (link
 * valid 30 minutes, up to 50 tracking numbers per call).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetWaybillFilelinkRequest {

    /** Maximum tracking numbers per call. */
    public static final int MAX_ENTRIES = 50;

    /** The first-mile tracking numbers to print waybills for. Required. */
    private List<String> firstMileTrackingNumberList;

    private GetWaybillFilelinkRequest(Builder b) {
        this.firstMileTrackingNumberList = b.firstMileTrackingNumberList;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("first_mile_tracking_number_list", firstMileTrackingNumberList);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        FirstMileValidate.idList("firstMileTrackingNumberList",
                firstMileTrackingNumberList, MAX_ENTRIES);
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<String> firstMileTrackingNumberList;

        public Builder firstMileTrackingNumberList(List<String> firstMileTrackingNumberList) {
            this.firstMileTrackingNumberList = firstMileTrackingNumberList;
            return this;
        }

        public GetWaybillFilelinkRequest build() {
            GetWaybillFilelinkRequest request = new GetWaybillFilelinkRequest(this);
            request.validate();
            return request;
        }
    }
}