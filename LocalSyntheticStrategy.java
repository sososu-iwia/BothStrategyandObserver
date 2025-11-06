import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Random;

public class LocalSyntheticStrategy implements UpdateStrategy {
    @Override
    public WeatherData fetchWeather(String location, ZonedDateTime when) {
        long seed = (location.toLowerCase() + "|" + when.withZoneSameInstant(ZoneId.of("UTC")).toString()).hashCode();
        Random rnd = new Random(seed);

        double baseTemp = (rnd.nextDouble() * 40) - 10; // -10..30 C
        // Seasonality effect: warmer in middle of year
        int dayOfYear = when.getDayOfYear();
        double seasonal = 15.0 * Math.sin((2 * Math.PI * (dayOfYear - 172)) / 365.0); // peak near day 172
        double temperature = Math.round((baseTemp + seasonal) * 10.0) / 10.0;

        double humidity = Math.min(100.0, Math.max(5.0, 30 + rnd.nextDouble() * 70));
        double wind = Math.round((rnd.nextDouble() * 12.0) * 10.0) / 10.0; // 0..12 m/s
        String[] descs = {"Clear", "Partly cloudy", "Overcast", "Light rain", "Heavy rain", "Storm", "Snow", "Fog"};
        String description = descs[Math.abs((int) seed) % descs.length];

        return new WeatherData(location, when, temperature, humidity, wind, description);
    }
}



