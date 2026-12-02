/** Holds one item's parsed command line: its command, action type, action argument, and response. */
public class ItemActionDTO {
    private String command;
    private String actionType;
    private String actionArg;
    private String response;

    /**
     * Creates a parsed item action.
     *
     * @param command the typed command name
     * @param actionType the effect to apply"Transform", "Disappear", "Teleport", or null
     * @param actionArg the effect's argument the item name to transform into, or null if unused
     * @param response the message shown when the command is used
     */
    public ItemActionDTO(String command, String actionType, String actionArg, String response) {
        this.command = command;
        this.actionType = actionType;
        this.actionArg = actionArg;
        this.response = response;
    }

    /**
     * Returns the typed command name.
     * @return the command name
     */
    public String getCommand() {
        return command;
    }

    /**
     * Returns the effect to apply.
     * @return the action type, or null if this action has no effect
     */
    public String getActionType() {
        return actionType;
    }

    /**
     * Returns the effect's argument.
     * @return the action argument, or null if unused
     */
    public String getActionArg() {
        return actionArg;
    }

    /**
     * Returns the message shown when the command is used.
     * @return the response message
     */
    public String getResponse() {
        return response;
    }
}
