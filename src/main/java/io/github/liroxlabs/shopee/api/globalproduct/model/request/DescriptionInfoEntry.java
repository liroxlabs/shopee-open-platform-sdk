package io.github.liroxlabs.shopee.api.globalproduct.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * New description block ({@code description_info} parameter) shared by
 * {@code add_global_item}, {@code update_global_item} and
 * {@code create_publish_task}. Only whitelist sellers can use it; pair it
 * with {@code description_type=extended}.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DescriptionInfoEntry {

    /** Extended description content. */
    private ExtendedDescriptionEntry extendedDescription;

    public DescriptionInfoEntry(ExtendedDescriptionEntry extendedDescription) {
        this.extendedDescription = extendedDescription;
    }

    /** Extended description container. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ExtendedDescriptionEntry {

        /** Fields of the extended description. */
        private java.util.List<DescriptionFieldEntry> fieldList;

        public ExtendedDescriptionEntry() {
        }

        public ExtendedDescriptionEntry(
                java.util.List<DescriptionFieldEntry> fieldList) {
            this.fieldList = fieldList;
        }
    }

    /** One field (text or image) of the extended description. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DescriptionFieldEntry {

        /** Field type: "text" or "image". */
        private String fieldType;

        /** Text content (field_type=text). */
        private String text;

        /** Image info (field_type=image). */
        private ImageIdEntry imageInfo;

        public DescriptionFieldEntry() {
        }
    }

    /** Image reference of an extended description field. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ImageIdEntry {

        /** Image id. */
        private String imageId;

        public ImageIdEntry() {
        }

        public ImageIdEntry(String imageId) {
            this.imageId = imageId;
        }
    }
}