/**
 * Creates some hummingbirds
 * @author Jose Luis Martin Digon
 */

public class Hummingbird {
    private String favflower;
    private int totalpower;

    /**
     * Basic constructor no parameters
     */
    public Hummingbird() {
        favflower = "Tulip";
        totalpower = 0;
    }

    /**
     * Constructor that takes in favorite produce
     *
     * @param favflower
     */
    public Hummingbird(String favflower) {
        this.favflower = favflower;
        totalpower = 0;
    }
    /**
     * Gets produce
     * @return favorite produce
     */
    public String getFavflower(){
        return favflower;
    }

    /**
     * gets amount ate
     * @return amount ate
     */
    public int getTotalpower(){
        return totalpower;
    }

    /**
     * sets the fav flower
     */
    public void setFavflower(){
        this.favflower=favflower;
    }

    /**
     * the to string method that sets the produce and amount ate together
     * @return the to string
     */
    public String toString(){
        return "The bunny's favorite flower is "+ favflower+" it has  "+totalpower + " pollination power right now.";
    }
    public void pollinate(Produce produce1){
        if(produce1.getIsPollinated() == false){
            produce1.setIsPollinated(true);
            totalpower=totalpower+10;
        }
    }
}