package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * Request of {@code v2.product.generate_kit_image}
 * ({@code POST /api/v2/product/generate_kit_image}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GenerateKitImageRequest {

    /** Components of the kit model; up to 9. */
    private List<KitImageComponentEntry> componentList;

    private GenerateKitImageRequest(List<KitImageComponentEntry> componentList) {
        this.componentList = componentList == null
                ? null : new ArrayList<KitImageComponentEntry>(componentList);
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (componentList == null || componentList.isEmpty()) {
            throw new IllegalArgumentException("componentList is required");
        }
        if (componentList.size() > 9) {
            throw new IllegalArgumentException("componentList must contain at most 9 components");
        }
        for (KitImageComponentEntry component : componentList) {
            if (component == null) {
                throw new IllegalArgumentException(
                        "componentList must not contain null entries");
            }
            component.validate();
        }
    }
}