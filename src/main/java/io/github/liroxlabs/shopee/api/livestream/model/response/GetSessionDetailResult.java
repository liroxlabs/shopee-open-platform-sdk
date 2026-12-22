package io.github.liroxlabs.shopee.api.livestream.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.livestream.get_session_detail}: the full detail
 * of one livestream session.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetSessionDetailResult {

    /** The identifier of the livestream session. */
    private Long sessionId;

    /** Title of the session. */
    private String title;

    /** Description of the session. */
    private String description;

    /** Cover image url of the session. */
    private String coverImageUrl;

    /**
     * The status of the session: 0 - Initial, 1 - Ongoing, 2 - Ended.
     */
    private Integer status;

    /** The share url of the session. */
    private String shareUrl;

    /** Whether the session is a test session. */
    private Boolean isTest;

    /** Creation time of the session (unix seconds). */
    private Long createTime;

    /** Last update time of the session (unix seconds). */
    private Long updateTime;

    /** Actual start time of the session (unix seconds). */
    private Long startTime;

    /** Actual end time of the session (unix seconds). */
    private Long endTime;

    /** The stream push/play urls of the session. */
    private StreamUrlListEntry streamUrlList;

    /** The stream urls block of a session. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class StreamUrlListEntry {

        /** The RTMP push url. */
        private String pushUrl;

        /** The push key (secret) of the stream. */
        private String pushKey;

        /** The play url of the stream. */
        private String playUrl;

        /** The identifier of the stream domain. */
        private Long domainId;

        public StreamUrlListEntry() {
        }
    }
}