/** Wraps an item to add a usable command and its effect, without changing the base item. */
public abstract class ItemDecorator extends Item {
    private Item decoratedItem;
    private String command;
    private String response;

    /**
     * Wraps an item with a usable command.
     *
     * @param decoratedItem the item being wrapped
     * @param command the typed command name that triggers this decorator's effect
     * @param response the message shown when the command is used
     */
    protected ItemDecorator(Item decoratedItem, String command, String response) {
        super(decoratedItem.getName(), decoratedItem.getMessage());
        this.decoratedItem = decoratedItem;
        this.command = command;
        this.response = response;
    }

    /**
     * Returns the item being wrapped.
     * @return the decorated item
     */
    public Item getDecoratedItem() {
        return decoratedItem;
    }

    /**
     * Returns the typed command name that triggers this decorator's effect.
     * @return the command name
     */
    public String getCommand() {
        return command;
    }

    /**
     * Returns the message shown when the command is used.
     * @return the response message
     */
    public String getResponse() {
        return response;
    }

    /**
     * Carries out this decorator's effect on the visitor's tour.
     *
     * @param tour the current tour status
     * @return the item that should now occupy this backpack slot: itself, replacement item, or null if the item is consumed
     */
    public abstract Item use(TourStatus tour);
}
