package io.github.liroxlabs.shopee.api.ams.model.response;

import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Response of {@code v2.ams.get_conversion_report}: the AMS order
 * conversion records matching the filters.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ConversionReportResult {

    /** The matched order records. */
    private List<OrderReportEntry> list;

    /** Total number of orders that match the condition. */
    private Long totalCount;

    /** Whether there is another page. */
    private Boolean hasMore;
}