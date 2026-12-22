package io.github.liroxlabs.shopee.api.returns.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Request of {@code v2.returns.upload_proof}
 * ({@code POST /api/v2/returns/upload_proof}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UploadProofRequest {

    /** The serial number of the return. */
    private String returnSn;

    /** The proof photos (prefer the URLs returned by convert_image). */
    private List<PhotoEntry> photo;

    /** The text description of the dispute proof. */
    private String description;

    private UploadProofRequest(String returnSn, List<PhotoEntry> photo, String description) {
        this.returnSn = returnSn;
        this.photo = photo;
        this.description = description;
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    /**
     * @throws IllegalArgumentException when required fields are missing
     */
    public void validate() {
        if (returnSn == null || returnSn.isEmpty()) {
            throw new IllegalArgumentException("returnSn is required");
        }
        if (photo == null || photo.isEmpty()) {
            throw new IllegalArgumentException("photo is required");
        }
        if (description == null) {
            throw new IllegalArgumentException("description is required");
        }
    }

    /** One proof photo. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class PhotoEntry {

        /** The proof image link (output of convert_image). */
        private String url;

        /** The proof image thumbnail. */
        private String thumbnail;

        public PhotoEntry() {
        }

        public PhotoEntry(String url, String thumbnail) {
            this.url = url;
            this.thumbnail = thumbnail;
        }
    }
}