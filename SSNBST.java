//Final Project
//Ayaan, Eb, Sophia
/*This class implements a binary search tree with Student pointer and it also implements serializable so that its information can be stored and reused when the program is restarted. It creates two instance variables. One is an int and the other is a Student pointer.  
To create an instance of this class, it no parameter and below is an example: 
SSNBST objectName = new SSNBST()
To call a method in this class follow this example: objectName.methodName() *some methods require parameters*
*/
import java.io.*;

public class SSNBST implements Serializable{
    private static final long serialVersionUID = 3L;
    private Student root;
    private int n;

    //constructor to instantiate the variables
    public SSNBST(){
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

    //insert() method takes a Student object as a parameter and inserts it in the tree based on ssn
    public boolean insert(Student s) {
        int key = s.getSSN();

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

        if (newNode.getSSN() < current.getSSN()) {
            current.setSSNLeft(insert2(current.getSSNLeft(), newNode));
        }
        else {
            current.setSSNRight(insert2(current.getSSNRight(), newNode));
        }

        return current;
    }

    //search() method takes an integer as a parameter and returns a Student pointer pointing to the Student object which contains that int or null if that int is not found at the end of the search
    public Student search(int ssn) {
        Student current = root;

        while (current != null) {
            if (ssn == current.getSSN()) {
                return current;
            }
            else if (ssn < current.getSSN()) {
                current = current.getSSNLeft();
            }
            else {
                current = current.getSSNRight();
            }
        }
        return null;
    }

    //delete() method takes an int as a parameter and removes the Student object with that int from the tree. Has a return type of Student
    public Student delete(int ssn) {
        Student s = search(ssn);

        if (s != null) {
            root = delete2(root, ssn);
            n--;
        }

        return s;
    }

    // Recursive helper method for deletion
    private Student delete2(Student current, int ssn) {
        if (current == null) {
            return null;
        }

        if (ssn < current.getSSN()) {
            current.setSSNLeft(delete2(current.getSSNLeft(), ssn));
        }
        else if (ssn > current.getStudentNumber()) {
            current.setSSNRight(delete2(current.getSSNRight(), ssn));
        }
        else {
            // No left child
            if (current.getSSNLeft() == null) {
                return current.getSSNRight();
            }

            // No right child
            if (current.getSSNRight() == null) {
                return current.getSSNLeft();
            }

            // Two children
            Student successor = current.getSSNRight();

            while (successor.getSSNLeft() != null) {
                successor = successor.getSSNLeft();
            }

            current = successor;

            current.setSSNRight(delete2(current.getSSNRight(),
                                     successor.getSSN()));
        }
        return current;
    }

    //traverse() method takes no parameter, and prints students in the tree in ascending ssn order order (IF NEEDED)
    public void traverse() {
        traverse2(root);
    }

    // Recursive in-order traversal
    private void traverse2(Student current) {
        if (current != null) {
            traverse2(current.getSSNLeft());

            Student s = current;
            System.out.println( + s.getStudentNumber() + "\t\t\t  |\t" + s.getLastName() + "\t\t\t|\t" + s.getSSN() + "\t|\t" + s.getAverageScore());

            traverse2(current.getSSNRight());
        }
    }
}