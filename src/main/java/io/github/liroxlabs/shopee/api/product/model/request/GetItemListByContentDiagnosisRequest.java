package io.github.liroxlabs.shopee.api.product.model.request;

import java.util.ArrayList;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Request of {@code v2.product.get_item_list_by_content_diagnosis}
 * ({@code POST /api/v2/product/get_item_list_by_content_diagnosis}).
 */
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

    private GetItemListByContentDiagnosisRequest(Builder b) {
        this.pageSize = b.pageSize;
        this.offset = b.offset == null ? "" : b.offset;
        this.qualityLevel = b.qualityLevel == null ? null : new ArrayList<Integer>(b.qualityLevel);
        this.issueType = b.issueType == null ? null : new ArrayList<Integer>(b.issueType);
    }

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private Integer pageSize;
        private String offset;
        private List<Integer> qualityLevel;
        private List<Integer> issueType;

        /** Required: page size, max 48. */
        public Builder pageSize(int pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /** Optional: pagination offset. */
        public Builder offset(String offset) {
            this.offset = offset;
            return this;
        }

        /** Required: quality level filter (1..3). */
        public Builder qualityLevel(List<Integer> qualityLevel) {
            this.qualityLevel = qualityLevel;
            return this;
        }

        /** Optional: issue type filter (1..11). */
        public Builder issueType(List<Integer> issueType) {
            this.issueType = issueType;
            return this;
        }

        public GetItemListByContentDiagnosisRequest build() {
            GetItemListByContentDiagnosisRequest request = new GetItemListByContentDiagnosisRequest(this);
            request.validate();
            return request;
        }
    }
}