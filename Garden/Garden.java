/**
 * Garden: Provided Class for CS1121 Multiple Object Interactions Lab
 * 
 * Used to Simulate a Garden Ecosystem with Bunnies and Produce
 * 
 * @author Jose Luis Martin Digon
 *
 */
public class Garden {
	
	//Every garden has an array of Produce, which are the crops in the garden
	private Produce[] crops; 
	
	public static void main(String[] args){
		//Your code in parts 2, 4, and 5 goes here!
		//REMEMBER NOT TO DELETE ANYTHING BETWEEN PARTS!
		Garden garden1 = new Garden(10);
		System.out.println(garden1);
		Produce produce1 = new Produce(2);
		Bunny bunny1 = new Bunny("Pumpkin");
		for(int i =0; i<garden1.getCrops().length ; i++){
			if (garden1.getCrop(i).getProduceName().compareTo(bunny1.getProduce())==0){
				bunny1.eat(garden1.getCrop(i));

			}
		}
		System.out.println(garden1);
		System.out.println(bunny1);
		Bunny bunny2 = new Bunny("Cucumber");
		for(int i =0; i<garden1.getCrops().length ; i++){
			if (garden1.getCrop(i).getProduceName().compareTo(bunny2.getProduce())==0){
				bunny2.eat(garden1.getCrop(i));
			}
		}
		System.out.println(garden1);
		System.out.println(bunny2);
		Garden garden2 = new Garden(5);
		System.out.println(garden2);
		for(int i =0; i<garden2.getCrops().length ; i++){
				bunny2.eat(garden2.getCrop(i));
			}
		System.out.println(garden2);
		System.out.println(bunny2);

		Garden garden3 = new Garden(8);
		System.out.println(garden3);
		Hummingbird bird1 = new Hummingbird("Sunflower");

		for(int i =0; i<garden3.getCrops().length ; i++){
			if (garden3.getCrop(i).getProduceName().compareTo(bird1.getFavflower())==0){
				bird1.pollinate(garden3.getCrop(i));
			}
			bird1.pollinate(garden3.getCrop(i));
		System.out.println(garden3);
		System.out.println(bird1);

		}


		}

	
	/**
	 * Constructor for a Garden object
	 * 
	 * @param numberOfCrops how many crops should the garden contain?
	 */
	public Garden(int numberOfCrops){
		//Set the size of the garden, now that we know it!
		crops = new Produce[numberOfCrops];
		//Generate all the Produce objects for the crops
		for (int i = 0; i < this.getCrops().length; i++){
			//What interesting thing does the line below do?
			crops[i] = new Produce((int)(Math.random() * 8));
		}
	}
	
	/**
	 * Get the array containing all of the Garden crops
	 * 
	 * @return the array of Produce objects representing the garden
	 */
	public Produce[] getCrops(){
		return this.crops;
	}
	
	/**
	 * Get a specific crop from the garden based on its position in the crop array
	 * 
	 * @param index the index of the crop array to obtain the element from
	 * @return the Produce object at the index in the array
	 */
	public Produce getCrop(int index){
		return this.crops[index];
	}
	
	/**
	 * Determine how many crops in the garden have been eaten
	 * 
	 * @return an integer representing how many crops were eaten
	 */
	public int getEatenCrops(){
		int eatenCounter = 0;
		for (int i = 0; i < this.getCrops().length; i++){
			if (this.getCrop(i).getProduceName().compareTo("EATEN") == 0){
				eatenCounter = eatenCounter + 1;
			}
		}
		return eatenCounter;
	}
	
	/**
	 * @Override for toString 
	 * 
	 * @return a listing of all the crops that are in the garden object
	 */
	public String toString(){
		String cropList = ""; 
		for (int i = 0; i < this.getCrops().length; i++){
			if (i == 0){
				cropList = this.getCrop(i).getProduceName();
			}
			else {
			cropList = cropList + ", " + this.getCrop(i) ;
			}
		}
				
		return "The garden contains: \n " + cropList;
	}

}
