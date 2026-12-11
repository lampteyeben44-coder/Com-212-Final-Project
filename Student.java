//Final Project
//Ayaan, Eb, Sophia
/*
This class is a node that implements serializable so that its information can be stored and reused when
the program is restarted. It creates several instances, some with type int, String, and classes like itself
and IdeaQueue. To create an instance of this class, it takes 4 parameter and below is an example: 
Student objectName = new Student(String a, String b, int c, int d)
To call a method in this class follow this example: objectName.methodName() *some methods require parameters*
*/

import java.io.*;

public class Student implements Serializable{
	private static final long serialVersionUID = 3L;
	private String lastName;
	private String emailLogin;
	private int SSN;
	private int studentNumber;
	private Student Right;
	private Student Left;
	private Student SSNRight;
	private Student SSNLeft;
	private IdeaQueue lastTenIdeas;
	
	//constructor for creating an object of Student class
	public Student(String lName, String email, int ssn, int studNum) {
		lastName = lName;
		emailLogin = email;
		SSN = ssn;
		studentNumber = studNum;
		lastTenIdeas = new IdeaQueue();
	}
	
	/*mutator and accessor methods or setter and getter methods
	to set and get values*/
	//getLastName() method takes no parameter, but returns a String
	public String getLastName() {
		return lastName;
	}
	
	//setLastName() method takes a String parameter and has no return value
	public void setLastName(String lName) {
		lastName = lName;
	}
	
	//getEmailLogin() method takes no parameter, but returns a String
	public String getEmailLogin() {
		return emailLogin;
	}
	
	//setEmailLogin() method takes a String parameter and has no return value
	public void setEmailLogin(String email) {
		emailLogin = email;
	}
	
	//getSSN() method takes no parameter, but returns an integer
	public int getSSN(){
		return SSN;
	}
	
	//setSSN() method takes an int parameter and has no return value
	public void setSSN(int ssn) {
		SSN = ssn;
	}
	
	//getStudentNumber() method takes no parameter, but returns an integer
	public int getStudentNumber() {
		return studentNumber;
	}
	
	//setStudentNumber() method takes in an int parameter and has no return value
	public void setStudentNumber(int studNum) {
		studentNumber = studNum;
	}

	/*Right and Left are pointers for the StudentBST class and
	SSNRight and SSNLeft are pointers for SSNBST class*/ 
	//getRight() method takes no parameter, but returns a Student pointer 
	public Student getRight() {
		return Right;
	}

	//setRight() method takes a Student object but has no reutrn value
	public void setRight(Student next) {
		this.Right = next;
	}
	
	//getLeft() method takes no parameter, but returns a Student pointer
	public Student getLeft() {
		return Left;
	}

	//setLeft() method takes a Student object, but has no return value
	public void setLeft(Student next) {
		this.Left = next;
	}

	//getSSNRight() method takes no parameter, but returns a Student pointer 
	public Student getSSNRight() {
		return SSNRight;
	}

	//setSSNRight() method takes a Student object, but has no return value
	public void setSSNRight(Student next) {
		this.SSNRight = next;
	}
	//getSSNLeft()method takes no parameter, but returns a Student pointer
	public Student getSSNLeft() {
		return SSNLeft;
	}

	//setSSNLeft() method takes a Student object, but has no return value
	public void setSSNLeft(Student next) {
		this.SSNLeft = next;
	}

	//getIdeas method takes no parameter, but prints the last ten ideas of a student from newest to oldest
	public void getIdeas(){
		lastTenIdeas.printQueue();
	}

	//addIdea() method takes an idea object and adds it to a student's idea
	public void addIdea(Idea idea){
		lastTenIdeas.enqueue(idea);
	}

	//getAverageScore() method takes no parameter, but returns a double 
	public double getAverageScore(){
		return lastTenIdeas.getAverageScore();
		}
}
		

