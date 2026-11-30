import java.util.ArrayList;

/**
 * Tracks the campus being toured and the user's current location.
 *
 * @author Hudson Maiorana
 */
public class TourStatus {
    private Campus campus;
    private VisitorProfile profile;
    private Location currentLocation;
    private ArrayList<Item> backpack;
    private static TourStatus tourInstance;
    private WeatherSystem weatherSystem;

    /**
     * Creates a tour status without a selected campus or location.
     */
    private TourStatus() {
        backpack = new ArrayList<>();
        weatherSystem = new WeatherSystem();
    }

    /**
     * Returns the single shared tour status.
     *
     * @return the singleton tour status
     */
    //Hope static is allowed, dont know another way.
    public static TourStatus getInstance() {
        if (tourInstance == null) {
            tourInstance = new TourStatus();
        }
        return tourInstance;
    }

    /**
     * Sets the campus being toured and empties the backpack.
     *
     * @param campus the campus being toured
     */
    public void setCampus(Campus campus) {
        this.campus = campus;
        backpack.clear();
    }

    /**
     * Sets the user's current location.
     *
     * @param loc the user's current location
     */
    public void setCurrentLocation(Location loc) {
        currentLocation = loc;

        if (currentLocation != null && !currentLocation.isWeatherGenerated()) {
            currentLocation.setWeather(weatherSystem.generateStartingWeather());
        }
    }

    /**
     * Returns the campus being toured.
     *
     * @return the campus being toured, or null if not set
     */
    public Campus getCampus() {
        return campus;
    }

    /**
     * Returns the user's current location.
     *
     * @return the current location, or null if not set
     */
    public Location getCurrentLocation() {
        return currentLocation;
    }

    /**
     * Moves in the given direction only if an appropriate door exists.
     *
     * @param dir the requested direction of travel
     * @return the destination, or null if no door exists in that direction
     */
    public Location updateTourLocation(String dir) {
        // saves the weather at the current location.
        String previousWeather = currentLocation.getWeather();

        // finds the destination
        Location destination = currentLocation.leaveLocation(dir);

        if (destination != null) {
            currentLocation = destination;

            if (!destination.isWeatherGenerated()) {
                destination.setWeather(weatherSystem.generateWeather(previousWeather));
            } else {
                // update the weather when returning to a previous location.
                String newWeather = weatherSystem.generateWeather(destination.getWeather());
                destination.setWeather(newWeather);
            }
        }
        return destination;
    }

    /**
     * Adds an item to the backpack.
     *
     * @param item the item to add
     */
    public void addToBackpack(Item item) {
        backpack.add(item);
    }

    /**
     * Moves a named backpack item to the current location.
     *
     * @param name the item name to match, ignoring capitalization
     * @return the dropped item, or null if it is not in the backpack
     */
    public Item dropItemFromBackpack(String name) {
        for (int i = 0; i < backpack.size(); i++) {
            Item item = backpack.get(i);
            if (item.getName().equalsIgnoreCase(name)) {
                backpack.remove(i);
                currentLocation.addItem(item);
                return item;
            }
        }
        return null;
    }

    /**
     * Moves a named local item into the backpack.
     *
     * @param name the exact name of the item to pick up
     * @return the picked-up item, or null if it is not in the current location
     */
    public Item pickupItemFromLocation(String name) {
        Item item = currentLocation.getItemNamed(name);
        if (item != null) {
            currentLocation.removeItem(item);
            addToBackpack(item);
        }
        return item;
    }

    /**
     * Lists backpack contents, including a message when empty.
     *
     * @return the item names, or a message if the backpack is empty
     */
    public String listBackpackItems() {
        if (backpack.isEmpty()) {
            return "Your backpack is empty.";
        }
        String result = "Backpack:";
        for (Item item : backpack) {
            result += "\n- " + item.getName();
        }
        return result;
    }

    /**
     * returns string of all backpack contents for saving
     *
     * @return String [apple,fruit,dog]
     */
    public String getBackpackItemsStringified(){
        String res = "[";
        for(Item item : backpack){
            res = res + item.getName() + ",";
        }
        res = res + "]";
        return res;
    }

    /**
     * used for saving all locations and their associated items, for edge cases
     * where users move items from location to location.
     *
     * @return [location|[items],location|[item,item]]
     */
    public String getAllLocationsAndTheirItems(){
        //iterate through all locations, append to string.
        String res = "[";
        //iterate through all campus locations
        for(Location location : campus.getAllLocations().values()){
            String locName = location.getName();
            //res = [location name|[item,apple,banana,]
            if (!res.equals("[")) {
                res += ",";
            }
            res = res + locName + "|" + location.getItemsStringified();
        }
        res = res + "]";
        //res = [location name|[apple,banana,orange],location name|[]]
        return res;
    }
    /**
     * Returns a copy of the backpack for restoring saved items.
     * @return the items carried by the visitor
     */
    public ArrayList<Item> getBackpackItems() {
        return new ArrayList<>(backpack);
    }

    /** Empties the backpack before loading saved contents. */
    public void clearBackpack() {
        backpack.clear();
    }
    /**
     * Stores the active profile used by event commands and saving.
     * @param profile the current visitor profile
     */
    public void setProfile(VisitorProfile profile) {
        this.profile = profile;
    }

    /**
     * Returns the active visitor profile.
     * @return the current profile
     */
    public VisitorProfile getProfile() {
        return profile;
    }
}
