package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.get_recommend_attribute} (fields follow the
 * doc response sample, which carries more detail than the parameter tree).
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetRecommendAttributeResult {

    private List<RecommendAttributeEntry> attributeList;

    /** One recommended attribute. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class RecommendAttributeEntry {

        private Long attributeId;

        private String originalAttributeName;

        private String displayAttributeName;

        private Boolean isMandatory;

        /** E.g. "INT", "FLOAT", "STRING" (sample: string form). */
        private String inputValidationType;

        /** E.g. "NORMAL", "QUANTITATIVE_WITH_UNIT" (sample: string form). */
        private String formatType;

        /** E.g. "YEAR_MONTH_DATE" (sample: string form). */
        private String dateFormatType;

        /** E.g. "DROP_DOWN" (sample: string form). */
        private String inputType;

        private List<String> attributeUnit;

        private List<RecommendAttributeValueEntry> attributeValueList;
    }

    /** One recommended attribute value. */
    @Getter
    @Setter
    @ToString
    @EqualsAndHashCode
    public static class RecommendAttributeValueEntry {

        private Long valueId;

        private String originalValueName;

        private String displayValueName;

        private String valueUnit;
    }
}