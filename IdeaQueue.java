/*Final Project
 * Ayaan, Eb, Sophia
 */

public class IdeaQueue {
	private Idea[] ideaArray = new Idea[10];
	private int front;
	private int n; // keep track of number of elements in the array

	// constructor
	public IdeaQueue() {
		this.front = 0;
		this.n = 0;
	}

	// isEmpty() method
	public boolean isEmpty() {
		return n == 0;
	}

	// front() method returns the element in front
	public Idea front() {
		return ideaArray[front];
	}

	// enqueue() method adds an element to the end of the array
	public void enqueue(Idea x) {
		int tail = (front + n) % 100;
		ideaArray[tail] = x;
		n = n + 1;
	}

	// dequeue() removes and returns the element in front
	public Idea dequeue() {
		Idea temp = ideaArray[front];
		front = (front + 1) % 100;
		n = n - 1;
		return temp;
	}

	

}
