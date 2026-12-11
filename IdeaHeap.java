/*
This class implements a heap to store the top 511 ideas. The best idea is stored at the top/front, and can be called in constant time
The best idea can be deleted, or sold, putting the next best idea in its stead.
No more than 511 ideas can be added to the heap. If the user tries to do so, they will be informed that the heap is full.
*/
import java.io.*;

 public class IdeaHeap implements Serializable{
	private static final long serialVersionUID = 3L;
	// This implementation consists of an array of nodes, and an integer
	private Idea[] h; // Stores the nodes
	private int n; // Tracks how many nodes are being stored
	
	public IdeaHeap(){
		// Initialize both instance variables
		h = new Idea[511];
		n = 0;
	}
	 
	public boolean isEmptyHeap(){
		// An empty heap has no elements, simply return if n is zero.
		return n == 0;
	}

    public boolean isFull(){
        return n == 511;
    }
	 
	public Idea findBest(){
		// The minimum value is at the front, unless the heap has no elements
		if (n == 0){
			return null; // if empty, minimum value is null
		}
		return h[0];
	}
	 
	public boolean deleteBest(){
		// Check if n is less than or equal to 1, in which case it should be set to zero
		if (n == 0){
			return true;
		}
		else if (n <= 1){
			n = 0;
		}
		else{
			// Swap the front and back element, decrement n by 1
			int swap; // Used later to contain the child to swap with
			n--;
			Idea temp = h[n];
			h[n] = h[0];
			h[0] = temp;
			int i = 0; // Used to determine the current index of element being moved

			// Only continue looping if a child exists
			while (((2*i+1) < n)){
				swap = 2*i+1; // Start with the left child

				// If the right child exists and is better than the left child
				if ( (2*i+2) < n && h[2*i+2].getIdeaRating() > h[2*i+1].getIdeaRating()){
					swap = 2*i+2; // Swap with the right child instead of the left
				}

				// If the Idea being brought down is already better than the best child
				if (h[i].getIdeaRating() > h[swap].getIdeaRating()){
					break; // Stop the loop
				}

				// Otherwise, swap with the smaller child
				temp = h[swap];
				h[swap] = h[i];
				h[i] = temp;
				i = swap;
			}
		}
		return false;
	} 
	
	public void insert(Idea x){
		// If there are no elements in the heap, add at the first index
		if (n == 0){
			n++; // Increment by 1 when adding an idea
			h[0] = x;
		}

		// If there are elements, add the new element to the back
		else if (n < 511){
			h[n] = x; // Add to the end
			int i = n; // Keep track of the index
			n++; // Increment the number of elements by 1
			
			// As long as the index being checked is greater than zero and the idea rating is better than its parent
			while (i > 0 && h[i].getIdeaRating() > h[(i-1)/2].getIdeaRating()){
				h[i] = h[(i-1)/2]; // Swap the idea and the parent
				h[(i-1)/2] = x;
				i = (i-1)/2;
			}
		}
        else {
            System.out.println("Too many ideas in the database! Please sell one to make room");
        }
	}
}