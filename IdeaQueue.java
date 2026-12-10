/*Final Project
 * Ayaan, Eb, Sophia
 */
import java.io.*;

public class IdeaQueue implements Serializable{
	private static final long serialVersionUID = 3L;
	private Idea[] ideaArray = new Idea[10];
	private int tail; //keeps track of next available index in the array to add a new element
	private int n; // keep track of number of elements in the array

	// constructor
	public IdeaQueue() {
		this.tail = 0;
		this.n = 0;
	}

	// isEmpty() method
	public boolean isEmpty() {
		return n == 0;
	}

	// newestIdea() method returns the element at the tail which is the most recent idea added
	public Idea newestIdea() {
		if (isEmpty()) {
			return null;
		}
		return ideaArray[(tail + ideaArray.length - 1) % ideaArray.length]; // returns the most recent idea added
	}

	// enqueue() method adds an element to the end of the array and when the array is full, it wraps around to the beginning of the array and writes over the oldest element
	public void enqueue(Idea x) {
		ideaArray[tail] = x;
		tail = (tail + 1) % ideaArray.length; // wraps around to the beginning of the array when it reaches the end
		if (n < ideaArray.length) {  // to make sure that even if the array is alrdy full and they keep adding
			n = n + 1;
		}
	}

	//printQueue() method prints elements in the queue from the most recent to the oldest
	public void printQueue() {
		if (isEmpty()) {
			System.out.println("The queue is empty.");
		} else {
            System.out.println("\t\tIDEAS(NEWEST TO OLDEST)");
            System.out.println("\t\t======================\n");
			//use a counter variable instead of modifying tail itself
			int temp = (tail + ideaArray.length -1) % ideaArray.length; 
			for (int i = 0; i < n; i++) { 
				Idea current = ideaArray[temp];
				System.out.println("Idea Number: " + current.getIdeaNumber() + ", Rating: " + current.getIdeaRating() +" | " + current.getDescription() );
				temp = (temp + ideaArray.length -1) % ideaArray.length;		
			}
		}
	}

	//avegraeRating method
	public double getAverageScore(){
		double total = 0;
		
		for (int i = 0; i < 10; i++){
			if (ideaArray[i] != null){
				total = total + ideaArray[i].getIdeaRating();
			}
		}
		if (n == 0){
			return 0;
		}
		else{
			return total / n;

		}
	}
}

