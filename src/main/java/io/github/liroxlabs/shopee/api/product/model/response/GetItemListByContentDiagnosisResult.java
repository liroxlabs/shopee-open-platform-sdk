package io.github.liroxlabs.shopee.api.product.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Payload of {@code v2.product.get_item_list_by_content_diagnosis}.
 * Reuses the entry shapes of
 * {@link GetItemContentDiagnosisResult}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetItemListByContentDiagnosisResult {

    private List<GetItemContentDiagnosisResult.DiagnosisItemEntry> itemList;

    private Long totalCount;

    private Boolean hasNextPage;

    /** Set to the next request offset when {@code hasNextPage} is true. */
    private String nextOffset;
}