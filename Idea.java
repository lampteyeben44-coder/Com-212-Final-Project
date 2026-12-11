//Final Project
 // Ayaan, Eb, Sophia
 /*
This class is a node that implements serializable so that its information can be stored and reused when
the program is restarted. It creates several instances, some with type int, String, and classes like itself. 
To create an instance of this class, it takes 4 parameter and below is an example: 
Idea objectName = new Idea(int a, int b, String c, int d)
To call a method in this class follow this example: objectName.methodName() *some methods require parameters*
*/
import java.io.*;

public class Idea implements Serializable{
	private static final long serialVersionUID = 3L;
	private int ideaNumber;
	private int submitterSSN;
	private String description;
	private int ideaRating;
	private Idea next;
	
	//constructor to instantiate the variables. It takes 4 parameters
	public Idea(int ideaNumber, int SSN, String desc, int rating) {
		this.ideaNumber = ideaNumber;
		submitterSSN = SSN;
		description = desc;
		ideaRating = rating;
	}
	
	/*mutator and accessor methods or setter and getter methods
	to set and get values*/
	//getSSN() takes no parameter, but reutrns an integer
	public int getSSN() {
		return submitterSSN;
	}
	
	//setSSN() method takes an int as a parameter, but has no return value
	public void setSSN(int SSN) {
		submitterSSN = SSN;	
	}
	
	//getDescription() method takes no parameter, but returns a String
	public String getDescription() {
		return description;
	}
	
	//setDescription() method takes a String as a parameter, and has no return value
	public void setDescription(String desc) {
		description = desc;
	}
	
	//getIdeaRating() method takes no parameter, but returns an integer
	public int getIdeaRating() {
		return ideaRating;
	}
	
	//setIdeaRating() method takes an int as a parameter, but has no return value
	public void setIdeaRating(int rating) {
		ideaRating = rating;
	}

	//getNext() method takes no parameter, but returns an Idea pointer
	public Idea getNext() {
		return next;
	}

	//setNext() method takes an Idea pointer as a parameter, but has no return value
	public void setNext(Idea next) {
		this.next = next;
	}

	//getIdeaNumber() method takes no parameter, but returns an int
	public int getIdeaNumber() {
		return ideaNumber;
	}
}
