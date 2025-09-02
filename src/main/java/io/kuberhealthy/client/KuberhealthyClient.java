package io.kuberhealthy.client;

import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

/**
 * Minimal client for reporting check results to Kuberhealthy.
 */
public class KuberhealthyClient {
    private final String url;
    private final String uuid;

    public KuberhealthyClient(String url, String uuid) {
        this.url = url;
        this.uuid = uuid;
    }

    /**
     * Reports the result of a check to Kuberhealthy.
     *
     * @param ok           true if the check succeeded
     * @param errorMessage error description when ok is false
     * @throws IOException when the report cannot be delivered
     */
    public void report(boolean ok, String errorMessage) throws IOException {
        String payload = "{\"ok\":true,\"errors\":[]}";
        if (!ok) {
            payload = "{\"ok\":false,\"errors\":[\"" + escape(errorMessage) + "\"]}";
        }

        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setRequestProperty("kh-run-uuid", uuid);
        conn.setDoOutput(true);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(payload.getBytes(StandardCharsets.UTF_8));
        }

        int code = conn.getResponseCode();
        if (code != 200) {
            throw new IOException("unexpected response code: " + code);
        }
    }

    private static String escape(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
