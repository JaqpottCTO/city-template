package com.evertisky.CityAPI;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class NetworkOperations {

    // Consider renaming the method to indicate asynchronous behavior
    private void fetchOIMDataAsync() {
        String url = "https://utm.nasa.gov/dss/oim/v1/data";

        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder()
                .url(url)
                .addHeader("Content-Type", "application/json")
                // Include any required headers, such as API keys or authorization tokens here
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
                // Handle failure
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                try (ResponseBody responseBody = response.body()) {
                    if (!response.isSuccessful()) {
                        System.err.println("Failed to fetch OIM data: HTTP " + response.code());
                        // Handle unsuccessful requests appropriately
                    } else {
                        if (responseBody != null) {
                            String responseData = responseBody.string();
                            // Use the response data as needed
                            System.out.println(responseData);
                        }
                    }
                }
            }
        });
    }

}
