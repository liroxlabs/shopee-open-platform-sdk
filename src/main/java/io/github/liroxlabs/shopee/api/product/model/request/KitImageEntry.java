package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.*;

import java.util.List;

/**
 * Image list of a kit item (1:1 images or 3:4 long images).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KitImageEntry {

    /** Image ids. */
    private List<String> imageIdList;
}