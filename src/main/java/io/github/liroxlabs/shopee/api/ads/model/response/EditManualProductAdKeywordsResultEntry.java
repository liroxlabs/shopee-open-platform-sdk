package io.github.liroxlabs.shopee.api.ads.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * One entry of the {@code v2.ads.edit_manual_product_ad_keywords} response
 * array: the updated campaign with any failed keyword edits.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EditManualProductAdKeywordsResultEntry {

    /** The unique identifier for a campaign. */
    private Long campaignId;

    /** Keyword edits that failed to update. */
    private List<FailedEditEntry> failedEdits;

    /** One failed keyword edit. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static final class FailedEditEntry {

        /** The keyword that failed to update. */
        private String keyword;

        /** Error code. */
        private String error;

        /** Error description. */
        private String message;
    }
}