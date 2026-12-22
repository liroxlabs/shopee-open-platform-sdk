package io.github.liroxlabs.shopee.api.publicapi.model.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * Response of {@code v2.public.get_shopee_ip_ranges}: the IP address
 * ranges Shopee uses for API callbacks. Returned at the top level of the
 * envelope (no {@code response} wrapper).
 */
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GetShopeeIpRangesResult {

    /** The IP address ranges of Shopee (CIDR notation). */
    private List<String> ipList;

}