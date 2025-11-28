package project4.main;

import java.io.InputStreamReader;
import java.util.Scanner;
import java.io.BufferedReader;
import java.net.URL;
import java.net.HttpURLConnection;

import org.json.JSONArray;
import org.json.JSONObject;

public class LocationFinderAPI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true) {
            try {

                System.out.println("\nEnter the city: ");
                String city = sc.nextLine();

                if(city.equalsIgnoreCase("exit")){
                    System.out.println("\n.....exiting.....");
                    break;
                }
                String ApiKey = "ff6fecdd9aa5d9fa23f68c2751f7f959";
                String ApiUrl = "https://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=" + ApiKey + "&units=metric";

                URL LocURL = new URL(ApiUrl);
                HttpURLConnection conn = (HttpURLConnection) LocURL.openConnection();
                conn.setRequestMethod("GET");

                int responseCode = conn.getResponseCode();
                if (responseCode != 200) {
                    System.out.println("⚠ City not found or API error. HTTP response code: " + responseCode);
                    continue; // Go back to the input loop
                }

                BufferedReader LocReader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String LocIn;
                StringBuilder LocJSON = new StringBuilder();
                while ((LocIn = LocReader.readLine()) != null) {
                    LocJSON.append(LocIn);
                }
                LocReader.close();
                //parse JSON properly
                JSONObject obj = new JSONObject(LocJSON.toString());

                //extract fields properly
                String country = obj.getJSONObject("sys").getString("country");
                String name = obj.getString("name");
                double lat = obj.getJSONObject("coord").getDouble("lat");
                double lon = obj.getJSONObject("coord").getDouble("lon");
                int timezone = obj.getInt("timezone");

                //weather details

                double temp = obj.getJSONObject("main").getDouble("temp");
                int humidity = obj.getJSONObject("main").getInt("humidity");
                double windSpeed = obj.getJSONObject("wind").getDouble("speed");
                JSONArray weatherArray = obj.getJSONArray("weather");
                String description = weatherArray.getJSONObject(0).getString("description");

                // Display output
                System.out.println("\nLocation Info:");
                System.out.println("Country: " + country);
                System.out.println("City: " + name);
                System.out.println("Latitude: " + lat);
                System.out.println("Longitude: " + lon);
                System.out.println("Timezone offset (seconds): " + timezone);

                System.out.println("\nWeather Info:");
                System.out.println("Temperature: " + temp + "°C");
                System.out.println("Condition: " + description);
                System.out.println("Humidity: " + humidity + "%");
                System.out.println("Wind Speed: " + windSpeed + " m/s");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        sc.close();
    }
}