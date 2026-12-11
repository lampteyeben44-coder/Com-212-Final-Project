//Final Project
 // Ayaan, Eb, Sophia
/*This class implements serializable so that its information can be stored and reused when
the program is restarted. It creates 3 instances. 1 array of type Idea, and 2 integer variables
To create an instance of this class, it takes No parameters and below is an example: 
IdeaQueue objectName = new IdeaQueue()
To call a method in this class follow this example: objectName.methodName() *some methods require parameters*
*/
import java.io.*;

public class IdeaQueue implements Serializable{
	private static final long serialVersionUID = 3L;
	private Idea[] ideaArray = new Idea[10];
	private int tail; //keeps track of next available index in the array to add a new element
	private int n; // keep track of number of elements in the array

	// constructor to instantiate the variables
	public IdeaQueue() {
		this.tail = 0;
		this.n = 0;
	}

	// isEmpty() method takes no parameter, but returns a boolean
	public boolean isEmpty() {
		return n == 0;
	}

	// newestIdea() method takes no parameter, but returns the Idea object which was most recently added
	public Idea newestIdea() {
		if (isEmpty()) {
			return null;
		}
		return ideaArray[(tail + ideaArray.length - 1) % ideaArray.length]; // returns the most recent idea added
	}

	// enqueue() method takes an Idea object as a parameter and adds it to the end of the array and when the array is full, it wraps around to the beginning of the array and writes over the oldest element. No return value
	public void enqueue(Idea x) {
		ideaArray[tail] = x;
		tail = (tail + 1) % ideaArray.length; // wraps around to the beginning of the array when it reaches the end
		if (n < ideaArray.length) {  // to make sure that even if the array is alrdy full and they keep adding
			n = n + 1;
		}
	}

	//printQueue() method prints takes no parameter. It printes Idea objects in the queue from the most recent to the oldest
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

	//getAverageScore() method takes no parameter, but returns a double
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

