/**
 * Decorator: Transform.
 *
 * TODO:
 * - Add a constructor that takes the decoratedItem, command, response (pass
 *   these three to super(...)), plus the item this should transform into.
 *   Store that transformed item in a field.
 * - Override use(TourStatus tour) to return the transformed item, so it
 *   replaces this item in the backpack.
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
    public TransformItemDecorator(Item item, String command,
                                  String response, Item transformedItem) {
        super(item, command ,response);
        this.transformedItem = transformedItem;
    }

    // returns the transformed item to the backpack.
    @Override
    public Item use(TourStatus tour) {
        return transformedItem;
    }

}
