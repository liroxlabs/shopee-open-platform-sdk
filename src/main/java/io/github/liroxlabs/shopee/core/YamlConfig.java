package io.github.liroxlabs.shopee.core;

import org.yaml.snakeyaml.Yaml;

import java.util.List;
import java.util.Map;
import java.util.Properties;

/**
 * Parses a Shopee configuration document in YAML syntax and flattens it into
 * the same {@link Properties} shape the {@code .properties} entries produce
 * (nested maps → dotted keys; lists → {@code key[0].sub} indices).
 *
 * <p>Example YAML (equivalent to the {@code shopee.*} properties keys):
 * <pre>
 * shopee:
 *   partner-id: 80001
 *   api-partner-key: ${SHOPEE_API_PARTNER_KEY}
 *   host: china
 *   shops:
 *     - name: sg-main-shop
 *       shop-id: 1001094
 *       site: international
 *       access-token: ${SHOPEE_SG_ACCESS_TOKEN}
 *       refresh-token: ${SHOPEE_SG_REFRESH_TOKEN}
 *   token-store:
 *     type: database
 *     db:
 *       table: shopee_shop_token
 * </pre>
 *
 * <p>SnakeYAML is an <b>optional</b> dependency (Spring Boot already
 * includes it). Calling this class without it on the classpath fails fast
 * with a clear {@code config_parse_error}.
 */
final class YamlConfig {

    static Properties load(String yaml) {
        if (yaml == null || yaml.trim().isEmpty()) {
            return new Properties();
        }
        try {
            Class.forName("org.yaml.snakeyaml.Yaml");
        } catch (ClassNotFoundException e) {
            throw new ShopeeApiException("config_parse_error",
                    "Shopee YAML configuration requires the optional dependency "
                            + "'org.yaml:snakeyaml' on your classpath (Spring Boot already "
                            + "includes it), or convert the configuration to .properties format",
                    (String) null);
        }
        Object root = new Yaml().load(yaml);
        if (root == null) {
            return new Properties();
        }
        if (!(root instanceof Map)) {
            throw new ShopeeApiException("config_parse_error",
                    "Shopee YAML configuration must be a mapping at the top level "
                            + "(e.g. starting with 'shopee:'), got: "
                            + root.getClass().getSimpleName(), (String) null);
        }
        Properties props = new Properties();
        flatten(root, "", props);
        return props;
    }

    @SuppressWarnings("unchecked")
    private static void flatten(Object node, String prefix, Properties out) {
        if (node instanceof Map) {
            for (Map.Entry<Object, Object> e : ((Map<Object, Object>) node).entrySet()) {
                if (e.getKey() == null) {
                    continue;
                }
                String key = prefix.isEmpty() ? String.valueOf(e.getKey())
                        : prefix + "." + e.getKey();
                flatten(e.getValue(), key, out);
            }
        } else if (node instanceof List) {
            int i = 0;
            for (Object item : (List<Object>) node) {
                flatten(item, prefix + "[" + i + "]", out);
                i++;
            }
        } else if (node != null) {
            out.setProperty(prefix, String.valueOf(node));
        }
    }

    private YamlConfig() {
    }
}
