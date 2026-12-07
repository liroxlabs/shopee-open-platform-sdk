package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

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