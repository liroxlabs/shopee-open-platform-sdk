package io.github.liroxlabs.shopee.api.returns.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.returns.upload_proof}
 * ({@code POST /api/v2/returns/upload_proof}).
 */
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

    private UploadProofRequest(Builder b) {
        this.returnSn = b.returnSn;
        this.photo = b.photo;
        this.description = b.description;
    }

    public static Builder builder() {
        return new Builder();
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

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private String returnSn;
        private List<PhotoEntry> photo;
        private String description;

        public Builder returnSn(String returnSn) {
            this.returnSn = returnSn;
            return this;
        }

        public Builder photo(List<PhotoEntry> photo) {
            this.photo = photo;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public UploadProofRequest build() {
            UploadProofRequest request = new UploadProofRequest(this);
            request.validate();
            return request;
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