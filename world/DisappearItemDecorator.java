/**
 * Decorator: Disappear.
 */
public class DisappearItemDecorator extends ItemDecorator {
    public DisappearItemDecorator(Item decoratedItem, String command, String response) {
        super(decoratedItem, command, response);

    }

    /**
     * Returns null to emulate deleting the item.
     *
     * @param tour the current tour status
     * @return null as the item is being destroyed.
     */
    @Override
    public Item use(TourStatus tour) {
        return null;
    }
}
