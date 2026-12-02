/**
 * Decorator: Disappear.
 *
 * TODO:
 * - Add a constructor that takes the decoratedItem, command, and response,
 *   and passes them to super(...).
 * - Override use(TourStatus tour) to return null, signaling that this item
 *   should be removed from the backpack when the command is used.
 * - If possible too put the item in the void location. so get campus from tour status -> get campus locations -> store deleted item into void.
 */
public class DisappearItemDecorator extends ItemDecorator {
    public DisappearItemDecorator(Item decoratedItem, String command, String response) {
        super(decoratedItem, command, response);

    }

    @Override
    public Item use(TourStatus tour) {
        return null;
    }
}
