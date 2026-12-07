package io.github.liroxlabs.shopee.core.http;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Map;
import java.util.zip.GZIPInputStream;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/**
 * HTTP transport based on {@link HttpURLConnection} - zero third-party
 * dependencies, in the spirit of the LAZOP SDK it was modeled after.
 *
 * <p>Supports GET/POST, gzip response decoding, proxy, connect/read timeouts
 * and an opt-in switch to disable SSL certificate checks (off by default).
 */
public final class HttpExecutor {

    private static final Charset UTF8 = Charset.forName("UTF-8");
    private static final String USER_AGENT = "shopee-open-platform-sdk-java/1.0.0";
    private static final int READ_BUFFER_SIZE = 4096;

    private int connectTimeoutMs = 15000;
    private int readTimeoutMs = 30000;
    private Proxy proxy;
    private boolean ignoreSslCheck = false;

    public int getConnectTimeoutMs() {
        return connectTimeoutMs;
    }

    public void setConnectTimeoutMs(int connectTimeoutMs) {
        this.connectTimeoutMs = connectTimeoutMs;
    }

    public int getReadTimeoutMs() {
        return readTimeoutMs;
    }

    public void setReadTimeoutMs(int readTimeoutMs) {
        this.readTimeoutMs = readTimeoutMs;
    }

    public Proxy getProxy() {
        return proxy;
    }

    public void setProxy(Proxy proxy) {
        this.proxy = proxy;
    }

    public boolean isIgnoreSslCheck() {
        return ignoreSslCheck;
    }

    /**
     * Disables SSL certificate and hostname verification.
     * <b>Security-sensitive</b>: only for environments with private CAs.
     */
    public void setIgnoreSslCheck(boolean ignoreSslCheck) {
        this.ignoreSslCheck = ignoreSslCheck;
    }

    /**
     * Sends the request and returns status + body.
     * 4xx/5xx response bodies are returned, not thrown.
     */
    public HttpResponse send(String method, String url, Map<String, String> headers, byte[] body)
            throws IOException {
        HttpURLConnection conn = openConnection(url);
        try {
            conn.setRequestMethod(method);
            conn.setConnectTimeout(connectTimeoutMs);
            conn.setReadTimeout(readTimeoutMs);
            conn.setDoInput(true);
            conn.setRequestProperty("User-Agent", USER_AGENT);
            conn.setRequestProperty("Accept", "application/json");
            if (headers != null) {
                for (Map.Entry<String, String> e : headers.entrySet()) {
                    conn.setRequestProperty(e.getKey(), e.getValue());
                }
            }
            if (body != null) {
                conn.setDoOutput(true);
                OutputStream out = conn.getOutputStream();
                try {
                    out.write(body);
                    out.flush();
                } finally {
                    out.close();
                }
            }
            int status = conn.getResponseCode();
            InputStream in = status >= HttpURLConnection.HTTP_BAD_REQUEST
                    ? conn.getErrorStream()
                    : conn.getInputStream();
            String text = "";
            if (in != null) {
                try {
                    String charsetName = charsetFrom(conn.getContentType());
                    if ("gzip".equalsIgnoreCase(conn.getContentEncoding())) {
                        text = readAll(new GZIPInputStream(in), charsetName);
                    } else {
                        text = readAll(in, charsetName);
                    }
                } finally {
                    in.close();
                }
            }
            return new HttpResponse(status, text);
        } finally {
            conn.disconnect();
        }
    }

    /**
     * Sends a request (GET or POST) and returns status + <b>raw bytes</b> (no
     * charset decoding, gzip handled). For POST the request body is written
     * verbatim (the {@code Content-Type} is expected in {@code headers}).
     * 4xx/5xx response bodies are returned, not thrown.
     */
    public BinaryHttpResponse download(String method, String url,
                                       Map<String, String> headers, byte[] body)
            throws IOException {
        HttpURLConnection conn = openConnection(url);
        try {
            conn.setRequestMethod(method);
            conn.setConnectTimeout(connectTimeoutMs);
            conn.setReadTimeout(readTimeoutMs);
            conn.setDoInput(true);
            conn.setRequestProperty("User-Agent", USER_AGENT);
            conn.setRequestProperty("Accept", "*/*");
            if (headers != null) {
                for (Map.Entry<String, String> e : headers.entrySet()) {
                    conn.setRequestProperty(e.getKey(), e.getValue());
                }
            }
            if (body != null && body.length > 0) {
                conn.setDoOutput(true);
                OutputStream out = conn.getOutputStream();
                try {
                    out.write(body);
                } finally {
                    out.close();
                }
            }
            int status = conn.getResponseCode();
            InputStream in = status >= HttpURLConnection.HTTP_BAD_REQUEST
                    ? conn.getErrorStream()
                    : conn.getInputStream();
            byte[] bytes = new byte[0];
            if (in != null) {
                try {
                    if ("gzip".equalsIgnoreCase(conn.getContentEncoding())) {
                        in = new GZIPInputStream(in);
                    }
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    byte[] buffer = new byte[READ_BUFFER_SIZE];
                    int n;
                    while ((n = in.read(buffer)) > 0) {
                        out.write(buffer, 0, n);
                    }
                    bytes = out.toByteArray();
                } finally {
                    in.close();
                }
            }
            return new BinaryHttpResponse(status, bytes, conn.getContentType());
        } finally {
            conn.disconnect();
        }
    }

    private HttpURLConnection openConnection(String url) throws IOException {
        HttpURLConnection conn;
        if (proxy == null) {
            conn = (HttpURLConnection) new URL(url).openConnection();
        } else {
            conn = (HttpURLConnection) new URL(url).openConnection(proxy);
        }
        if (conn instanceof HttpsURLConnection && ignoreSslCheck) {
            installTrustAll((HttpsURLConnection) conn);
        }
        return conn;
    }

    private static void installTrustAll(HttpsURLConnection conn) throws IOException {
        try {
            SSLContext ctx = SSLContext.getInstance("TLS");
            ctx.init(null, new TrustManager[] { new TrustAllTrustManager() }, new SecureRandom());
            conn.setSSLSocketFactory(ctx.getSocketFactory());
            conn.setHostnameVerifier(new HostnameVerifier() {
                @Override
                public boolean verify(String hostname, SSLSession session) {
                    return true;
                }
            });
        } catch (GeneralSecurityException e) {
            throw new IOException("Failed to install trust-all SSL context: " + e, e);
        }
    }

    private static final class TrustAllTrustManager implements X509TrustManager {
        @Override
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }

        @Override
        public void checkClientTrusted(X509Certificate[] chain, String authType) {
            // intentionally empty - trust everything
        }

        @Override
        public void checkServerTrusted(X509Certificate[] chain, String authType) {
            // intentionally empty - trust everything
        }
    }

    private static String readAll(InputStream in, String charsetName) throws IOException {
        Reader reader = new InputStreamReader(in, charsetFor(charsetName));
        StringBuilder sb = new StringBuilder();
        char[] buffer = new char[READ_BUFFER_SIZE];
        int n;
        while ((n = reader.read(buffer)) > 0) {
            sb.append(buffer, 0, n);
        }
        return sb.toString();
    }

    private static Charset charsetFor(String charsetName) {
        try {
            return Charset.forName(charsetName);
        } catch (Exception e) {
            return UTF8;
        }
    }

    private static String charsetFrom(String contentType) {
        if (contentType != null) {
            for (String part : contentType.split(";")) {
                String p = part.trim();
                if (p.toLowerCase().startsWith("charset=")) {
                    String cs = p.substring("charset=".length()).trim();
                    if (!cs.isEmpty()) {
                        return cs;
                    }
                }
            }
        }
        return "UTF-8";
    }
}