import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class FastApiClient {
    private final HttpClient httpClient;
    private final String baseUrl; // e.g., https://api.example.com

    public FastApiClient(String baseUrl) {
        this.httpClient = HttpClient.newHttpClient();
        this.baseUrl = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
    }

    public WeatherData fetchWeather(String location, ZonedDateTime when) throws Exception {
        String encodedLocation = java.net.URLEncoder.encode(location, StandardCharsets.UTF_8);
        String whenIso = when.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        URI uri = URI.create(baseUrl + "/weather?location=" + encodedLocation + "&datetime=" + java.net.URLEncoder.encode(whenIso, StandardCharsets.UTF_8));

        HttpRequest request = HttpRequest.newBuilder(uri)
                .GET()
                .header("Accept", "application/json")
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            return parseWeatherJson(location, when, response.body());
        }
        throw new RuntimeException("FastAPI error: HTTP " + response.statusCode() + ": " + response.body());
    }

    private WeatherData parseWeatherJson(String location, ZonedDateTime when, String json) {
        Map<String, String> fields = JsonMini.parseObject(json);
        double temperature = parseDouble(fields.getOrDefault("temperature_c", fields.getOrDefault("temperature", "0")), 0);
        double humidity = parseDouble(fields.getOrDefault("humidity_percent", fields.getOrDefault("humidity", "0")), 0);
        double wind = parseDouble(fields.getOrDefault("wind_speed_mps", fields.getOrDefault("wind", "0")), 0);
        String desc = fields.getOrDefault("description", "");
        return new WeatherData(location, when, temperature, humidity, wind, desc);
    }

    private double parseDouble(String s, double fallback) {
        try { return Double.parseDouble(s); } catch (Exception e) { return fallback; }
    }
}



