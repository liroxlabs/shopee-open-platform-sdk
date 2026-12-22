package io.github.liroxlabs.shopee.api.product.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Payload of {@code v2.product.search_ssp_list}.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class SearchSspListResult {

    private List<SspInfoEntry> sspList;
}