import java.time.ZonedDateTime;

public class ScheduledBatchUpdateStrategy implements UpdateStrategy {
    private final FastApiClient client;

    public ScheduledBatchUpdateStrategy(FastApiClient client) {
        this.client = client;
    }

    @Override
    public WeatherData fetchWeather(String location, ZonedDateTime when) throws Exception {

        ZonedDateTime rounded = when.withMinute(0).withSecond(0).withNano(0);
        return client.fetchWeather(location, rounded);
    }
}



