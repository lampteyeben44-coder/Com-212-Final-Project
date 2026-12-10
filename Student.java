/*Final Project
 * Ayaan, Eb, Sophia
 */
<<<<<<< HEAD

import java.io.Serializable;
=======
import java.io.*;
>>>>>>> 64b353e786d208d6227b9474d1d82b4392f30c6d
public class Student implements Serializable{
	private static final long serialVersionUID = 3L;
	private String lastName;
	private String emailLogin;
	private int SSN;
	private int studentNumber;
	private Student Right;
	private Student Left;
	private IdeaQueue lastTenIdeas;
	
	//constructor
	public Student(String lName, String email, int ssn, int studNum) {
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

	public Student getRight() {
		return Right;
	}
	public void setRight(Student next) {
		this.Right = next;
	}
	
	public Student getLeft() {
		return Left;
	}
	public void setLeft(Student next) {
		this.Left = next;
	}

	public void getIdeas(){
		lastTenIdeas.printQueue();
	}

	//getAverageScore method- divide rating from the 
	public double getAverageScore(){
		return lastTenIdeas.getAverageScore();
		}
<<<<<<< HEAD
	
=======

>>>>>>> 64b353e786d208d6227b9474d1d82b4392f30c6d
	public void addIdea(Idea idea){
		lastTenIdeas.enqueue(idea);
	}
}
		

