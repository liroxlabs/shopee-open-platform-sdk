package io.github.liroxlabs.shopee.core.request;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.*;

/**
 * A single Shopee Open Platform v2 API call.
 *
 * <p>Common parameters (partner_id / shop_id / merchant_id / timestamp /
 * access_token / sign) are assembled and signed by {@code ShopeeClient};
 * this object only carries the business parts of the call:
 *
 * <ul>
 *   <li>{@code apiPath} - the API path without host, e.g. {@code /api/v2/order/get_order_list}</li>
 *   <li>{@code apiType} - SHOP / MERCHANT / PUBLIC</li>
 *   <li>{@code scopeId} - shopId for SHOP APIs, merchantId for MERCHANT APIs</li>
 *   <li>{@code queryParams} - business query parameters (GET APIs)</li>
 *   <li>{@code queryParamsMulti} - business query parameters that may occur
 *       more than once per call (GET APIs, e.g. {@code item_status} filters)</li>
 *   <li>{@code payload} - business JSON body (POST APIs)</li>
 *   <li>{@code multipart} - business multipart/form-data body (file-upload POST APIs)</li>
 *   <li>{@code dataField} - optional name of the envelope field holding the payload;
 *       defaults to {@code response} (a few endpoints, e.g. the FBS invoice APIs,
 *       carry the payload at the top level instead)</li>
 *   <li>{@code host} - optional gateway host override (multi-site setups)</li>
 *   <li>{@code timestamp} - optional timestamp override (mainly for testing)</li>
 * </ul>
 */
@Getter
@ToString
@EqualsAndHashCode
@Builder(builderClassName = "Builder")
public final class ShopeeApiRequest {

    private final String apiPath;
    private final ApiType apiType;
    @Builder.Default
    private final HttpMethod method = HttpMethod.POST;
    private final Long scopeId;
    private final Map<String, String> queryParams;
    private final Map<String, List<String>> queryParamsMulti;
    private final Object payload;
    private final MultipartForm multipart;
    private final String dataField;
    private final String host;
    private final Long timestamp;

    private ShopeeApiRequest(String apiPath, ApiType apiType, HttpMethod method, Long scopeId,
                             Map<String, String> queryParams,
                             Map<String, List<String>> queryParamsMulti,
                             Object payload, MultipartForm multipart, String dataField,
                             String host, Long timestamp) {
        this.apiPath = apiPath;
        this.apiType = apiType;
        this.method = method;
        this.scopeId = scopeId;
        this.queryParams = queryParams == null
                ? Collections.<String, String>emptyMap()
                : Collections.unmodifiableMap(new LinkedHashMap<String, String>(queryParams));
        Map<String, List<String>> multiCopy = new LinkedHashMap<String, List<String>>();
        if (queryParamsMulti != null) {
            for (Map.Entry<String, List<String>> e : queryParamsMulti.entrySet()) {
                multiCopy.put(e.getKey(),
                        e.getValue() == null ? null : Collections.unmodifiableList(new ArrayList<String>(e.getValue())));
            }
        }
        this.queryParamsMulti = Collections.unmodifiableMap(multiCopy);
        this.payload = payload;
        this.multipart = multipart;
        this.dataField = dataField;
        this.host = host;
        this.timestamp = timestamp;
        if (apiPath == null || apiPath.isEmpty()) {
            throw new IllegalArgumentException("apiPath is required");
        }
        if (apiType == null) {
            throw new IllegalArgumentException("apiType is required");
        }
        if (method == null) {
            throw new IllegalArgumentException("method is required");
        }
        if (multipart != null && method != HttpMethod.POST) {
            throw new IllegalArgumentException("multipart payloads require the POST method");
        }
        if (payload != null && multipart != null) {
            throw new IllegalArgumentException("a request carries either a JSON payload or a multipart body");
        }
    }

    /** GET call with business parameters in the query string. */
    public static ShopeeApiRequest get(String apiPath, ApiType apiType, Long scopeId,
                                       Map<String, String> queryParams) {
        return builder().apiPath(apiPath).apiType(apiType).method(HttpMethod.GET)
                .scopeId(scopeId).queryParams(queryParams).build();
    }

    /**
     * GET call whose query string may contain the same key several times
     * (e.g. {@code item_status=NORMAL&item_status=BANNED}). The map is iterated
     * in insertion order, values in list order.
     */
    public static ShopeeApiRequest getMulti(String apiPath, ApiType apiType, Long scopeId,
                                            Map<String, List<String>> queryParamsMulti) {
        return builder().apiPath(apiPath).apiType(apiType).method(HttpMethod.GET)
                .scopeId(scopeId).queryParamsMulti(queryParamsMulti).build();
    }

    /** POST call with a JSON body payload. */
    public static ShopeeApiRequest post(String apiPath, ApiType apiType, Long scopeId, Object payload) {
        return builder().apiPath(apiPath).apiType(apiType).method(HttpMethod.POST)
                .scopeId(scopeId).payload(payload).build();
    }

    /** Returns a copy of this request that pins the given gateway host. */
    public ShopeeApiRequest withHost(String host) {
        return builder().apiPath(apiPath).apiType(apiType).method(method).scopeId(scopeId)
                .queryParams(queryParams).queryParamsMulti(queryParamsMulti).payload(payload)
                .multipart(multipart).dataField(dataField).host(host).timestamp(timestamp).build();
    }

    /** Returns a copy of this request with the timestamp fixed (testing). */
    public ShopeeApiRequest withTimestamp(Long timestamp) {
        return builder().apiPath(apiPath).apiType(apiType).method(method).scopeId(scopeId)
                .queryParams(queryParams).queryParamsMulti(queryParamsMulti).payload(payload)
                .multipart(multipart).dataField(dataField).host(host).timestamp(timestamp).build();
    }
}