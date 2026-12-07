package io.github.liroxlabs.shopee.core.request;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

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
public final class ShopeeApiRequest {

    private final String apiPath;
    private final ApiType apiType;
    private final HttpMethod method;
    private final Long scopeId;
    private final Map<String, String> queryParams;
    private final Map<String, List<String>> queryParamsMulti;
    private final Object payload;
    private final MultipartForm multipart;
    private final String dataField;
    private final String host;
    private final Long timestamp;

    private ShopeeApiRequest(Builder b) {
        this.apiPath = b.apiPath;
        this.apiType = b.apiType;
        this.method = b.method;
        this.scopeId = b.scopeId;
        this.queryParams = b.queryParams == null
                ? Collections.<String, String>emptyMap()
                : Collections.unmodifiableMap(new LinkedHashMap<String, String>(b.queryParams));
        Map<String, List<String>> multiCopy = new LinkedHashMap<String, List<String>>();
        if (b.queryParamsMulti != null) {
            for (Map.Entry<String, List<String>> e : b.queryParamsMulti.entrySet()) {
                multiCopy.put(e.getKey(),
                        e.getValue() == null ? null : Collections.unmodifiableList(new ArrayList<String>(e.getValue())));
            }
        }
        this.queryParamsMulti = Collections.unmodifiableMap(multiCopy);
        this.payload = b.payload;
        this.multipart = b.multipart;
        this.dataField = b.dataField;
        this.host = b.host;
        this.timestamp = b.timestamp;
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

    public static Builder builder() {
        return new Builder();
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

    public static final class Builder {

        private String apiPath;
        private ApiType apiType;
        private HttpMethod method = HttpMethod.POST;
        private Long scopeId;
        private Map<String, String> queryParams;
        private Map<String, List<String>> queryParamsMulti;
        private Object payload;
        private MultipartForm multipart;
        private String dataField;
        private String host;
        private Long timestamp;

        public Builder apiPath(String apiPath) {
            this.apiPath = apiPath;
            return this;
        }

        public Builder apiType(ApiType apiType) {
            this.apiType = apiType;
            return this;
        }

        public Builder method(HttpMethod method) {
            this.method = method;
            return this;
        }

        public Builder scopeId(Long scopeId) {
            this.scopeId = scopeId;
            return this;
        }

        public Builder queryParams(Map<String, String> queryParams) {
            this.queryParams = queryParams;
            return this;
        }

        /** Query parameters that may repeat (GET APIs only). */
        public Builder queryParamsMulti(Map<String, List<String>> queryParamsMulti) {
            this.queryParamsMulti = queryParamsMulti;
            return this;
        }

        public Builder payload(Object payload) {
            this.payload = payload;
            return this;
        }

        /** Multipart/form-data body (file-upload POST APIs; POST method required). */
        public Builder multipart(MultipartForm multipart) {
            this.multipart = multipart;
            return this;
        }

        /**
         * Name of the envelope field holding the payload (default {@code response}).
         * A few endpoints, e.g. the FBS invoice APIs, return the payload at the
         * top level of the envelope instead.
         */
        public Builder dataField(String dataField) {
            this.dataField = dataField;
            return this;
        }

        public Builder host(String host) {
            this.host = host;
            return this;
        }

        public Builder timestamp(Long timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public ShopeeApiRequest build() {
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
            return new ShopeeApiRequest(this);
        }
    }
}