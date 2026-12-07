package io.github.liroxlabs.shopee.api.returns.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.returns.convert_image}
 * ({@code POST /api/v2/returns/convert_image}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ConvertImageResult {

    /**
     * The link of the image on the image server (usable with
     * upload_proof).
     */
    private String url;

    /** The image thumbnail. */
    private String thumbnail;
}