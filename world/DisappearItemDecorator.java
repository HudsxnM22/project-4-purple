/**
 * Decorator: Disappear.
 */
public class DisappearItemDecorator extends ItemDecorator {
    /**
     * Constructor for the disappear item decorator. It instantiates the decorator.
     * @param decoratedItem the item being wrapped
     * @param command the typed command name that triggers this decorator's effect
     * @param response the message shown when the command is used
     */
    public DisappearItemDecorator(Item decoratedItem, String command, String response) {
        super(decoratedItem, command, response);
    }

    /**
     * Returns null to emulate deleting the item.
     *
     * @param tour the current tour status
     * @return null as the item is being destroyed.
     */
    @Override
    public Item use(TourStatus tour) {
        return null;
    }
}
