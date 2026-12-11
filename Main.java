/*Final Project
* Ayaan, Eb, Sophia
*/
import java.io.*;
import java.util.*;
public class Main{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        MainHelper mainHelper = new MainHelper();
        System.out.println("Welcome to the Student and Idea Management System!");
        
        // Load data from file if it exists
        if(new File("Data.ser").exists() && new File("Data.ser").length() > 0){
            System.out.println("Loading data from file...");
            try{
                FileInputStream fileIn = new FileInputStream("Data.ser");
                ObjectInputStream inStream = new ObjectInputStream(fileIn);
                mainHelper = (MainHelper) inStream.readObject();
                inStream.close();
                fileIn.close();
                System.out.println("Object has been deserialized");
                //mainHelper.loadData("data.ser");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
        } else {
            System.out.println("No existing data found. Starting with empty records.");
        }
        boolean running = true;
        while(running){
            System.out.println("\n==================================================================");
            System.out.println("\t\t\tMAIN MENU");
            System.out.println("==================================================================");
            System.out.println("1. Add new student\n2. Look Up Student by SSN(View/Edit/Delete)\n3. Look Up Student Email by Student Number\n4. Print All Students Records(Sorted by Student Number)\n5. Submit a new idea\n6. See best idea for sale\n7. Sell best idea\n8. Search for idea by idea number\n9. Delete an idea from the idea repository\n10. Save and quit the program");
            System.out.println("\nPlease enter your choice(1-10), then press enter: ");
            try{
                int choice = in.nextInt();
                switch(choice){
                    case 1:
                        handleAddStudent(in, mainHelper);
                        break;
                    case 2:
                        handleLookUpStudentBySSN(in, mainHelper);
                        break;
                    case 3:
                        handleLookUpStudentEmail(in, mainHelper);
                        break;
                    case 4:
                        handlePrintAllStudentsRecords(mainHelper);
                        break;
                    case 5:
                        handleSubmitNewIdea(in, mainHelper);
                        break;
                    case 6:
                        handleViewBestIdea(mainHelper);
                        break;
                    case 7:
                        handleSellBestIdea(mainHelper);
                        break;
                    case 8:
                        handleSearchIdea(in, mainHelper);
                        break;
                    case 9:
                        handleDeleteIdeaFromRepository(in, mainHelper);
                        break;
                    case 10:
                        System.out.println("Saving and quitting the program...");
                        try{
                            FileOutputStream fileOut = new FileOutputStream("Data.ser");
                            ObjectOutputStream outStream = new ObjectOutputStream(fileOut);
                            outStream.writeObject(mainHelper);
                            outStream.close();
                            fileOut.close();
                            System.out.println("Object has been serialized");
                            //mainHelper.saveData("data.ser");
                            //System.out.println("Data has been saved successfully!");
                        } catch (IOException e) {
                            System.out.println("Error saving data: " + e.getMessage());
                        }
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                    }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 10.");
                in.next(); // Clear the invalid input
        }
    }
    }

    //methods to handle the methods in MainHelper.java
    //handleAddStudent,
    public static void handleAddStudent(Scanner in, MainHelper mainHelper) {
        System.out.println("\n==================================================================");
        System.out.println("\t\t\tADD NEW STUDENT");
        System.out.println("==================================================================\n");
        System.out.println("Enter student last name: ");
        String lastName = in.next();
        System.out.println("Enter student email login: ");
        String emailLogin = in.next();
        System.out.println("Enter student SSN: ");
        int ssn = in.nextInt();
        while(String.valueOf(ssn).length() != 4){
            System.out.println("SSN must be 4 digits. Please enter a valid SSN: ");
            ssn = in.nextInt();
        }
        System.out.println("Enter student number: ");
        int studentNumber = in.nextInt();
        while(String.valueOf(studentNumber).length() != 4){
            System.out.println("Student number must be 4 digits. Please enter a valid student number: ");
            studentNumber = in.nextInt();
        }
        Student student = new Student(lastName, emailLogin, ssn, studentNumber);
        mainHelper.addStudent(student);   
    } 

    //handleLookUpStudentBySSN, 
    public static void handleLookUpStudentBySSN(Scanner in, MainHelper mainHelper) {
        System.out.println("\n==================================================================");
        System.out.println("\t\t\tLOOK UP STUDENT BY SSN");
        System.out.println("==================================================================\n");
        System.out.println("Enter student SSN: ");
        int ssn = in.nextInt();
        Student student = mainHelper.LookUpStudentBySSN(ssn);
        if(student != null){
            boolean going = true;
            while(going){
                System.out.println("\n==================================================================");
                System.out.println("\t\t\tSTUDENT");
                System.out.println("==================================================================");
                System.out.println("Last name: " + student.getLastName() + "\nEmail login name: " + student.getEmailLogin() + "\nSSN: " + student.getSSN() + "\nAvg Rating: " + student.getAverageScore());
                System.out.println("\n1. Edit student last name\n2. Edit student email login\n3. View student last ten ideas\n4. Delete student record\n5. Return to main menu");
                System.out.println("\nPlease enter your choice(1-5), then press enter: ");
                try {
                    int choice = in.nextInt();
                    switch(choice){
                        case 1:
                            System.out.println("\n==================================================================");
                            System.out.println("\t\t\tEDIT LAST NAME");
                            System.out.println("==================================================================\n");
                            System.out.println("Enter new last name: ");
                            String newLastName = in.next();
                            mainHelper.modifyStudentLastName(student, newLastName);
                            break;
                        case 2:
                            System.out.println("\n==================================================================");
                            System.out.println("\t\t\tEDIT EMAIL LOGIN");
                            System.out.println("==================================================================\n");
                            System.out.println("Enter new email login: ");
                            String newEmailLogin = in.next();
                            mainHelper.modifyStudentEmailLogin(student, newEmailLogin);
                            break;
                        case 3:
                            mainHelper.viewStudentLastTenIdeas(student.getStudentNumber());
                            break;
                        case 4:
                            mainHelper.deleteStudentFromSSNTree(student.getSSN());
                            mainHelper.deleteStudentFromBST(student.getStudentNumber());
                            System.out.println("Student record deleted.");
                            going = false;
                            break;
                        case 5:
                            going = false;
                            break;
                        default:
                            System.out.println("Invalid choice. Please try again.");
                        }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a number between 1 and 3.");
                    in.next(); // Clear the invalid input
                }
            }
        }
    }

    //handleLookUpStudentEmail,
    public static void handleLookUpStudentEmail(Scanner in, MainHelper mainHelper) {
        System.out.println("\n==================================================================");
        System.out.println("\t  LOOK UP STUDENT EMAIL BY STUDENT NUMBER");
        System.out.println("==================================================================\n");
        System.out.println("Enter student number: ");
        int studentNumber = in.nextInt();
        String emailLogin = mainHelper.LookUpStudentEmail(studentNumber);
        if(emailLogin != null){
            System.out.println("Student email login name: " + emailLogin);
        }
    } 

    //handlePrintAllStudentsRecords
    public static void handlePrintAllStudentsRecords(MainHelper mainHelper) {
        System.out.println("========================================================================================================");
        System.out.println("\t\t\t\tALL STUDENTS RECORDS");
        System.out.println("========================================================================================================");
        System.out.println("--------------------------------------------------------------------------------------------------------");
        mainHelper.printAllStudentsRecords();
    }

    //handleSubmitNewIdea
    public static void handleSubmitNewIdea(Scanner in, MainHelper mainHelper) {
        System.out.println("==================================================================");
        System.out.println("\t\t\tSUBMIT NEW IDEA");
        System.out.println("==================================================================\n");
        System.out.println("Enter submitter SSN: ");
        int ssn = in.nextInt();
        if(mainHelper.LookUpStudentBySSN(ssn) == null){
            System.out.println("Please add the student first.");
            return;
        }
        System.out.println("Enter idea description(20-100 characters): ");
        in.nextLine();
        String description = in.nextLine();
        while(description.length() < 20 || description.length() > 100){
            System.out.println("Description must be between 20 and 100 characters. Please enter a valid description: ");
            description = in.nextLine();
        }
        System.out.println("Enter idea rating: ");
        int ideaRating = in.nextInt();
        while(ideaRating < 0 || ideaRating > 100){
            System.out.println("Idea rating must be between 0 and 100. Please enter a valid rating: ");
            ideaRating = in.nextInt();
        }
        Idea idea = new Idea(mainHelper.getIdeaNumber(), ssn, description, ideaRating);
        mainHelper.submitNewIdea(idea);
    }

    //handleViewBestIdea
    public static void handleViewBestIdea(MainHelper mainHelper) {
        System.out.println("\n\t\t\t==================");
        System.out.println("\t\t\tBEST IDEA FOR SALE");
        System.out.println("\t\t\t==================\n");
        mainHelper.viewBestIdea();
    }

    //handleSellBestIdea
    public static void handleSellBestIdea(MainHelper mainHelper){
        System.out.println("==================================================================");
        System.out.println("\t\t\tSELL BEST IDEA");
        System.out.println("==================================================================");
        mainHelper.sellBestIdea();
    }

    //handleSearchIdea
    public static void handleSearchIdea(Scanner in, MainHelper mainHelper) {
        System.out.println("\n\t\t==============================");
        System.out.println("\t\tSEARCH FOR IDEA BY IDEA NUMBER");
        System.out.println("\t\t==============================\n");
        System.out.println("Enter idea number: ");
        int ideaNumber = in.nextInt();
        Idea idea = mainHelper.searchIdea(ideaNumber);
        if(idea != null){
            System.out.println("\n==================================================================");
            System.out.println("\t\t\tIDEA");
            System.out.println("==================================================================");
            System.out.println("Idea number: " + idea.getIdeaNumber() + "\nSubmitter SSN: " + idea.getSSN() + "\nDescription: " + idea.getDescription() + "\nRating: " + idea.getIdeaRating());
        }
    }

    //handleDeleteIdeaFromRepository 
    public static void handleDeleteIdeaFromRepository(Scanner in, MainHelper mainHelper) {
        System.out.println("\n==================================================================");
        System.out.println("\t\tDELETE IDEA FROM REPOSITORY");
        System.out.println("==================================================================\n");
        System.out.println("Enter idea number: ");
        int ideaNumber = in.nextInt();
        mainHelper.removeIdea(ideaNumber);
        System.out.println("Idea with idea number " + ideaNumber + " has been deleted from the repository.");
    }    
}

