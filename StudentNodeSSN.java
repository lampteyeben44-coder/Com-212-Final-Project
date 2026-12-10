/*Final Project
 * Ayaan, Eb, Sophia
 */
import java.io.*;

public class StudentNodeSSN implements Serializable{
	private static final long serialVersionUID = 3L;
	private String lastName;
	private String emailLogin;
	private int SSN;
	private int studentNumber;
	private StudentNodeSSN Right;
	private StudentNodeSSN Left;
	private IdeaQueue lastTenIdeas;
	
	//constructor
	public StudentNodeSSN(String lName, String email, int ssn, int studNum) {
		lastName = lName;
		emailLogin = email;
		SSN = ssn;
		studentNumber = studNum;
		lastTenIdeas = new IdeaQueue();
	}
	
	//mutator and accessor methods
	public String getLastName() {
		return lastName;
	}
	
	public void setLastName(String lName) {
		lastName = lName;
	}
	
	public String getEmailLogin() {
		return emailLogin;
	}
	
	public void setEmailLogin(String email) {
		emailLogin = email;
	}
	
	public int getSSN(){
		return SSN;
	}
	
	public void setSSN(int ssn) {
		SSN = ssn;
	}
	
	public int getStudentNumber() {
		return studentNumber;
	}
	
	public void setStudentNumber(int studNum) {
		studentNumber = studNum;
	}

	public StudentNodeSSN getRight() {
		return Right;
	}
	public void setRight(StudentNodeSSN next) {
		this.Right = next;
	}
	
	public StudentNodeSSN getLeft() {
		return Left;
	}
	public void setLeft(StudentNodeSSN next) {
		this.Left = next;
	}

	public void getIdeas(){
		lastTenIdeas.printQueue();
	}

	//getAverageScore method- divide rating from the 
	public double getAverageScore(){
		return lastTenIdeas.getAverageScore();
		}

	public void addIdea(Idea idea){
		lastTenIdeas.enqueue(idea);
	}
}
		

