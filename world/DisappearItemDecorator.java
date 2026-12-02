/**
 * Decorator: Disappear.
 */
public class DisappearItemDecorator extends ItemDecorator {

    /**
     * Wraps an item with a command that makes it disappear.
     *
     * @param decoratedItem the item being wrapped
     * @param command the typed command name that triggers the disappearance
     * @param response the message shown when the command is used
     */
    public DisappearItemDecorator(Item decoratedItem, String command, String response) {
        super(decoratedItem, command, response);
    }

    /**
     * Signals that this item should be removed from the backpack entirely.
     *
     * @param tour the current tour status
     * @return null, since the item ceases to exist
     */
    @Override
    public Item use(TourStatus tour) {
        return null;
    }
}
