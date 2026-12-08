/*Final Project
* Ayaan, Eb, Sophia
*/
import java.io.*;

public class MainHelper implements Serializable{
    private static final long serialVersionUID = 3L;
    private IdeaList ideaList;
    private IdeaHeap ideaHeap;
    private StudentBST studentTree;
    private  int nextIdeaNumber = 0;
	private int ideaNumber;


    //constructor to instantiate the main classes
    public MainHelper(){
        this.ideaNumber = nextIdeaNumber++;
    }

    //IdeaNumber method
    public int getIdeaNumber() {
		return ideaNumber;
	}

    //add new student to bst
    public void addStudent(Student student){
        studentTree.insert(student);
    }



    // look up student by ssn
    public Student LookUpStudentBySSN(int ssn){
        if(studentTree.search(ssn) == null){
            System.out.println("Student not found");
            return null;
        }
        else{
        return studentTree.search(ssn);
        }
    }
 
    //look up student email by student number
    public String LookUpStudentEmail(int studentNumber){
        Student student = studentTree.search(studentNumber);//NEED TO ADD A SEARCH METHOD THAT SEARCHES BY STUDENT NUMBER INSTEAD OF SSN
        if(student != null){
            return student.getEmailLogin();
        }
        else{
            System.out.println("Student not found");
            return null;
        }
    }

    //print all students records sorted by student number
    public void printAllStudentsRecords(){
        studentTree.traverse();
    }

    //delete student by student Number
    public void deleteStudent(int studentNumber){
        studentTree.delete(studentNumber);
    }

    //view student last ten ideas
    public void viewStudentLastTenIdeas(int studentNumber){
        Student student = studentTree.search(studentNumber);
        if (student != null) {
            student.getIdeas();
        }
    }

    //sumit new idea to idea list and heap
    public void submitNewIdea(Idea idea){
        ideaList.insert(idea);
        ideaHeap.insert(idea);
    }

    //view best idea from IdeaHeap
    public void viwBestIdea(){
        Idea best = ideaHeap.findBest();
        System.out.println("Idea #: "+ best.getIdeaNumber() + "\nRating: " + best.getIdeaRating() + "\nSubmitter SSN: " + best.getSSN() + "\nDescription: " + best.getDescription());
    }

    //sell best idea from IdeaHeap
    public void sellBestIdea(){
        ideaHeap.deleteBest();
        System.out.println("Best idea sold successfully!");
    }

}