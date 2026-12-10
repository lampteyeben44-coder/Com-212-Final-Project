/*Final Project
*Ayaan, Eb, Sophia
*/
import java.io.*;

public class SSNBST implements Serializable{
    private static final long serialVersionUID = 3L;
    private Student root;
    private int n;


    public SSNBST(){
        root = null;
        n = 0;
    }

     // Checks whether the tree is empty
    public boolean isEmpty() {
        return root == null;
    }

    // Returns the number of students
    public int length() {
        return n;
    }

    // Inserts a student into the BST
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

    // Searches for a student using their ssn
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

    // Deletes a student using their ssn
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

    // Prints students in ascending student-number order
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