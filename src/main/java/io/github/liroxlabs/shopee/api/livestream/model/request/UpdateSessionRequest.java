package io.github.liroxlabs.shopee.api.livestream.model.request;

import java.util.HashMap;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.livestream.update_session}: updates the settings
 * of a livestream session.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UpdateSessionRequest {

    /** Maximum title length. */
    public static final int MAX_TITLE_LENGTH = 200;

    /** Maximum description length. */
    public static final int MAX_DESCRIPTION_LENGTH = 200;

    /** The identifier of the livestream session. Required. */
    private Long sessionId;

    /** Title of the session (max 200 characters). Required. */
    private String title;

    /** Description of the session (max 200 characters). */
    private String description;

    /** Cover image url of the session. Required. */
    private String coverImageUrl;

    /** Whether the session is a test session. Required. */
    private Boolean isTest;

    private UpdateSessionRequest(Builder b) {
        this.sessionId = b.sessionId;
        this.title = b.title;
        this.description = b.description;
        this.coverImageUrl = b.coverImageUrl;
        this.isTest = b.isTest;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("session_id", sessionId);
        m.put("title", title);
        if (description != null) {
            m.put("description", description);
        }
        m.put("cover_image_url", coverImageUrl);
        m.put("is_test", isTest);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (sessionId == null) {
            throw new IllegalArgumentException("sessionId is required");
        }
        if (title == null || title.isEmpty() || title.length() > MAX_TITLE_LENGTH) {
            throw new IllegalArgumentException("title is required (max "
                    + MAX_TITLE_LENGTH + " characters): "
                    + (title == null ? null : title.length()));
        }
        if (description != null && description.length() > MAX_DESCRIPTION_LENGTH) {
            throw new IllegalArgumentException("description must be at most "
                    + MAX_DESCRIPTION_LENGTH + " characters: "
                    + description.length());
        }
        if (coverImageUrl == null || coverImageUrl.isEmpty()) {
            throw new IllegalArgumentException("coverImageUrl is required");
        }
        if (isTest == null) {
            throw new IllegalArgumentException("isTest is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private Long sessionId;
        private String title;
        private String description;
        private String coverImageUrl;
        private Boolean isTest;

        public Builder sessionId(Long sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder coverImageUrl(String coverImageUrl) {
            this.coverImageUrl = coverImageUrl;
            return this;
        }

        public Builder isTest(Boolean isTest) {
            this.isTest = isTest;
            return this;
        }

        public UpdateSessionRequest build() {
            UpdateSessionRequest request = new UpdateSessionRequest(this);
            request.validate();
            return request;
        }
    }
}