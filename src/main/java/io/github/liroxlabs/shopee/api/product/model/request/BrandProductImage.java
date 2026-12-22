package io.github.liroxlabs.shopee.api.product.model.request;

import lombok.*;

import java.util.List;

/**
 * The {@code product_image} object of {@code v2.product.register_brand}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BrandProductImage {

    /** Image ids (0-10, each length &lt;= 498). */
    private List<String> imageIdList;
}