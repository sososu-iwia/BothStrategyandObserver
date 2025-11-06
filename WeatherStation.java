import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WeatherStation {
    private final List<Observer> observers = new ArrayList<>();
    private UpdateStrategy updateStrategy;

    public WeatherStation(UpdateStrategy updateStrategy) {
        this.updateStrategy = updateStrategy;
    }

    public synchronized void addObserver(Observer observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public synchronized void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public synchronized List<Observer> getObserversSnapshot() {
        return Collections.unmodifiableList(new ArrayList<>(observers));
    }

    public synchronized void setUpdateStrategy(UpdateStrategy updateStrategy) {
        this.updateStrategy = updateStrategy;
    }

    public WeatherData requestAndNotify(String location, ZonedDateTime when) {
        try {
            WeatherData data = updateStrategy.fetchWeather(location, when);
            notifyObservers(data);
            return data;
        } catch (Exception e) {
            System.err.println("Failed to fetch weather: " + e.getMessage());
            return null;
        }
    }

    private void notifyObservers(WeatherData data) {
        for (Observer observer : getObserversSnapshot()) {
            try {
                observer.onWeatherUpdate(data);
            } catch (RuntimeException ex) {
                System.err.println("Observer notification error: " + ex.getMessage());
            }
        }
    }
}


