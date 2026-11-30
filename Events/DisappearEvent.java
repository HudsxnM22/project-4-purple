public class DisappearEvent extends Event {
    //Make it so it sends the item to the void location
    //take in item as arg -> add to void locations items that new item


    public DisappearEvent(String n, String d) {
        super(n, d);
    }

    public String participate(VisitorProfile vp, String[] args){
        String itemName = args[0];
        if(itemName == null){
            throw new IllegalArgumentException("Incorrect argument passed in as index 0.");
        }

        return "";
    }
}
