import java.util.ArrayList;

/** Displays the items carried by the user. */
public class BackpackCommand implements UserInputCommand {
    /** Creates a backpack command. */
    public BackpackCommand() {}

    /**
     * Returns the backpack contents and any valid item commands.
     *
     * @return the item names, or a message if the backpack is empty, followed by valid item commands
     */
    @Override
    public String carryOut() {
        String backpackList = TourStatus.getInstance().listBackpackItems();
        String itemCommands = listAllUsableItems();
        if (itemCommands.isEmpty()) {
            return backpackList;
        }
        return backpackList + "\n\nValid item commands:\n" + itemCommands;
    }

    /**
     * Lists the commands usable on the visitor's current backpack items.
     *
     * @return lines formatted "command - itemName", or an empty string if none apply
     */
    private String listAllUsableItems() {
        TourStatus tour = TourStatus.getInstance();
        ArrayList<Item> backpackItems = tour.getBackpackItems();
        String result = "";
        for (Item item : backpackItems) {
            if (item instanceof TransformItemDecorator || item instanceof TeleportItemDecorator || item instanceof DisappearItemDecorator) {
                ItemDecorator decorator = (ItemDecorator) item;
                result += decorator.getCommand() + " - " + decorator.getName() + "\n";
            }
        }
        return result;
    }
}
