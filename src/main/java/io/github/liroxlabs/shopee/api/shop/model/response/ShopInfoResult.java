package io.github.liroxlabs.shopee.api.shop.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Result of {@code v2.shop.get_shop_info}.
 *
 * <p>Unlike most endpoints this endpoint carries its payload at the top
 * level of the envelope (no {@code response} wrapper).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ShopInfoResult {

    /** Name of the shop. */
    private String shopName;

    /** Shop's region (e.g. MY, SG). */
    private String region;

    /** Shop status: BANNED, FROZEN or NORMAL. */
    private String status;

    /** SIP affiliate shops (only for the SIP primary shop). */
    private List<SipAffiShopEntry> sipAffiShops;

    /** Whether the shop is a cross-border shop. */
    private Boolean isCb;

    /** Timestamp when the shop was authorized to the partner. */
    private Long authTime;

    /** Expiration of the shop authorization. */
    private Long expireTime;

    /** Whether the shop is an SIP primary/affiliate shop. */
    private Boolean isSip;

    /** Whether the merchant is upgraded to CBSC (CNSC/KRSC). */
    private Boolean isUpgradedCbsc;

    /**
     * Shopee's unique merchant id (null when the shop is not under any
     * merchant).
     */
    private Long merchantId;

    /** Fulfillment type of the shop. */
    private String shopFulfillmentFlag;

    /** Whether this is a Local Shop linked to a Cross Border Direct Shop. */
    private Boolean isMainShop;

    /** Whether this is a Cross Border Direct Shop. */
    private Boolean isDirectShop;

    /** Local shop id linked to a Cross Border Direct Shop. */
    private Long linkedMainShopId;

    /** Direct shops linked to a Local Shop. */
    private List<LinkedDirectShopEntry> linkedDirectShopList;

    /** Whether the shop is in the 1-AWB whitelist. */
    private Boolean isOneAwb;

    /** Whether the current shop is a Mart Shop. */
    private Boolean isMartShop;

    /** Whether the current shop is an Outlet Shop. */
    private Boolean isOutletShop;

    /** Mart shop id (only for Outlet Shops). */
    private Long martShopId;

    /** Outlet shops under a Mart Shop (only for Mart Shops). */
    private List<OutletShopInfoEntry> outletShopInfoList;

    /** Mart/Outlet structure type (only for Mart or Outlet Shops). */
    private String martOutletStructureType;

    /** One SIP affiliate shop. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class SipAffiShopEntry {

        private Long affiShopId;

        private String region;
    }

    /** One linked Cross Border Direct Shop. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class LinkedDirectShopEntry {

        private Long directShopId;

        private String directShopRegion;
    }

    /** One Outlet Shop under a Mart Shop. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class OutletShopInfoEntry {

        private Long outletShopId;
    }
}