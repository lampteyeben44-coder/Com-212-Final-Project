/*Final Project
* Ayaan, Eb, Sophia
*/
import java.io.*;

public class MainHelper implements Serializable{
    private static final long serialVersionUID = 3L;
    private IdeaList ideaList;
    private IdeaHeap ideaHeap;
    private StudentBST studentTree;
    private SSNBST studentSSNTree = new SSNBST();
    private  int nextIdeaNumber = 1;
	private int ideaNumber;


    //constructor to instantiate the main classes
    public MainHelper(){
        ideaList = new IdeaList();
        ideaHeap = new IdeaHeap();
        studentTree = new StudentBST();
        studentSSNTree = new SSNBST();
    }

    //IdeaNumber method
    public int getIdeaNumber() {
        this.ideaNumber = nextIdeaNumber++;
		return ideaNumber;
	}

    //add new student to bst
    public void addStudent(Student student){
        studentTree.insert(student);
        studentSSNTree.insert(student);
    }

    // look up student by ssn
    public Student LookUpStudentBySSN(int ssn){
        if(studentSSNTree.search(ssn) == null){
            System.out.println("Student not found!");
            return null;
        }
        else{
        return studentSSNTree.search(ssn);
        }
    }

    //modify student last name 
    public void modifyStudentLastName( Student student, String newLastName){
        student.setLastName(newLastName);
    }

    //modify student email login
    public void modifyStudentEmailLogin( Student student, String newEmailLogin){
        student.setEmailLogin(newEmailLogin);
    }

    //delete student record by ssn
    public void deleteStudentFromSSNTree(int ssn){
        studentSSNTree.delete(ssn);
    }

    //look up student email by student number
    public String LookUpStudentEmail(int studentNumber){
        Student student = studentTree.search(studentNumber);
        if(student != null){
            return student.getEmailLogin();
        }
        else{
            System.out.println("Student not found!");
            return null;
        }
    }

    //print all students records sorted by student number
    public void printAllStudentsRecords(){
        studentTree.traverse();
    }

    //delete student by student Number
    public void deleteStudentFromBST(int studentNumber){
        studentTree.delete(studentNumber);
    }

    //deletestudent from both trees
    public void deleteStudentRecord(int ssn, int studentNumber){
        studentSSNTree.delete(ssn);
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
        studentSSNTree.search(idea.getSSN()).addIdea(idea);
    }

    public Idea searchIdea(int ideaNumber){
        return ideaList.searchReturn(ideaNumber);
    }

    public void removeIdea(int ideaNumber){
        ideaList.searchRemove(ideaNumber);
    }

    //view best idea from IdeaHeap
    public void viewBestIdea(){
        Idea best = ideaHeap.findBest();
        if (best != null){
            System.out.println("Idea #: "+ best.getIdeaNumber() + "\nRating: " + best.getIdeaRating() + "\nSubmitter SSN: " + best.getSSN() + "\nDescription: " + best.getDescription());
        }
        else {
            System.out.println("No ideas stored!");
        }
    }

    //sell best idea from IdeaHeap
    public void sellBestIdea(){
        boolean isEmpty = ideaHeap.deleteBest();
        
        if (isEmpty){
            System.out.println("No ideas to sell!");
        }
        else {
            System.out.println("BEST IDEA SOLD SUCCESSFULLY!");
        }
    }
}