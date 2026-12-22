package io.github.liroxlabs.shopee.api.brandportal.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * One entry of the {@code content_list} request parameter of
 * {@code v2.principal.get_content_affiliate_performance}: a shop and the
 * affiliate content ids to query under it.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ContentEntry {

    /** The shop identifier that owns the content items. Required. */
    private Long shopId;

    /** The affiliate content ids to query under the shop. Required. */
    private List<Long> contentIds;

    /**
     * The currency for amount-based metrics (LOCAL or USD); defaults to USD
     * when omitted.
     */
    private String currency;

    public ContentEntry(Long shopId, List<Long> contentIds, String currency) {
        this.shopId = shopId;
        this.contentIds = contentIds;
        this.currency = currency;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopId == null) {
            throw new IllegalArgumentException("shopId is required");
        }
        BrandPortalValidate.idList("contentIds", contentIds, 100);
        BrandPortalValidate.currency(currency);
    }
}