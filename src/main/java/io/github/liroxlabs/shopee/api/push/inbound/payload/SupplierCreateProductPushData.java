package io.github.liroxlabs.shopee.api.push.inbound.payload;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Inbound push payload for {@code supplier_create_product_push}
 * (mechanism code {@code 18}, Consignment Service Push).
 *
 * <p>Documented at <a href="https://open.shopee.com/push-mechanism/22">push-mechanism/22</a>.
 * Notifies that a supplier created a consignment product. The doc sample is
 * truncated in the source documentation; fields follow the Push Parameters
 * table (test fixtures are synthetic).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SupplierCreateProductPushData {

    public SupplierCreateProductPushData() {
    }

    /** Supplier product id. */
    private String supplierProductId;

    /** Supplier product model ids created together. */
    private List<String> supplierProductModelIdList;

    /** Creation time in epoch seconds. */
    private Long createTime;
}