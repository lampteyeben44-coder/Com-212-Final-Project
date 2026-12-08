/*Final Project
 * Ayaan, Eb, Sophia
 */
import java.io.*;

public class Idea implements Serializable{
	private static final long serialVersionUID = 3L;
	private int ideaNumber;
	private int submitterSSN;
	private String description;
	private int ideaRating;
	private Idea next;
	
	
	//constructor to instantiate the variables
	public Idea(int ideaNumber, int SSN, String desc, int rating) {
		this.ideaNumber = ideaNumber;
		submitterSSN = SSN;
		description = desc;
		ideaRating = rating;
		
	}
	
	//accessor and mutator methods
	public int getSSN() {
		return submitterSSN;
	}
	
	public void setSSN(int SSN) {
		submitterSSN = SSN;	
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String desc) {
		description = desc;
	}
	
	public int getIdeaRating() {
		return ideaRating;
	}
	
	public void setIdeaRating(int rating) {
		ideaRating = rating;
	}

	public Idea getNext() {
		return next;
	}
	public void setNext(Idea next) {
		this.next = next;
	}

	public int getIdeaNumber() {
		return ideaNumber;
	}
}
