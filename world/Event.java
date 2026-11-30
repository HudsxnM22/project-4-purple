/** Shared name, description, and participation behavior for events. */
public abstract class Event {
    private String name;
    private String description;

    /**
     * Creates an event with a name and description.
     * @param n the event name
     * @param d the event description
     */
    public Event(String n, String d){
        this.name = n;
        this.description = d;
    }

    /**
     * Describes the event to the visitor.
     * @return the event name and description
     */
    public String describeEvent(){
        return name + "\n" +
                description + "\n";
    }

    /**
     * Carries out this event for the visitor.
     *
     * @param profile the visitor profile receiving the event's rewards
     * @param args
     * @return a message describing the result
     */
    public abstract String participate(VisitorProfile profile, String[] args);

    /**
     * Returns the event name.
     * @return the event name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the event name.
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the event description.
     * @return the event description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the event description.
     * @param description the new description
     */
    public void setDescription(String description) {
        this.description = description;
    }
}
