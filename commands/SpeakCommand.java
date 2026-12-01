import java.util.Scanner;

/**
 * This class represents the speak command that will
 *  start a conversation between the NPC and user.
 *
 * @author Mariam Myers
 */

public class SpeakCommand implements UserInputCommand {
    private String npcName;
    private Scanner input;

    public SpeakCommand(String npcName, Scanner input) {
        this.npcName = npcName;
        this.input = input;
    }

    /**
     * Checks if an NPC is at the location or available to start
     * a conversation.
     * @return message of result of command
     */

    @Override
    public String carryOut() {
        TourStatus tour = TourStatus.getInstance();
        Location location = tour.getCurrentLocation();

        if (location == null || location.getNPC() == null) {
            return "An NPC is not here";
        }
        NPC npc = location.getNPC();

        String check = npc.checkNPC(npcName, tour.getProfile());
        if (check != null) {
            return check;
        }

        System.out.println(npc.getDescription());

        return npc.haveConversation(input, tour.getProfile());
    }
}
