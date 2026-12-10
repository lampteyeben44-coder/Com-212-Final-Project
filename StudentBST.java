import java.io.*;

public class StudentBST implements Serializable{
    private static final long serialVersionUID = 3L;
    private Student root;
    private int n;

    // Initialising instance variables
    public StudentBST() {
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

    // Searches for a student using their student number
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

    /*// Returns a student's email login
    public String searchEmail(int studentNumber) {
        Student s = search(studentNumber);

        if (s != null) {
            return s.getEmailLogin();
        }
        return null;
    }
    */

    // Deletes a student using their student number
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

    // Prints students in ascending student-number order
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