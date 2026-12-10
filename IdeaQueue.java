/*Final Project
 * Ayaan, Eb, Sophia
 */
import java.io.*;

public class IdeaQueue implements Serializable{
	private static final long serialVersionUID = 3L;
	private Idea[] ideaArray = new Idea[10];
	private int tail; //keeps track of the most recent idea added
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
		return ideaArray[(tail + 9) % 10];
	}

	// enqueue() method adds an element to the end of the array and when the array is full, it wraps around to the beginning of the array and writes over the oldest element
	public void enqueue(Idea x) {
		ideaArray[tail] = x;
		tail = (tail + 1) % 10;
		if (n < 10) {  // to make sure that even if the array is alrdy full and they keep adding, n stays at 10.
			n = n + 1;
		}
	}

	//printQueue() method prints elements in the queue from the most recent to the oldest
	public void printQueue() {
		if (isEmpty()) {
			System.out.println("The queue is empty.");
		} else {
			System.out.println("Ideas(Newest to Oldest):");
			for (int i = n; i > 0; i--) { 
				if (tail == 0){ //to make sure when tail is at 0, it wraps around to the end
					tail = 10;
					System.out.println("Idea Number: " + ideaArray[tail-1].getIdeaNumber() + ", Rating: " + ideaArray[tail-1].getIdeaRating() +" | " + ideaArray[tail-1].getDescription() );
				} else {
					System.out.println("Idea Number: " + ideaArray[tail-1].getIdeaNumber() + ", Rating: " + ideaArray[tail-1].getIdeaRating() +" | " + ideaArray[tail-1].getDescription() );
				}
				tail = tail - 1;	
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

