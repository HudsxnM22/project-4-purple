/** A campus activity that awards regular and enjoyment points. */
public class CampusEvent extends Event {

    private String message;
    private int regularPoints;
    private int enjoymentPoints;
    private boolean hasExperienced = false;

    /**
     * Creates a campus activity with point rewards and a result message.
     * @param n the event name
     * @param d the event description
     * @param message the message displayed after participating
     * @param regularPoints the regular points awarded for participating
     * @param enjoymentPoints the enjoyment points awarded for participating
     */
    public CampusEvent(String n, String d, int regularPoints, int enjoymentPoints, String message) {
        super(n, d);
        this.message = message;
        this.regularPoints = regularPoints;
        this.enjoymentPoints = enjoymentPoints;
    }

    /**
     * Awards this event's points to the visitor.
     *
     * @param profile the visitor profile receiving the rewards
     * @param args
     * @return a message confirming participation
     */
    @Override
    public String participate(VisitorProfile profile, String[] args) {
        if (hasExperienced || profile.hasExperiencedEvent(getName())) {
            hasExperienced = true;
            return "You have already experienced this event.";
        }
        profile.addPoints(regularPoints);
        profile.addEnjoyment(enjoymentPoints);
        hasExperienced = true;
        profile.addExperiencedEvent(getName());
        return message;
    }

    /**
     * Returns the participation message.
     * @return the custom result message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Sets the participation message.
     * @param message the custom result message
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Returns the regular point reward.
     * @return the regular points awarded
     */
    public int getRegularPoints() {
        return regularPoints;
    }

    /**
     * Sets the regular point reward.
     * @param regularPoints the regular points to award
     */
    public void setRegularPoints(int regularPoints) {
        this.regularPoints = regularPoints;
    }

    /**
     * Returns the enjoyment point reward.
     * @return the enjoyment points awarded
     */
    public int getEnjoymentPoints() {
        return enjoymentPoints;
    }

    /**
     * Sets the enjoyment point reward.
     * @param enjoymentPoints the enjoyment points to award
     */
    public void setEnjoymentPoints(int enjoymentPoints) {
        this.enjoymentPoints = enjoymentPoints;
    }

    /**
     * Returns whether the visitor has already participated.
     * @return true if this event has been experienced
     */
    public boolean isExperienced() {
        return hasExperienced;
    }

    /**
     * Sets whether this event has been experienced.
     * @param experienced whether the visitor has already participated
     */
    public void setExperienced(boolean experienced) {
        this.hasExperienced = experienced;
    }
}
