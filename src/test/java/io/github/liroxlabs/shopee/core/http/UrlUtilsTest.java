package io.github.liroxlabs.shopee.core.http;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.LinkedHashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

class UrlUtilsTest {

    @Test
    void buildUrlWithoutParams() {
        assertEquals("https://partner.shopeemobile.com/api/v2/shop/get_info",
                UrlUtils.buildUrl("https://partner.shopeemobile.com", "/api/v2/shop/get_info",
                        (Map<String, String>) null));
    }

    @Test
    void buildUrlWithTrailingSlashHost() {
        assertEquals("https://x.com/api/v2/t",
                UrlUtils.buildUrl("https://x.com/", "/api/v2/t", (Map<String, String>) null));
    }

    @Test
    void buildUrlWithParamsEncodesValues() {
        Map<String, String> p = new LinkedHashMap<String, String>();
        p.put("language", "zh-hans");
        p.put("name", "中文 测试");
        String url = UrlUtils.buildUrl("https://x.com", "/api/v2/t", p);
        assertEquals("https://x.com/api/v2/t?language=zh-hans&name=%E4%B8%AD%E6%96%87+%E6%B5%8B%E8%AF%95",
                url);
    }

    @Test
    void skipsEmptyValues() {
        Map<String, String> p = new LinkedHashMap<String, String>();
        p.put("a", "");
        p.put("b", "1");
        assertEquals("https://x.com/p?b=1", UrlUtils.buildUrl("https://x.com", "/p", p));
    }

    @Test
    void pairOverloadAllowsRepeatedKeysInOrder() {
        java.util.List<String[]> pairs = new java.util.ArrayList<String[]>();
        pairs.add(new String[] { "partner_id", "80001" });
        pairs.add(new String[] { "item_status", "NORMAL" });
        pairs.add(new String[] { "item_status", "BANNED" });
        pairs.add(new String[] { "empty", "" });
        String url = UrlUtils.buildUrl("https://x.com", "/api/v2/product/get_item_list", pairs);
        assertEquals("https://x.com/api/v2/product/get_item_list"
                + "?partner_id=80001&item_status=NORMAL&item_status=BANNED", url);
    }
}