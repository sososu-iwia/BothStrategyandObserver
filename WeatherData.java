import java.time.ZonedDateTime;

public class WeatherData {
    private final String location;
    private final ZonedDateTime timestamp;
    private final double temperatureCelsius;
    private final double humidityPercent;
    private final double windSpeedMps;
    private final String description;

    public WeatherData(String location,
                       ZonedDateTime timestamp,
                       double temperatureCelsius,
                       double humidityPercent,
                       double windSpeedMps,
                       String description) {
        this.location = location;
        this.timestamp = timestamp;
        this.temperatureCelsius = temperatureCelsius;
        this.humidityPercent = humidityPercent;
        this.windSpeedMps = windSpeedMps;
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public ZonedDateTime getTimestamp() {
        return timestamp;
    }

    public double getTemperatureCelsius() {
        return temperatureCelsius;
    }

    public double getHumidityPercent() {
        return humidityPercent;
    }

    public double getWindSpeedMps() {
        return windSpeedMps;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "WeatherData{" +
                "location='" + location + '\'' +
                ", timestamp=" + timestamp +
                ", temperatureCelsius=" + temperatureCelsius +
                ", humidityPercent=" + humidityPercent +
                ", windSpeedMps=" + windSpeedMps +
                ", description='" + description + '\'' +
                '}';
    }
}



