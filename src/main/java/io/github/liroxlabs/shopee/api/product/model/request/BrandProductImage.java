package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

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