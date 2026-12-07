package io.github.liroxlabs.shopee.api.sbs.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.sbs.get_bound_whs_info}: the warehouses bound to
 * the shop.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetBoundWhsInfoResult {

    /** The bound warehouses per shop. */
    private List<ShopWhsEntry> list;

    public GetBoundWhsInfoResult() {
    }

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