package io.github.liroxlabs.shopee.api.livestream.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * Request of {@code v2.livestream.update_session}: updates the settings
 * of a livestream session.
 */
@Builder(builderClassName = "Builder")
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

    private UpdateSessionRequest(
            Long sessionId,
            String title,
            String description,
            String coverImageUrl,
            Boolean isTest) {
        this.sessionId = sessionId;
        this.title = title;
        this.description = description;
        this.coverImageUrl = coverImageUrl;
        this.isTest = isTest;
        validate();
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
}