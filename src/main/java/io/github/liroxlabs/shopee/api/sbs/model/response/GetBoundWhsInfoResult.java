package io.github.liroxlabs.shopee.api.sbs.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.sbs.get_bound_whs_info}: the warehouses bound to
 * the shop.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBoundWhsInfoResult {

    /** The bound warehouses per shop. */
    private List<ShopWhsEntry> list;

    /** One shop with its bound warehouses. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class ShopWhsEntry {

        /** The shop id. */
        private Long shopId;

        /** The warehouses bound with the shop. */
        private List<BoundWhsEntry> boundWhs;

        public ShopWhsEntry() {
        }
    }

    /** One warehouse region with its bound warehouse ids. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class BoundWhsEntry {

        /** The warehouse region bound with the shop. */
        private String whsRegion;

        /** The warehouse ids bound with the shop. */
        private String whsIds;

        public BoundWhsEntry() {
        }
    }
}