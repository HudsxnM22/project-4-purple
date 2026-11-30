/**
 *
 */
public class WeatherCommand implements UserInputCommand {
    /**
     * Checks and displays the current weather wherever
     * the user is currently at.
     *
     * @return the current weather
     */
    @Override
    public String carryOut() {
        TourStatus tour = TourStatus.getInstance();
        Location location = tour.getCurrentLocation();
        return "The weather here is: " + location.getWeather();
    }
}
