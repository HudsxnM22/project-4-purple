import java.util.ArrayList;
import java.util.Scanner;

/**
 * This class represents the NPCs that the user can interact with
 * through having a conversation
 * Conversations with NPC gain enjoyment points for interacting
 * and can also accept items from certain NPCs.
 *
 * @author Mariam Myers
 */

public class NPC {
    private String name;
    private String description;
    private ArrayList<String> dialogue;
    private boolean hasSpoken;
    private Item gift;


    public NPC(String name, String description) {
        this.name = name;
        this.description = description;
        this.hasSpoken = false;
        this.dialogue = new ArrayList<>();
    }

    /**
     * The getter method for the NPC name
     * @return name
     */

    public String getName() {
        return name;
    }

    /**
     * The getter method for the NPC's description.
     * @return description
     */

    public String getDescription() {
        return description;
    }

    /**
     * Checks whether the user has already
     * spoken to the NPC
     * @return true if user already spoke to NPC
     */
    public boolean hasSpoken() {
        return hasSpoken;
    }

    /**
     * The setter method for if
     * the user has spoken to the NPC.
     */

    public void setHasSpoken() {
        this.hasSpoken = true;
    }

    /**
     *Adds dialogue from the NPC
     *
     * @param section section of dialogue from data file
     */

    public void addDialogueSection(String section) {
        dialogue.add(section);
    }

    /**
     * Getter method for the dialogue section
     * @return dialogue
     */

    public ArrayList<String> getDialogueSections() {
        return dialogue;
    }

    /**
     *The speaking of NPC in each line of the dialogue
     * @return one line of dialogue
     */

    public String speak() {
        if (dialogue.isEmpty()) {
            return "";
        }
        return dialogue.remove(0);
    }

    /**
     * Offers an item/gift to the user
     * @return the gift/item
     */

    public Item offerItem() {
        return gift;
    }

    /**
     * Gives the item/gift to the user
     * @return the item
     */

    public Item giveItem() {
        if (gift != null) {
            TourStatus.getInstance().getCampus().getLocation("void").removeItem(gift);
            TourStatus.getInstance().addToBackpack(gift);
            return gift;
        }
        return null;
    }

    /**
     * Setter method for the gift/item
     * @param gift gift
     */

    public void setGift(Item gift) {
        this.gift = gift;
    }

    /**
     * The conversation between the user and the NPC.
     * NPC asks questions and user responds with numbers.
     * NPC can offer items or gifts that user can add to backpack.
     * Enjoyment points are added at the end of the conversation.
     *
     * @param input scanner for user's interaction
     * @param profile VisitorProfile used for enjoyment points
     * @return message with the conversation result
     */

    public String haveConversation(Scanner input, VisitorProfile profile) {
        int sectionIndex = 0;
        String npcDialogue = dialogue.get(sectionIndex);
        sectionIndex++;

        while (sectionIndex + 3 < dialogue.size()) {
            System.out.println(npcDialogue);

            String[] choices = dialogue.get(sectionIndex).split("\n");
            String[] numbers = dialogue.get(sectionIndex + 1).split("\n");
            String[] responses = dialogue.get(sectionIndex + 2).split("\n");
            String[] instructions = dialogue.get(sectionIndex + 3).split("\n");

            for (String choice : choices) {
                System.out.println(choice.trim());
            }
            int answer = -1;

            while (answer == -1) {
                System.out.println("Enter a choice: ");
                String choice = input.nextLine().trim();

                int i = 0;

                for (String number : numbers) {
                    if (choice.equals(number.trim())) {
                        answer = i;
                    }
                    i++;
                }
                if (answer == -1) {
                    System.out.println("Not a valid choice, try again.");
                }
            }

            npcDialogue = responses[answer].trim();

            if (instructions[answer].trim().equalsIgnoreCase("END")) {
                System.out.println(npcDialogue);
                profile.addEnjoyment(10);
                profile.addSpokenWithNPCs(getName());
                setHasSpoken();
                return "[Conversation has ended]";
            } else if (instructions[answer].trim().equalsIgnoreCase("CONTINUE")) {
                sectionIndex += 4;
            } else if (instructions[answer].trim().equalsIgnoreCase("GIVE")) {

                Item gift = giveItem();
                if (gift != null) {
                    System.out.println(npcDialogue);
                    System.out.println("[" + gift.getName() + " has been added to the backpack.]");
                }
                sectionIndex += 4;
                npcDialogue = "";

            } else {
                return "Conversation is invalid";
            }
        }
        return "Conversation ended";
    }

    /**
     * Tells the user if they enter the wrong NPC name
     * or at a wrong location.
     * @param npcName name of NPC
     * @return error message if check fails
     */

    public String checkNPC(String npcName, VisitorProfile profile) {
        if (!getName().equalsIgnoreCase(npcName)) {
            return "NPC is not at this location";
        }
        if (profile.hasSpokenWithNPCs(getName())) {
            return "You already spoke to " + getName();
        }
        return null;
    }
}
