/**
 * Bunny constructor
 * @author Jose Luis Martin Digon
 */

public class Bunny {

    private String produce;
    private int amountAte;

    /**
     * Basic constructor no parameters
     */
    public Bunny(){
        produce = "carrot";
        amountAte = 0;
    }

    /**
     * Constructor that takes in favorite produce
     * @param produce
     */
    public Bunny(String produce){
        this.produce = produce;
        amountAte = 0;
    }

    /**
     * Gets produce
     * @return favorite produce
     */
    public String getProduce(){
        return produce;
    }

    /**
     * gets amount ate
     * @return amount ate
     */
    public int getAmountAte(){
        return amountAte;
    }

    /**
     * sets the amount ate
     */
    public void setProduce(){
        this.amountAte=amountAte;
    }

    /**
     * the to string method that sets the produce and amount ate together
     * @return the to string
     */
    public String toString(){
        return "The bunny's favorite produce is "+ produce+" it has ate "+amountAte + " of these.";
    }

    /**
     * eat method adds amount ate together
     * @param produce1 the produce object
     */
    public void eat(Produce produce1){
        if(produce1.getIsEaten() == false){
            produce1.setIsEaten(true);
            amountAte++;

        }
    }

}
