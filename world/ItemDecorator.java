import java.util.ArrayList;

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

    /**
     * Finds the decorator layer matching a typed command, searching an item
     * and everything it wraps. An item can have several commands stacked as
     * nested decorators (e.g. emptyCoffee's "refill" wrapped by "recycle"),
     * and any layer should be usable, not just the outermost one.
     *
     * @param item the backpack item to search, possibly a plain Item with no commands
     * @param command the typed command name to match, ignoring capitalization
     * @return the matching decorator layer, or null if no layer uses that command
     */
    public static ItemDecorator findByCommand(Item item, String command) {
        Item current = item;
        while (current instanceof ItemDecorator) {
            ItemDecorator decorator = (ItemDecorator) current;
            if (decorator.getCommand().equalsIgnoreCase(command)) {
                return decorator;
            }
            current = decorator.getDecoratedItem();
        }
        return null;
    }

    /**
     * Lists every command usable on an item, across all of its decorator layers.
     *
     * @param item the backpack item to search, possibly a plain Item with no commands
     * @return the commands found, outermost layer first
     */
    public static ArrayList<String> listCommands(Item item) {
        ArrayList<String> commands = new ArrayList<>();
        Item current = item;
        while (current instanceof ItemDecorator) {
            ItemDecorator decorator = (ItemDecorator) current;
            commands.add(decorator.getCommand());
            current = decorator.getDecoratedItem();
        }
        return commands;
    }
}
