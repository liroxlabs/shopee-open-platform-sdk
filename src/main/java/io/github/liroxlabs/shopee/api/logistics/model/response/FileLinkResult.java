package io.github.liroxlabs.shopee.api.logistics.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Flat (no envelope) result of the {@code _filelink} logistics endpoints
 * (download_to_label_filelink /
 * download_shipping_document_job_filelink).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class FileLinkResult {

    /** The download link (valid for 30 minutes). */
    private String fileLink;
}