//Final Project
//Ayaan, Eb, Sophia
/*This class implements a binary search tree with Student pointer and it also implements serializable so that its information can be stored and reused when the program is restarted. It creates two instance variables. One is an int and the other is a Student pointer.  
To create an instance of this class, it no parameter and below is an example: 
StudentBST objectName = new StudentBST()
To call a method in this class follow this example: objectName.methodName() *some methods require parameters*
*/
import java.io.*;

public class StudentBST implements Serializable{
    private static final long serialVersionUID = 3L;
    private Student root;
    private int n;

    //constructor to instantiate the variables
    public StudentBST() {
        root = null;
        n = 0;
    }

    // isEmpty() method takes no parameter, but returns a boolean to check whether the tree is empty
    public boolean isEmpty() {
        return root == null;
    }

    //length() metthod take no parameter, returns an int representing the number of students in the tree
    public int length() {
        return n;
    }

    //insert() method takes a Student object as a parameter and inserts it in the tree based on student number
    public boolean insert(Student s) {
        int key = s.getStudentNumber();

        if (key >= 0 && key < 10000) {
            if (search(key) == null) {
                Student newNode = s;
                root = insert2(root, newNode);
                n++;
                return true;
            }
        }
        return false;
    }

    // Recursive helper method for insertion
    private Student insert2(Student current, Student newNode) {
        if (current == null) {
            return newNode;
        }

        if (newNode.getStudentNumber() < current.getStudentNumber()) {
            current.setLeft(insert2(current.getLeft(), newNode));
        }
        else {
            current.setRight(insert2(current.getRight(), newNode));
        }

        return current;
    }

    //search() method takes an integer as a parameter and returns a Student pointer pointing to the Student object which contains that int or null if that int is not found at the end of the search
    public Student search(int studentNumber) {
        Student current = root;

        while (current != null) {
            if (studentNumber == current.getStudentNumber()) {
                return current;
            }
            else if (studentNumber < current.getStudentNumber()) {
                current = current.getLeft();
            }
            else {
                current = current.getRight();
            }
        }
        return null;
    }


    //delete() method takes an int as a parameter and removes the Student object with that int from the tree. Has a return type of Student
    public Student delete(int studNum) {
        Student s = search(studNum);

        if (s != null) {
            root = delete2(root, studNum);
            n--;
        }

        return s;
    }

    // Recursive helper method for deletion
    private Student delete2(Student current, int studNum) {
        if (current == null) {
            return null;
        }

        if (studNum < current.getStudentNumber()) {
            current.setLeft(delete2(current.getLeft(), studNum));
        }
        else if (studNum > current.getStudentNumber()) {
            current.setRight(delete2(current.getRight(), studNum));
        }
        else {
            // No left child
            if (current.getLeft() == null) {
                return current.getRight();
            }

            // No right child
            if (current.getRight() == null) {
                return current.getLeft();
            }

            // Two children
            Student successor = current.getRight();

            while (successor.getLeft() != null) {
                successor = successor.getLeft();
            }

            current = successor;

            current.setRight(delete2(current.getRight(),
                                     successor.getStudentNumber()));
        }

        return current;
    }

    //traverse() method takes no parameter, and prints students in the tree in ascending student number order 
    public void traverse() {
        System.out.printf("Student Number \t\t  |\tLast Name\t\t|\tSSN\t|\tAverage Score\n");
        traverse2(root);
    }

    // Recursive in-order traversal
    private void traverse2(Student current) {
        if (current != null) {
            traverse2(current.getLeft());

            Student s = current;
            System.out.println("--------------------------------------------------------------------------------------------------------");
            System.out.println( + s.getStudentNumber() + "\t\t\t  |\t" + s.getLastName() + "\t\t\t|\t" + s.getSSN() + "\t|\t" + s.getAverageScore());

            traverse2(current.getRight());
        }
    }
}