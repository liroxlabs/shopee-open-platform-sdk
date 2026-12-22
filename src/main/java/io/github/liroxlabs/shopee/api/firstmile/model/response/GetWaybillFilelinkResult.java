package io.github.liroxlabs.shopee.api.firstmile.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.first_mile.get_waybill_filelink}: the download link
 * of the waybill file (flat payload - the whole envelope root is the data;
 * the link is valid for 30 minutes).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetWaybillFilelinkResult {

    /** The file link of the waybill. */
    private String fileLink;

    public GetWaybillFilelinkResult(String fileLink) {
        this.fileLink = fileLink;
    }
}