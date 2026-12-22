package io.github.liroxlabs.shopee.api.brandportal.model.request;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * One entry of the {@code session_list} request parameter of
 * {@code v2.principal.get_session_livestream_performance}: a shop and the
 * livestream session ids to query under it.
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SessionEntry {

    /** The shop identifier that owns the livestream sessions. Required. */
    private Long shopId;

    /** The livestream session ids to query under the shop. Required. */
    private List<Long> sessionIds;

    /**
     * The currency for amount-based metrics (LOCAL or USD); defaults to USD
     * when omitted.
     */
    private String currency;

    public SessionEntry(Long shopId, List<Long> sessionIds, String currency) {
        this.shopId = shopId;
        this.sessionIds = sessionIds;
        this.currency = currency;
    }

    /** @throws IllegalArgumentException when required fields are missing */
    public void validate() {
        if (shopId == null) {
            throw new IllegalArgumentException("shopId is required");
        }
        BrandPortalValidate.idList("sessionIds", sessionIds, 100);
        BrandPortalValidate.currency(currency);
    }
}