package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_item_content_diagnosis_result}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemContentDiagnosisResult {

    private List<DiagnosisItemEntry> successItemList;

    private List<DiagnosisFailureEntry> failureItemList;

    /** An item whose diagnosis succeeded. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DiagnosisItemEntry {

        private Long itemId;

        /**
         * 0 NONE / 1 TO_BE_IMPROVED / 2 QUALIFIED / 3 EXCELLENT.
         */
        private Integer qualityLevel;

        private List<UnfinishedTaskEntry> unfinishedTask;
    }

    /** An item whose diagnosis failed. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class DiagnosisFailureEntry {
        private Long itemId;
        private String failedReason;
    }

    /** One content issue of an item. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class UnfinishedTaskEntry {

        /**
         * 1 TOO_FEW_IMAGES, 2 WRONG_CATEGORY, 3 TOO_FEW_ATTRIBUTES_FOR_QUALIFIED,
         * 4 LACK_OF_PRICE_COMPETITIVENESS, 5 LACK_OF_LOGISTIC_COMPETITIVENESS,
         * 6 LACK_OF_BRAND_INFO, 7 LACK_OF_DESCRIPTION, 8 LACK_OF_TITLE_KEYWORD,
         * 9 LACK_OF_IMAGE_QUALITY, 10 LACK_OF_VIDEO, 11 LACK_OF_ATTRIBUTES.
         */
        private Integer issueType;

        /** System suggestion for the issue. */
        private String suggestion;
    }
}