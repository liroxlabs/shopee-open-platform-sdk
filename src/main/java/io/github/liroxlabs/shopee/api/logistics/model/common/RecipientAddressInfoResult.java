package io.github.liroxlabs.shopee.api.logistics.model.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*
 * Shared entity of the logistics module.

 * <p>Extracted from identical nested definitions: GetBookingShippingDocumentDataInfoResult, GetShippingDocumentDataInfoResult.
 * The original nested classes were removed so that request and response
 * models share this single type.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RecipientAddressInfoResult {

    /** Key of the recipient address info block. */
    private String key;

    /** Image of the recipient address info block. */
    private String image;

}
