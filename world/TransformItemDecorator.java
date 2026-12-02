/**
 * Decorator: Transform.
 */
public class TransformItemDecorator extends ItemDecorator {
    private Item transformedItem;

    /**
     * The transform Decorator which transforms
     * one item into another.
     *
     * @param item the item being decorated.
     * @param command the command used to decorate it.
     * @param response the response displayed when used.
     * @param transformedItem what the item transforms into.
     */
    public TransformItemDecorator(Item item, String command, String response, Item transformedItem) {
        super(item, command ,response);
        this.transformedItem = transformedItem;
    }

    /**
     * Sets the item this transforms into.
     * Used to resolve a transform target that was not yet fully built
     * (with its own decorators) at construction time.
     *
     * @param transformedItem what the item transforms into.
     */
    public void setTransformedItem(Item transformedItem) {
        this.transformedItem = transformedItem;
    }

    /**
     * Returns the item this transforms into.
     * @return the transformed item
     */
    public Item getTransformedItem() {
        return transformedItem;
    }

    /**
     * Returns the transformed item to the backpack, removing it from
     * whichever location it was sitting in (e.g. void, for an item that
     * starts with no location) so it isn't counted in two places at once.
     *
     * @param tour the current tour status
     * @return the transformed item
     */
    @Override
    public Item use(TourStatus tour) {
        for (Location location : tour.getCampus().getAllLocations().values()) {
            location.removeItem(transformedItem);
        }
        return transformedItem;
    }
}
