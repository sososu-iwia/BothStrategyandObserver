import java.time.ZonedDateTime;

public interface UpdateStrategy {
    WeatherData fetchWeather(String location, ZonedDateTime when) throws Exception;
}



