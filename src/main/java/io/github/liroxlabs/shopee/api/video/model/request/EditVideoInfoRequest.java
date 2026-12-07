package io.github.liroxlabs.shopee.api.video.model.request;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.video.edit_video_info}: edits the info of uploaded
 * videos (drafts), up to 5 per call.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditVideoInfoRequest {

    /** Maximum videos per call. */
    public static final int MAX_VIDEOS = 5;

    /** Maximum linked products per video. */
    public static final int MAX_ITEMS_PER_VIDEO = 6;

    /** The video infos to edit (up to 5). Required. */
    private List<VideoInfoEntry> videoUploadList;

    /**
     * Whether the video contains AI-generated or AI-assisted content
     * (visuals, voice, avatars, or scripts). Required.
     */
    private Boolean aigcLabel;

    private EditVideoInfoRequest(Builder b) {
        this.videoUploadList = b.videoUploadList;
        this.aigcLabel = b.aigcLabel;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Payload for the POST request. */
    public Map<String, Object> toPayload() {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("video_upload_list", videoUploadList);
        m.put("aigc_label", aigcLabel);
        return m;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (videoUploadList == null || videoUploadList.isEmpty()) {
            throw new IllegalArgumentException("videoUploadList must contain at least one entry");
        }
        if (videoUploadList.size() > MAX_VIDEOS) {
            throw new IllegalArgumentException("videoUploadList supports at most "
                    + MAX_VIDEOS + " entries: " + videoUploadList.size());
        }
        for (VideoInfoEntry entry : videoUploadList) {
            if (entry == null) {
                throw new IllegalArgumentException(
                        "videoUploadList must not contain null entries");
            }
            entry.validate();
        }
        if (aigcLabel == null) {
            throw new IllegalArgumentException("aigcLabel is required");
        }
    }

    /** Fluent builder; {@link #build()} runs {@link #validate()}. */
    public static final class Builder {

        private List<VideoInfoEntry> videoUploadList;
        private Boolean aigcLabel;

        public Builder videoUploadList(List<VideoInfoEntry> videoUploadList) {
            this.videoUploadList = videoUploadList;
            return this;
        }

        public Builder aigcLabel(Boolean aigcLabel) {
            this.aigcLabel = aigcLabel;
            return this;
        }

        public EditVideoInfoRequest build() {
            EditVideoInfoRequest request = new EditVideoInfoRequest(this);
            request.validate();
            return request;
        }
    }

    /**
     * One video entry of the {@code video_upload_list}.
     */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class VideoInfoEntry {

        /** The ID of the uploaded video. Required. */
        private String videoUploadId;

        /** The caption of the Shopee Video. Required. */
        private String caption;

        /** The selected cover image url (from v2.video.get_cover_list). Required. */
        private String coverImageUrl;

        /** The products linked with the video (up to 6). Required. */
        private List<ItemInfoEntry> itemInfo;

        /** Whether the video allows stitch and duet. Required. */
        private AllowInfoEntry allowInfo;

        /** The scheduled posting info. Required. */
        private ScheduledInfoEntry scheduledInfo;

        public VideoInfoEntry() {
        }

        public VideoInfoEntry(String videoUploadId, String caption, String coverImageUrl,
                              List<ItemInfoEntry> itemInfo, AllowInfoEntry allowInfo,
                              ScheduledInfoEntry scheduledInfo) {
            this.videoUploadId = videoUploadId;
            this.caption = caption;
            this.coverImageUrl = coverImageUrl;
            this.itemInfo = itemInfo;
            this.allowInfo = allowInfo;
            this.scheduledInfo = scheduledInfo;
        }

        public void validate() {
            if (videoUploadId == null || videoUploadId.isEmpty()) {
                throw new IllegalArgumentException("videoUploadList[].videoUploadId is required");
            }
            if (caption == null || caption.isEmpty()) {
                throw new IllegalArgumentException("videoUploadList[].caption is required");
            }
            if (coverImageUrl == null || coverImageUrl.isEmpty()) {
                throw new IllegalArgumentException(
                        "videoUploadList[].coverImageUrl is required");
            }
            if (itemInfo == null || itemInfo.isEmpty()) {
                throw new IllegalArgumentException("videoUploadList[].itemInfo must contain at least one entry");
            }
            if (itemInfo.size() > MAX_ITEMS_PER_VIDEO) {
                throw new IllegalArgumentException("videoUploadList[].itemInfo supports at most "
                        + MAX_ITEMS_PER_VIDEO + " entries: " + itemInfo.size());
            }
            for (ItemInfoEntry item : itemInfo) {
                if (item == null) {
                    throw new IllegalArgumentException(
                            "videoUploadList[].itemInfo must not contain null entries");
                }
                item.validate();
            }
            if (allowInfo == null) {
                throw new IllegalArgumentException("videoUploadList[].allowInfo is required");
            }
            allowInfo.validate();
            if (scheduledInfo == null) {
                throw new IllegalArgumentException("videoUploadList[].scheduledInfo is required");
            }
            scheduledInfo.validate();
        }
    }

    /**
     * One linked product of {@code item_info}.
     */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ItemInfoEntry {

        /** Shopee's unique identifier for an item. Required. */
        private Long itemId;

        /** The product display name in the Shopee Video. Required. */
        private String customItemName;

        public ItemInfoEntry() {
        }

        public ItemInfoEntry(Long itemId, String customItemName) {
            this.itemId = itemId;
            this.customItemName = customItemName;
        }

        public void validate() {
            if (itemId == null) {
                throw new IllegalArgumentException("videoUploadList[].itemInfo[].itemId is required");
            }
            if (customItemName == null || customItemName.isEmpty()) {
                throw new IllegalArgumentException(
                        "videoUploadList[].itemInfo[].customItemName is required");
            }
        }
    }

    /**
     * Whether the video allows stitch and duet.
     */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class AllowInfoEntry {

        /** Whether the video allows duet. Required. */
        private Boolean allowDuet;

        /** Whether the video allows stitch. Required. */
        private Boolean allowStitch;

        public AllowInfoEntry() {
        }

        public AllowInfoEntry(Boolean allowDuet, Boolean allowStitch) {
            this.allowDuet = allowDuet;
            this.allowStitch = allowStitch;
        }

        public void validate() {
            if (allowDuet == null) {
                throw new IllegalArgumentException("videoUploadList[].allowInfo.allowDuet is required");
            }
            if (allowStitch == null) {
                throw new IllegalArgumentException(
                        "videoUploadList[].allowInfo.allowStitch is required");
            }
        }
    }

    /**
     * The scheduled posting info: when {@code scheduledPost} is true,
     * {@code scheduledPostTime} must not be empty, and vice versa.
     */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ScheduledInfoEntry {

        /** Whether to post the video at a scheduled time. Required. */
        private Boolean scheduledPost;

        /**
         * The scheduled post time (millisecond timestamp); required when
         * {@code scheduledPost} is true.
         */
        private Long scheduledPostTime;

        public ScheduledInfoEntry() {
        }

        public ScheduledInfoEntry(Boolean scheduledPost, Long scheduledPostTime) {
            this.scheduledPost = scheduledPost;
            this.scheduledPostTime = scheduledPostTime;
        }

        public void validate() {
            if (scheduledPost == null) {
                throw new IllegalArgumentException(
                        "videoUploadList[].scheduledInfo.scheduledPost is required");
            }
            if (scheduledPost && scheduledPostTime == null) {
                throw new IllegalArgumentException(
                        "videoUploadList[].scheduledInfo.scheduledPostTime is required "
                                + "when scheduledPost is true");
            }
            if (!scheduledPost && scheduledPostTime != null) {
                throw new IllegalArgumentException(
                        "videoUploadList[].scheduledInfo.scheduledPostTime must be empty "
                                + "when scheduledPost is false");
            }
        }
    }
}