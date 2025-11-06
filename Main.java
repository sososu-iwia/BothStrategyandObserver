import java.time.ZonedDateTime;

public class Main {
    public static void main(String[] args) {
        String botToken = System.getenv("TELEGRAM_BOT_TOKEN");

        UpdateStrategy realtime = new LocalSyntheticStrategy();
        UpdateStrategy batch = new LocalSyntheticStrategy();
        UpdateStrategy manual = new ManualInputStrategy(20.0, 50.0, 3.5, "Manual clear sky");

        WeatherStation station = new WeatherStation(realtime);
        station.addObserver(new ConsoleDisplayObserver());


        station.requestAndNotify("", ZonedDateTime.now());
        station.setUpdateStrategy(batch);
        station.requestAndNotify("", ZonedDateTime.now().minusYears(10));
        station.setUpdateStrategy(manual);
        station.requestAndNotify("", ZonedDateTime.now());


        if (botToken != null && !botToken.isBlank()) {
            TelegramClient telegramClient = new TelegramClient(botToken);
            TelegramBotPoller poller = new TelegramBotPoller(botToken, station, telegramClient);
            Thread botThread = new Thread(poller, "telegram-bot-poller");
            botThread.setDaemon(true);
            botThread.start();
            System.out.println("Telegram bot polling started. Send messages like: 'Paris | 1999-01-01T00:00:00Z'");
        } else {
            System.out.println("TELEGRAM_BOT_TOKEN not set. Skipping Telegram bot.");
        }


        try {
            Thread.sleep(60_000);
        } catch (InterruptedException ignored) {}
    }
}


