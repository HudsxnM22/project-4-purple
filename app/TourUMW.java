import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Scanner;

/**
 * Runs the text-based campus tour and loads campus data from a file.
 *
 * @author Hudson Maiorana
 */
public class TourUMW {

    private static String saveFileName = "visitorProfile.txt";
    /**
     * Starts the tour and handles keyboard input.
     *
     * @param args the command-line arguments (unused)
     */
    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter file name: ");

            if (!input.hasNextLine()) {
                return;
            }
            String fileName = input.nextLine().trim();
            //String fileName = input.hasNextLine() ? "data/test.txt" : input.nextLine().trim();
            Campus campus;
            try (Scanner scanner = new Scanner(new File(fileName))) {
                campus = setUpCampus(scanner);
            } catch (FileNotFoundException e) {
                System.out.println("File not found: " + e.getMessage());
                return;
            }
            if (campus == null) {
                return;
            }

            TourStatus tour = TourStatus.getInstance();
            tour.setCampus(campus);
            tour.setCurrentLocation(campus.getStartingLocation());

            VisitorProfile vp;
            if (new File(saveFileName).exists()) {
                vp = VisitorProfile.load(saveFileName);
            } else {
                vp = new VisitorProfile();
            }

            if (vp == null) {
                return;
            }
            tour.setProfile(vp);
            tour.getCurrentLocation().setHaveVisited(true); //need to save whether visited.
            System.out.println(tour.getCurrentLocation().describeLocation());
            if (tour.getCurrentLocation().getNPC() != null) {
                System.out.println("NPCs: " + tour.getCurrentLocation().getNPC().getName());
            }

            while (true) {
                System.out.print("[ Score: " + vp.getTotalPoints() + " ] Enter n/s/e/w, pickup (p) itemName, drop (d) itemName, backpack (b), speak (sp) npcName, event, weather, distance or quit (q): ");
                if (!input.hasNextLine()) {
                    break;
                }
                String command = input.nextLine().trim();
                if (command.equalsIgnoreCase("q") || command.equalsIgnoreCase("quit")) {
                    vp.save(saveFileName);
                    break;
                }
                System.out.println(parseInput(command, input).carryOut());
            }
        }
    }

    /**
     * Converts a complete input line into the appropriate command object.
     *
     * @param input the user input line, which may be null or blank
     * @return the matching command, or an InvalidCommand for unsupported input
     */
    public static UserInputCommand parseInput(String input, Scanner scanner) {
        if (input == null) {
            return new InvalidCommand("");
        }
        input = input.trim();

        switch (input) {
            case "n":
            case "s":
            case "e":
            case "w":
                return new MovementCommand(input);
            case "event":
                return new EventCommand();
            case "backpack":
            case "b":
                return new BackpackCommand();
            case "weather":
                return new WeatherCommand();
            case "distance":
                return new DistanceCommand();
        }

        // Everything after the first space is item name.
        int space = input.indexOf(" ");
        if (space != -1) {
            String command = input.substring(0, space);
            String itemName = input.substring(space + 1).trim();

            switch (command) {
                case "pickup":
                case "p":
                    return new PickupCommand(itemName);
                case "drop":
                case "d":
                    return new DropCommand(itemName);
                case "speak":
                case "sp":
                    return new SpeakCommand(itemName, scanner);
                default:
                    return new useItemCommand(command, itemName);
            }
        }

        return new InvalidCommand(input);
    }

    /**
     * Builds a campus and its connections from a scanner reading campus data.
     *
     * @param s the scanner reading the campus data file
     * @return the populated campus, or null if reading or parsing fails
     */
    public static Campus setUpCampus(Scanner s) {
        try{
            Campus campus = new Campus(s.nextLine());
            if (!s.nextLine().equals("*****")) {
                throw new IllegalArgumentException("Campus separator not found.");
            }

            s.useDelimiter("\\*\\*\\*\\*\\*");
            // Strings -> function(String)

            String locationSection = s.next().trim();
            setUpLocations(campus, locationSection);

            String doorSection = s.next().trim();
            setUpDoors(campus, doorSection);

            String itemSection = s.next().trim();
            setUpItems(campus, itemSection);

            while (s.hasNext()) {
                String section = s.next().trim();
                if (section.startsWith("Events:")) {
                    setUpEvents(campus, section);
                } else if (section.startsWith("NPCs:")) {
                    setUpNPCs(campus, section);
                } else if (!section.isEmpty()) {
                    throw new IllegalArgumentException("Unknown campus section.");
                }
            }
            return campus;
        } catch (Exception e) {
            System.out.println("Incorrect file format.");
            return null;
        }
    }

    /**
     * Parses location records and sets the first location as the starting point.
     *
     * @param campus the campus to populate
     * @param locationSection the location records, including the Locations: header
     * @throws IllegalArgumentException if the Locations: header is incorrect
     * @throws IndexOutOfBoundsException if a record is missing an expected newline
     */
    private static void setUpLocations(Campus campus, String locationSection) {
        String[] locationSubSection = locationSection.split("\\+\\+\\+");
        for (int i = 0; i < locationSubSection.length; i++) {
            String section = locationSubSection[i].trim();

            // Only the first record includes the Locations: header.
            if (i == 0) {
                int headerNewline = section.indexOf('\n');
                if (!section.substring(0, headerNewline).trim().equals("Locations:")) {
                    throw new IllegalArgumentException("Location header not found.");
                }
                section = section.substring(headerNewline + 1);
            }

            int newline = section.indexOf('\n');
            String name = section.substring(0, newline).trim();
            String description = section.substring(newline + 1).trim();

            Location location = new Location(name, description);
            campus.addLocation(location);
            if (i == 0) {
                campus.setStartingLocation(location);
            }
        }
    }

    /**
     * Parses door records and connects the campus's existing location objects.
     *
     * @param campus the campus containing the existing locations
     * @param doorSection the door records, including the Doors: header
     * @throws IllegalArgumentException if the header, direction, or location names are invalid
     * @throws IndexOutOfBoundsException if a record is missing an expected newline
     */
    private static void setUpDoors(Campus campus, String doorSection) {
        String[] doorSubSection = doorSection.split("\\+\\+\\+");
        for (int i = 0; i < doorSubSection.length; i++) {
            String doorRecord = doorSubSection[i].trim();

            // Only the first record includes the Doors: header.
            if (i == 0) {
                int headerNewline = doorRecord.indexOf('\n');
                if (!doorRecord.substring(0, headerNewline).trim().equals("Doors:")) {
                    throw new IllegalArgumentException("Door header not found.");
                }
                doorRecord = doorRecord.substring(headerNewline + 1);
            }

            int doorNewline = doorRecord.indexOf('\n');
            String leavingName = doorRecord.substring(0, doorNewline).trim();
            doorRecord = doorRecord.substring(doorNewline + 1);

            doorNewline = doorRecord.indexOf('\n');
            String direction = doorRecord.substring(0, doorNewline).trim();
            String enteringName = doorRecord.substring(doorNewline + 1).trim();

            Location leaving = campus.getLocation(leavingName);
            Location entering = campus.getLocation(enteringName);
            if (leaving == null || entering == null) {
                throw new IllegalArgumentException("Door location not found.");
            }
            if (!direction.equals("n") && !direction.equals("s") && !direction.equals("e") && !direction.equals("w")) {
                throw new IllegalArgumentException("Invalid door direction.");
            }

            Door door = new Door(direction, leaving, entering);
            leaving.addDoor(door);
        }
    }

    /**
     * Reads item name, location, and message records separated by +++.
     *
     * @param campus the campus whose locations receive the items
     * @param itemSection the item records, including the Items: header
     * @throws IllegalArgumentException if the header, record, or location is invalid
     * @throws IndexOutOfBoundsException if a record is missing an expected newline
     */
    private static void setUpItems(Campus campus, String itemSection) {
        if (itemSection.trim().equals("Items:")) {
            return;
        }
        String[] itemSubSection = itemSection.split("\\+\\+\\+");

        //First pass create every item and index it by name, so Transform
        //actions can reference an item defined later in the file
        ArrayList<Item> parsedItems = new ArrayList<>();
        ArrayList<Location> parsedLocations = new ArrayList<>();
        ArrayList<ArrayList<ItemActionDTO>> parsedActions = new ArrayList<>();
        Hashtable<String, Item> itemsByName = new Hashtable<>();

        for (int i = 0; i < itemSubSection.length; i++) {
            String itemRecord = itemSubSection[i].trim();

            // Only the first record includes the Items: header.
            if (i == 0) {
                int headerNewline = itemRecord.indexOf('\n');
                if (!itemRecord.substring(0, headerNewline).trim().equals("Items:")) {
                    throw new IllegalArgumentException("Items header not found.");
                }
                itemRecord = itemRecord.substring(headerNewline + 1);
            }

            try (Scanner record = new Scanner(itemRecord)) {
                String name = record.nextLine().trim();
                String locationName = record.nextLine().trim();
                String message = record.nextLine().trim();

                if (name.isEmpty() || message.isEmpty()) {
                    throw new IllegalArgumentException("Invalid item record.");
                }
                Location location;
                //we assign the items to the void location as all items must be associated with a location,
                if (locationName.equals("none")) {
                    location = campus.getLocation("void");
                } else {
                    location = campus.getLocation(locationName);
                }
                if (location == null) {
                    throw new IllegalArgumentException("Item location not found.");
                }

                Item item = new Item(name, message);
                ArrayList<ItemActionDTO> actions = new ArrayList<>();
                while (record.hasNextLine()) {
                    String actionLine = record.nextLine().trim();
                    if (!actionLine.isEmpty()) {
                        actions.add(parseItemAction(actionLine));
                    }
                }

                parsedItems.add(item);
                parsedLocations.add(location);
                parsedActions.add(actions);
                itemsByName.put(name, item);
            }
        }

        //Second pass add decorators to each item if it exists. Transform targets are
        //resolved later (see below), since the target item (e.g. emptyCoffee) may not
        //be fully decorated yet, or may not even be processed yet, at this point.
        ArrayList<TransformItemDecorator> pendingTransforms = new ArrayList<>();
        ArrayList<String> pendingTransformTargets = new ArrayList<>();

        for (int i = 0; i < parsedItems.size(); i++) {
            //indexs hold the key value pairs for all 3 properties. index at pos i holds, item, action, and location.
            Item item = parsedItems.get(i);
            for (ItemActionDTO action : parsedActions.get(i)) {
                if ("Transform".equals(action.getActionType())) {
                    TransformItemDecorator decorator =
                            new TransformItemDecorator(item, action.getCommand(), action.getResponse(), null);
                    pendingTransforms.add(decorator);
                    pendingTransformTargets.add(action.getActionArg());
                    item = decorator;
                } else {
                    item = applyDecorator(item, action);
                }
            }
            parsedLocations.get(i).addItem(item);
            // Replace the plain item from the first pass with its final, fully
            // decorated form, so later lookups (including other items' Transform
            // targets) see every command this item has.
            itemsByName.put(parsedItems.get(i).getName(), item);
        }

        // Now that every item is fully decorated, resolve each Transform's target.
        for (int i = 0; i < pendingTransforms.size(); i++) {
            Item target = itemsByName.get(pendingTransformTargets.get(i));
            pendingTransforms.get(i).setTransformedItem(target);
        }
    }

    /**
     * Parses a single item command line.
     *
     * @param line command line
     * @return the parsed command, action type, action argument, and response
     * @throws IllegalArgumentException if the line does not match an expected format
     */
    private static ItemActionDTO parseItemAction(String line) {
        int colon = line.indexOf(':');
        if (colon == -1) {
            throw new IllegalArgumentException("Invalid item action: " + line);
        }
        //get response right of colon.
        String left = line.substring(0, colon);
        String response = line.substring(colon + 1).trim();

        String command;
        String actionType = null;
        String actionArg = null;

        int bracketStart = left.indexOf('[');
        if (!left.endsWith("]")) {
            throw new IllegalArgumentException("Invalid item action: " + line);
        }
        command = left.substring(0, bracketStart).trim();
        String inside = left.substring(bracketStart + 1, left.length() - 1);

        //extract parenthesis if it exists, some dont have one.
        int parenStart = inside.indexOf('(');
        if (parenStart == -1) {
            actionType = inside.trim();
        } else {
            if (!inside.endsWith(")")) {
                throw new IllegalArgumentException("Invalid item action: " + line);
            }
            actionType = inside.substring(0, parenStart).trim();
            actionArg = inside.substring(parenStart + 1, inside.length() - 1).trim();
        }


        if (command.isEmpty()) {
            throw new IllegalArgumentException("Invalid item action: " + line);
        }
        return new ItemActionDTO(command, actionType, actionArg, response);
    }

    /**
     * Wraps an item with the decorator matching a parsed action, if one applies.
     * Transform actions are handled separately in setUpItems, since their
     * target item may need to be resolved after every item is decorated.
     *
     * @param item the item to possibly wrap
     * @param action the parsed action for one command line
     * @return the item, decorated if applicable
     */
    private static Item applyDecorator(Item item, ItemActionDTO action) {
        switch (action.getActionType()) {
            case "Disappear":
                return new DisappearItemDecorator(item, action.getCommand(), action.getResponse());
            case "Teleport":
                return new TeleportItemDecorator(item, action.getCommand(), action.getResponse());
            default:
                return item;
        }
    }

    /**
     * The parser for the NPCs.
     * Reads the data file separated by plus, minus, and star deliminators.
     * @param campus the campus where NPCs are added
     * @param npcSection the section containing NPC's data information
     */

    private static void setUpNPCs(Campus campus, String npcSection) {
        String[] npcSubSection = npcSection.split("\\+\\+\\+");
        for (int i = 0; i < npcSubSection.length; i++) {
            String npcRecord = npcSubSection[i].trim();

            // Only the first record includes the NPCs: header.
            if (i == 0) {
                int headerNewline = npcRecord.indexOf('\n');
                if (!npcRecord.substring(0, headerNewline).trim().equals("NPCs:")) {
                    throw new IllegalArgumentException("NPCs header not found.");
                }
                npcRecord = npcRecord.substring(headerNewline + 1);
            }

            int npcNewline = npcRecord.indexOf('\n');
            String name = npcRecord.substring(0, npcNewline).trim();
            npcRecord = npcRecord.substring(npcNewline + 1);

            npcNewline = npcRecord.indexOf('\n');
            String locationName = npcRecord.substring(0, npcNewline).trim();
            npcRecord = npcRecord.substring(npcNewline + 1);

            npcNewline = npcRecord.indexOf('\n');
            String description = npcRecord.substring(0,npcNewline).trim();
            npcRecord = npcRecord.substring(npcNewline + 1);

            npcNewline = npcRecord.indexOf('\n');
            String giftName = npcRecord.substring(0,npcNewline).trim();
            npcRecord = npcRecord.substring(npcNewline + 1);

            Location location = campus.getLocation(locationName);
            if (location == null) {
                throw new IllegalArgumentException("NPC location not found");
            }
            NPC npc = new NPC(name, description);

            if(!giftName.equalsIgnoreCase("none")) {
                Location voidLocation = campus.getLocation("void");
                Item gift = voidLocation.getItemNamed(giftName);

                if (gift == null) {
                    throw new IllegalArgumentException("NPC gift not found");
                }
                npc.setGift(gift);
            }
            String[] npcSections = npcRecord.split("---");
            for (int j = 0; j < npcSections.length; j++) {
                String section = npcSections[j].trim();
                if (!section.isEmpty()) {
                    npc.addDialogueSection(section);
                }
            }
            location.addNPC(npc);
        }
    }

    /**
     * Reads events with name, location, description, two rewards, and message.
     * @param campus the campus receiving the events
     * @param eventSection the records including the Events: header
     * @throws IllegalArgumentException if a record or location is invalid
     */
    private static void setUpEvents(Campus campus, String eventSection) {
        if (eventSection.trim().equals("Events:")) {
            return;
        }
        String[] eventSubSection = eventSection.split("\\+\\+\\+");
        for (int i = 0; i < eventSubSection.length; i++) {
            String eventRecord = eventSubSection[i].trim();

            // first one gets rid of Events: header
            if (i == 0) {
                int headerNewline = eventRecord.indexOf('\n');
                if (headerNewline == -1
                        || !eventRecord.substring(0, headerNewline).trim().equals("Events:")) {
                    throw new IllegalArgumentException("Events header not found.");
                }
                eventRecord = eventRecord.substring(headerNewline + 1);
            }

            try (Scanner record = new Scanner(eventRecord)) {
                // parse all values. with nextLine method.
                String name = record.nextLine().trim();
                String locationName = record.nextLine().trim();
                String description = record.nextLine().trim();
                int regularPoints = Integer.parseInt(record.nextLine().trim());
                int enjoymentPoints = Integer.parseInt(record.nextLine().trim());
                String message = record.nextLine().trim();

                // assign event to respective location
                Location location = campus.getLocation(locationName);
                if (location == null || name.isEmpty() || message.isEmpty() || record.hasNextLine()) {
                    throw new IllegalArgumentException("Invalid event record.");
                }
                CampusEvent event = new CampusEvent(name, description, regularPoints, enjoymentPoints, message);
                location.setEvent(event);
            }
        }
    }
}
