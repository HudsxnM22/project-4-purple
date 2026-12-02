/** Uses a backpack item's command, such as drinking a coffee. */
public class useItemCommand implements UserInputCommand {
    private String command;
    private String itemName;

    /**
     * Stores the command arguments.
     * @param command the typed command name
     * @param itemName the name of the backpack item to use it on
     */
    public useItemCommand(String command, String itemName) {
        this.command = command;
        this.itemName = itemName;
    }

    /**
     * Carries out the command and returns its result.
     *
     * @return the decorator's response, or an error if the item or command is unavailable
     */
    @Override
    public String carryOut() {
        TourStatus tour = TourStatus.getInstance();
        Item item = tour.getBackpackItemNamed(itemName);
        if (item == null) {
            return "Your backpack does not contain " + itemName + ".";
        }
        if (!(item instanceof ItemDecorator)) {
            return "You can't " + command + " the " + item.getName() + ".";
        }

        ItemDecorator decorator = (ItemDecorator) item;
        if (!decorator.getCommand().equalsIgnoreCase(command)) {
            return "You can't " + command + " the " + item.getName() + ".";
        }

        Item result = decorator.use(tour);
        tour.replaceBackpackItem(item, result);
        return decorator.getResponse();
    }
}
