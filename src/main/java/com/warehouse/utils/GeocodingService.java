package com.warehouse.utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

public class GeocodingService {

    private static final String API_KEY = "AIzaSyB1Ga3-eRtVJ_mND9o0T6eVxIYpbsDbiBc";  // Replace with your actual API key

    // Method to get latitude from address using Google Maps Geocoding API
    public static double getLatitudeFromAddress(String address) {
        try {
            // URL for Google Maps Geocoding API
            String urlString = "https://maps.googleapis.com/maps/api/geocode/json?address=" 
                                + address.replace(" ", "+") 
                                + "&key=" + API_KEY;

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // Get the response from Google Maps API
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuffer response = new StringBuffer();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // Parse the JSON response to extract latitude
            JSONObject myResponse = new JSONObject(response.toString());
            double lat = myResponse.getJSONArray("results")
                                   .getJSONObject(0)
                                   .getJSONObject("geometry")
                                   .getJSONObject("location")
                                   .getDouble("lat");

            return lat;

        } catch (Exception e) {
            e.printStackTrace();
            return 0.0; // Return 0 if error occurs
        }
    }

    // Method to get longitude from address using Google Maps Geocoding API
    public static double getLongitudeFromAddress(String address) {
        try {
            // URL for Google Maps Geocoding API
            String urlString = "https://maps.googleapis.com/maps/api/geocode/json?address=" 
                                + address.replace(" ", "+") 
                                + "&key=" + API_KEY;

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // Get the response from Google Maps API
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuffer response = new StringBuffer();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // Parse the JSON response to extract longitude
            JSONObject myResponse = new JSONObject(response.toString());
            double lon = myResponse.getJSONArray("results")
                                   .getJSONObject(0)
                                   .getJSONObject("geometry")
                                   .getJSONObject("location")
                                   .getDouble("lng");

            return lon;

        } catch (Exception e) {
            e.printStackTrace();
            return 0.0; // Return 0 if error occurs
        }
    }
}
