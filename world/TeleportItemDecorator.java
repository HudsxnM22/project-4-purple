/**
 * Decorator: Teleport.
 *
 * TODO:
 * - Add a constructor that takes the decoratedItem, command, and response,
 *   and passes them to super(...).
 * - Override use(TourStatus tour) to move the visitor to a different
 *   location (e.g. pick a random location from
 *   tour.getCampus().getAllLocations(), excluding the current location and
 *   "void", then call tour.setCurrentLocation(...)), and return this item
 *   unchanged.
 */
public class TeleportItemDecorator extends ItemDecorator {
}
