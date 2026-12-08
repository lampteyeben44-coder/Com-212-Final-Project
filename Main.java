/*Final Project
* Ayaan, Eb, Sophia
*/
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //StudentBST studentTree = new StudentBST();
        //IdeaHeap ideaHeap = new IdeaHeap();
        //IdeaList ideaList = new IdeaList();

        System.out.println("Welcome to the Student and Idea Management System!");

        System.out.println("1. Add new student\n2. Look Up Student by SSN(View/Edit/Delete)\n3. Look Up Student email by Student Number\n4. Print All Students Records(Sorted by Student Number)\n5. Submit a new idea\n6. See best idea for sale\n7. Sell best idea\n8. Serch for idea by idea number\n9. Delete an idea from the idea repository\n10. Save and quit the program");
        System.out.println("Please enter your choice(1-9), then press enter: ");
        int choice = in.nextInt();
        System.out.println("You selected option " + choice);
        

 
}
}
