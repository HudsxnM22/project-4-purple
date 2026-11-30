/** Participates in the event at the visitor's current location. */
public class EventCommand implements UserInputCommand {
    /** Creates a command to attend the current location's event. */
    public EventCommand() {}

    /**
     * Awards the event's points and returns its custom message.
     * @return the result message, or an error if there is no event here
     */
    @Override
    public String carryOut() {
        TourStatus tour = TourStatus.getInstance();
        CampusEvent event = tour.getCurrentLocation().getEvent();
        if (event == null || event.isExperienced()) {
            return "There is no event here.";
        }
        return event.participate(tour.getProfile(), );
    }
}
