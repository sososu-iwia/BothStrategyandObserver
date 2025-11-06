import java.time.ZonedDateTime;

public class ManualInputStrategy implements UpdateStrategy {
    private final double temperatureCelsius;
    private final double humidityPercent;
    private final double windSpeedMps;
    private final String description;

    public ManualInputStrategy(double temperatureCelsius, double humidityPercent, double windSpeedMps, String description) {
        this.temperatureCelsius = temperatureCelsius;
        this.humidityPercent = humidityPercent;
        this.windSpeedMps = windSpeedMps;
        this.description = description;
    }

    @Override
    public WeatherData fetchWeather(String location, ZonedDateTime when) {
        return new WeatherData(location, when, temperatureCelsius, humidityPercent, windSpeedMps, description);
    }
}



