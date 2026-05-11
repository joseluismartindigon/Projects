/**
 * Produce:  Class for CS1121 Multiple Object Interactions Lab
 * 
 * Used to Create Produce that populate the Garden ecosystem and are eaten by Bunnies
 * 
 * @author Jose Luis Martin Digon
 *
 */
public class Produce {
	//The name of a specific produce item
	private String produceName;
	//True or False value for if the Produce object has been eaten or not
	private boolean isEaten;
	private boolean isPollinated;
	
	/**
	 * Constructor to create a new Produce Object
	 * 
	 * @param produceType an integer which is used to determine the name of the produce created
	 */
	public Produce(int produceType){
		isEaten = false;
		switch(produceType){
		case 0: this.produceName = "Rose"; break;
		case 1: this.produceName = "Tulip"; break;
		case 2: this.produceName = "Sunflower"; break;
		case 3: this.produceName = "Peony"; break;
		case 4: this.produceName = "Lily"; break;
		case 5: this.produceName = "Daisy"; break;
		case 6: this.produceName = "Orchids"; break;
		default: this.produceName = "Mystery Flower"; break;
		}
	}
	
	/**
	 * Get the type of produce this Produce object is 
	 * 
	 * @return the name of the type of produce
	 */
	public String getProduceName(){
		return this.produceName;
	}
	
	/**
	 * Get whether or not this Produce has been eaten
	 * 
	 * @return a boolean value representing if the produce item was eaten
	 */
	public boolean getIsEaten(){
		return this.isEaten;
	}
	
	/**
	 * Change whether or not this produce object has been eaten
	 * When the object is eaten, also changes its name to EATEN for easy printing
	 * 
	 * @param isEaten Should be true if the produce was eaten.
	 */
	public void setIsEaten(boolean isEaten) {
		this.isEaten = isEaten;
		if (isEaten) {
			this.produceName = "EATEN";
		}
	}
	public boolean getIsPollinated(){return this.isPollinated;}
	public void setIsPollinated(boolean isPollinated){
		this.isPollinated=isPollinated;
		if (isPollinated){
			this.produceName="POLLINATED";
		}
	}

	
	/**
	 * @Override for toString
	 * 
	 * @return String with the name of the type of Produce
	 */
	public String toString(){
			return this.produceName;
	}

}
