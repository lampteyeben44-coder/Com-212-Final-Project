/*Final Project
* Ayaan, Eb, Sophia
*/
import java.io.*;

public class MainHelper implements Serializable{
    private static final long serialVersionUID = 3L;
    private IdeaList ideaList;
    private IdeaHeap ideaHeap;
    private StudentBST studentTree;
    private StudentArray studentArray;
    private  int nextIdeaNumber = 0;
	private int ideaNumber;


    //constructor to instantiate the main classes
    public MainHelper(){
        this.ideaNumber = nextIdeaNumber++;
        ideaList = new IdeaList();
        ideaHeap = new IdeaHeap();
        studentTree = new StudentBST();
        studentArray = new StudentArray();
    }

    //IdeaNumber method
    public int getIdeaNumber() {
		return ideaNumber;
	}

    //add new student to bst
    public void addStudent(Student student){
        studentTree.insert(student);
        studentArray.insert(student);
    }

    // look up student by ssn
    public Student LookUpStudentBySSN(int ssn){
        if(studentArray.search(ssn) == null){
            System.out.println("Student not found!");
            return null;
        }
        else{
        return studentArray.search(ssn);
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
        studentArray.search(idea.getSSN()).addIdea(idea);
        
        ideaNumber ++;
    }

    public Idea searchIdea(int ideaNumber){
        return ideaList.searchReturn(ideaNumber);
    }

    public void removeIdea(int ideaNumber){
        ideaList.searchRemove(ideaNumber);
    }

    //view best idea from IdeaHeap
    public void viwBestIdea(){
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
            System.out.println("Best idea sold successfully!");
        }
    }

    //NEED a savedatata and loaddata method to save and load the data from the files
    /*
    public void saveData(String fileName) throws IOException{
        try{
            FileOutputStream fileOut = new FileOutputStream(fileName);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(this);
            out.close();
            fileOut.close();
        } catch (IOException e) {
            System.out.println("There was an error when saving the data to " + fileName);
        }

    }

    public static MainHelper loadData(String fileName) throws IOException, ClassNotFoundException{
        try{
            FileInputStream fileIn = new FileInputStream(fileName);
            ObjectInputStream in = new ObjectInputStream(fileIn);
            MainHelper mainHelper = (MainHelper) in.readObject();
            in.close();
            fileIn.close();
            System.out.println("Data loaded from " + fileName);
            return mainHelper;
        } catch (IOException e) {
            System.out.println("There was an error when loading the data from " + fileName);
            return null;
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found when loading the data from " + fileName);
            return null;
        }
    } */

}