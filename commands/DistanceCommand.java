/** Displays how far the visitor has toured campus and their resulting status. */
public class DistanceCommand implements UserInputCommand {
    /** Creates a distance command. */
    public DistanceCommand() {}

    /**
     * Carries out the command and returns its result.
     *
     * @return the visitor's tour distance and status
     */
    @Override
    public String carryOut() {
        int distance = TourStatus.getInstance().getProfile().getDistancePoints();
        return "Your tour distance is " + distance + " placing you at " + getStatus(distance) + " status!";
    }

    /**
     * Determines the visitor's status from their tour distance.
     *
     * @param distance the visitor's distance points
     * @return the status matching that distance
     */
    private String getStatus(int distance) {
        if (distance >= 20) {
            return "Eagle";
        } else if (distance >= 10) {
            return "Explorer";
        } else if (distance >= 5) {
            return "Wanderer";
        }
        return "Visitor";
    }
}
