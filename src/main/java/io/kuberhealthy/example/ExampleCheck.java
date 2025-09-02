package io.kuberhealthy.example;

import io.kuberhealthy.client.KuberhealthyClient;

/**
 * Example check that always reports success to Kuberhealthy.
 */
public class ExampleCheck {
    public static void main(String[] args) throws Exception {
        String url = System.getenv("KH_REPORTING_URL");
        String uuid = System.getenv("KH_RUN_UUID");

        if (url == null || url.isEmpty() || uuid == null || uuid.isEmpty()) {
            System.err.println("KH_REPORTING_URL and KH_RUN_UUID must be set");
            System.exit(1);
        }

        // Replace this with your own check logic. If the check passes, leave
        // ok as true. To report a failure, set ok to false and provide an
        // error message.
        boolean ok = true;
        String error = "";

        // Example: report a failure with an error message
        // ok = false;
        // error = "something went wrong";

        KuberhealthyClient client = new KuberhealthyClient(url, uuid);
        client.report(ok, error);
    }
}
