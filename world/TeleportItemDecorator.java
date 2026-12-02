import java.util.ArrayList;
import java.util.Random;

/** Decorator: Teleport. Moves the visitor to a random other location when used. */
public class TeleportItemDecorator extends ItemDecorator {

    /**
     * Wraps an item with a command that teleports the visitor.
     *
     * @param decoratedItem the item being wrapped
     * @param command the typed command name that triggers the teleport
     * @param response the message shown when the command is used
     */
    public TeleportItemDecorator(Item decoratedItem, String command, String response) {
        super(decoratedItem, command, response);
    }

    /**
     * Moves the visitor to a random location other than the current one.
     *
     * @param tour the current tour status
     * @return this item, unchanged
     */
    @Override
    public Item use(TourStatus tour) {
        Location currentLocation = tour.getCurrentLocation();
        ArrayList<Location> candidates = new ArrayList<>();
        for (Location location : tour.getCampus().getAllLocations().values()) {
            if (location != currentLocation && !location.getName().equals("void")) {
                candidates.add(location);
            }
        }
        if (!candidates.isEmpty()) {
            Location destination = candidates.get(new Random().nextInt(candidates.size()));
            tour.setCurrentLocation(destination);
            destination.setHaveVisited(true);
        }
        System.out.println("You've moved to: " + tour.getCurrentLocation().getName() + "\n" +
                tour.getCurrentLocation().describeDoors()
                );

        return this;
    }
}
