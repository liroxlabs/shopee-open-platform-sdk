package io.github.liroxlabs.shopee.api.product.model.request;

import io.github.liroxlabs.shopee.api.product.model.response.GetItemContentDiagnosisResult;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

/**
 * Request of {@code v2.product.get_item_list_by_content_diagnosis}
 * ({@code POST /api/v2/product/get_item_list_by_content_diagnosis}).
 */
@Builder(builderClassName = "Builder")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemListByContentDiagnosisRequest {

    /** Page size, max 48. */
    private Integer pageSize;

    /** Pagination offset, default empty. */
    private String offset;

    /** 1 TO_BE_IMPROVED / 2 QUALIFIED / 3 EXCELLENT. */
    private List<Integer> qualityLevel;

    /** See {@link GetItemContentDiagnosisResult.UnfinishedTaskEntry#issueType}. */
    private List<Integer> issueType;

    private GetItemListByContentDiagnosisRequest(
            Integer pageSize,
            String offset,
            List<Integer> qualityLevel,
            List<Integer> issueType) {
        this.pageSize = pageSize;
        this.offset = offset == null ? "" : offset;
        this.qualityLevel = qualityLevel == null ? null : new ArrayList<Integer>(qualityLevel);
        this.issueType = issueType == null ? null : new ArrayList<Integer>(issueType);
        validate();
    }

    /** JSON payload of the request. */
    public Object toPayload() {
        return this;
    }

    public void validate() {
        if (pageSize == null) {
            throw new IllegalArgumentException("pageSize is required");
        }
        if (pageSize < 1 || pageSize > 48) {
            throw new IllegalArgumentException("pageSize must be between 1 and 48");
        }
        if (qualityLevel == null || qualityLevel.isEmpty()) {
            throw new IllegalArgumentException("qualityLevel is required");
        }
    }
}