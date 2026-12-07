package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Image block of a global item / publish task ({@code image} parameter
 * shared by {@code add_global_item}, {@code update_global_item} and
 * {@code create_publish_task}).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ImageInfoEntry {

    /** List of image ids (required). */
    private List<String> imageIdList;

    public ImageInfoEntry() {
    }

    public ImageInfoEntry(List<String> imageIdList) {
        this.imageIdList = imageIdList;
    }
}