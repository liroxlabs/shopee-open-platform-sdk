package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.*;

/**
 * One component of {@link GenerateKitImageRequest}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KitImageComponentEntry {

    /** Id of the item composing this kit model. */
    private Long componentItemId;

    /** Id of the model composing this kit model. */
    private Long componentModelId;

    public void validate() {
        if (componentItemId == null) {
            throw new IllegalArgumentException("componentItemId is required");
        }
        if (componentModelId == null) {
            throw new IllegalArgumentException("componentModelId is required");
        }
    }
}