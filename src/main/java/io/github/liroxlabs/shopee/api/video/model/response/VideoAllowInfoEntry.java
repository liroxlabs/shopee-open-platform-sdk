package io.github.liroxlabs.shopee.api.video.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * A shared entry of the Shopee Video responses: whether the video allows
 * stitch and duet.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class VideoAllowInfoEntry {

    /** Whether the video allows stitch. */
    private Boolean allowStitch;

    /** Whether the video allows duet. */
    private Boolean allowDuet;

    public VideoAllowInfoEntry(Boolean allowStitch, Boolean allowDuet) {
        this.allowStitch = allowStitch;
        this.allowDuet = allowDuet;
    }
}