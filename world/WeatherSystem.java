import java.util.Random;

/**
 * Generates weather for the campus
 */
public class WeatherSystem {
    private final Random random = new Random();
    private VisitorProfile vp;

    /**
     * creates a weather system
     */
    public WeatherSystem(VisitorProfile vp) {
        this.vp = vp;
    }

    /**
     * Generates the starting weather.
     * There is an 85% chance of clear weather
     * and a 15% chance of rain
     *
     * @return the starting weather
     */
    public String generateStartingWeather() {
        if (random.nextDouble() < 0.85) {
            return "Clear";
        } else {
            return "Rain";
        }
    }

    /**
     * Generates weather based on the previous location.
     * There is an 85% chance of weather
     * and a 15% chance of it changing.
     *
     * @param previousWeather the previous weather system
     * @return the weather newly generated.
     */
    public String generateWeather(String previousWeather) {
        if (random.nextDouble() < 0.85) {
            return previousWeather;
        }
        if (previousWeather.equals("Clear")) {

            return "Rain";
        } else {
            return "Clear";
        }
    }
}
