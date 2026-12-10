/*Final Project
*Ayaan, Eb, Sophia
*/
import java.io.*;

public class SSNBST implements Serializable{
    private static final long serialVersionUID = 3L;
    private StudentNodeSSN root;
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
    public boolean insert(StudentNodeSSN s) {
        int key = s.getSSN();

        if (key >= 0 && key < 10000) {
            if (search(key) == null) {
                StudentNodeSSN newNode = s;
                root = insert2(root, newNode);
                n++;
                return true;
            }
        }
        return false;
    }

    // Recursive helper method for insertion
    private StudentNodeSSN insert2(StudentNodeSSN current, StudentNodeSSN newNode) {
        if (current == null) {
            return newNode;
        }

        if (newNode.getSSN() < current.getSSN()) {
            current.setLeft(insert2(current.getLeft(), newNode));
        }
        else {
            current.setRight(insert2(current.getRight(), newNode));
        }

        return current;
    }

    // Searches for a student using their ssn
    public StudentNodeSSN search(int ssn) {
        StudentNodeSSN current = root;

        while (current != null) {
            if (ssn == current.getSSN()) {
                return current;
            }
            else if (ssn < current.getSSN()) {
                current = current.getLeft();
            }
            else {
                current = current.getRight();
            }
        }
        return null;
    }

    // Deletes a student using their ssn
    public StudentNodeSSN delete(int ssn) {
        StudentNodeSSN s = search(ssn);

        if (s != null) {
            root = delete2(root, ssn);
            n--;
        }

        return s;
    }

    // Recursive helper method for deletion
    private StudentNodeSSN delete2(StudentNodeSSN current, int ssn) {
        if (current == null) {
            return null;
        }

        if (ssn < current.getSSN()) {
            current.setLeft(delete2(current.getLeft(), ssn));
        }
        else if (ssn > current.getStudentNumber()) {
            current.setRight(delete2(current.getRight(), ssn));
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
            StudentNodeSSN successor = current.getRight();

            while (successor.getLeft() != null) {
                successor = successor.getLeft();
            }

            current = successor;

            current.setRight(delete2(current.getRight(),
                                     successor.getSSN()));
        }
        return current;
    }

    // Prints students in ascending student-number order
    public void traverse() {
        traverse2(root);
    }

    // Recursive in-order traversal
    private void traverse2(StudentNodeSSN current) {
        if (current != null) {
            traverse2(current.getLeft());

            StudentNodeSSN s = current;
            System.out.println( + s.getStudentNumber() + "\t\t\t  |\t" + s.getLastName() + "\t\t\t|\t" + s.getSSN() + "\t|\t" + s.getAverageScore());

            traverse2(current.getRight());
        }
    }
}