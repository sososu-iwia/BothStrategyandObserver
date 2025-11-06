import java.time.ZonedDateTime;

public class RealTimePollingStrategy implements UpdateStrategy {
    private final FastApiClient client;

    public RealTimePollingStrategy(FastApiClient client) {
        this.client = client;
    }

    @Override
    public WeatherData fetchWeather(String location, ZonedDateTime when) throws Exception {
        
        return client.fetchWeather(location, when);
    }
}



