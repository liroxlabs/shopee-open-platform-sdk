package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_ssp_detail}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSspDetailResult {

    private SspInfoEntry sspInfo;
}