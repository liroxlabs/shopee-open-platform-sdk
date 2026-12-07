package io.github.liroxlabs.shopee.core.http;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * URL assembly helpers.
 */
public final class UrlUtils {

    private UrlUtils() {
    }

    /**
     * Joins host + path and appends the given parameters as a URL-encoded
     * query string. Null/empty parameter values are skipped.
     */
    public static String buildUrl(String host, String path, Map<String, String> params) {
        if (params == null || params.isEmpty()) {
            return joinHostAndPath(host, path);
        }
        List<String[]> pairs = new ArrayList<String[]>();
        for (Map.Entry<String, String> e : params.entrySet()) {
            pairs.add(new String[] { e.getKey(), e.getValue() });
        }
        return buildUrl(host, path, pairs);
    }

    /**
     * Joins host + path and appends the given {@code {key, value}} pairs as a
     * URL-encoded query string, preserving order and allowing repeated keys
     * (e.g. {@code item_status=NORMAL&item_status=BANNED}). Null/empty values
     * are skipped.
     */
    public static String buildUrl(String host, String path, List<String[]> pairs) {
        StringBuilder sb = new StringBuilder(joinHostAndPath(host, path));
        if (pairs != null && !pairs.isEmpty()) {
            String query = toQuery(pairs);
            if (!query.isEmpty()) {
                sb.append('?').append(query);
            }
        }
        return sb.toString();
    }

    private static String joinHostAndPath(String host, String path) {
        StringBuilder sb = new StringBuilder(host);
        if (host.endsWith("/")) {
            sb.append(path.startsWith("/") ? path.substring(1) : path);
        } else {
            sb.append(path);
        }
        return sb.toString();
    }

    /** URL-encodes {@code {key, value}} pairs joined with {@code &} (order preserved, keys may repeat). */
    public static String toQuery(List<String[]> pairs) {
        if (pairs == null || pairs.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String[] pair : pairs) {
            String key = pair[0];
            String value = pair[1];
            if (key == null || key.isEmpty() || value == null || value.isEmpty()) {
                continue;
            }
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(urlEncode(key)).append('=').append(urlEncode(value));
        }
        return sb.toString();
    }

    /** URL-encodes {@code key=value} pairs joined with {@code &}. */
    public static String toQuery(Map<String, String> params) {
        if (params == null || params.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> e : params.entrySet()) {
            String key = e.getKey();
            String value = e.getValue();
            if (key == null || key.isEmpty() || value == null || value.isEmpty()) {
                continue;
            }
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(urlEncode(key)).append('=').append(urlEncode(value));
        }
        return sb.toString();
    }

    public static String urlEncode(String value) {
        try {
            return URLEncoder.encode(value, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException("UTF-8 unavailable", e);
        }
    }
}