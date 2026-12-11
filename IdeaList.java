/*
This class implements a linked list to store all ideas that the user inputs
This repository was implemented as a linked list to allow the storage of an indefinite number of ideas.
The user can add and delete ideas from the list, and search for an idea by its idea number
*/
import java.io.*;


public class IdeaList implements Serializable{
	// Create a pointer to the first value in the list, and a counter
	private static final long serialVersionUID = 3L;
	private Idea head;
	private int n;
	

	public IdeaList(){
		// Initialize both to create an empty list, one with no first idea and no elements
		head = null;
		n = 0;
	}
	

	public int length(){
		// Return the number of elements in the list, n
		return n;
	}


	public boolean isEmptyList(){
		// Return whether the list is empty, by checking if there exists a idea at head
		return head == null;
	}


	public Idea searchReturn(int ideanum){
		// Return a pointer to the idea with the corresponding ideanum
		Idea temp = head;
		while(temp != null){ // If the idea is not null, check if the ideanum is found
			if (temp.getIdeaNumber() == ideanum){
				return temp; // If ideanum found, return
			}
			temp = temp.getNext(); // Otherwise, increment to next idea
		}
		return null; // If not found or if head was null, return null
	}
	

	public Idea searchRemove(int ideanum){
		// Since we need to "hold on" to the parent idea, loop through by checking
		//   temp.getNext() rather than temp itself.
		
		Idea temp = head;
		if (head != null){ // If head is not null...
			if (head.getIdeaNumber() == ideanum){ // If head matches ideanum...
				n--; // Since removing, decrease n
				head = head.getNext(); // Set head to next
				temp.setNext(null); // ensure that temp no longer points to anything
				return temp;
			}
			while(temp.getNext() != null){ // Loop through the list, checking the next value
				if (temp.getNext().getIdeaNumber() == ideanum){
					n--; // Since removing, decrease n
					Idea next = temp.getNext(); // Get the next idea to return
					temp.setNext(next.getNext()); // Set temp.getNext() to the idea after next
					next.setNext(null); // ensure that next no longer points to anything
					return next;
				}
				temp = temp.getNext();
			}
		}
		return null; // If head is null or while is exited, return null
	}
	
	public void insert(Idea x){
		// Insert a idea at the front of the list by doing the following.
		
		x.setNext(head); // Have x point to the first element in the list
		head = x; // Change the head pointer to instead point to x
		n++; // Increment the number of elements in the list
		
	}
	
	public void printList(){
		System.out.println(n); // Print the size of the list first
		Idea temp = head;
		while(temp != null){ // Then loop through & print all idea ideanums in the list
			System.out.println(temp.getIdeaNumber());
			temp = temp.getNext();
		}
	}
}