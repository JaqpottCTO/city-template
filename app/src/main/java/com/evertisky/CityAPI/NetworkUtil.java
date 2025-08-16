package com.evertisky.CityAPI;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class NetworkUtil {

    // As network operations should not run on the main thread, consider calling this method from a background thread
    // or using AsyncTask, Executors, or coroutines in Kotlin.
    public static String getHttpResponse(String urlString) {
        HttpURLConnection urlConnection = null;
        StringBuilder result = new StringBuilder();

        try {
            URL url = new URL(urlString);
            urlConnection = (HttpURLConnection) url.openConnection();
            urlConnection.setRequestMethod("GET");

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    result.append(line);
                }
            }

            return result.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return null; // Or handle error
        } finally {
            if (urlConnection != null) {
                urlConnection.disconnect();
            }
        }
    }
}
