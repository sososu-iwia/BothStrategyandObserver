import java.time.format.DateTimeFormatter;

public class ConsoleDisplayObserver implements Observer {
    @Override
    public void onWeatherUpdate(WeatherData data) {
        String message = "[DISPLAY] " + data.getLocation() + " @ " + data.getTimestamp().format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)
                + ": " + data.getTemperatureCelsius() + "°C, " + data.getHumidityPercent() + "% hum, "
                + data.getWindSpeedMps() + " m/s. " + data.getDescription();
        System.out.println(message);
    }
}



