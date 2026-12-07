
public class StudentBST {
    private StudentNode root;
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
                StudentNode newNode = new StudentNode(s);
                root = insert2(root, newNode);
                n++;
                return true;
            }
        }
        return false;
    }

    // Recursive helper method for insertion
    private StudentNode insert2(StudentNode current, StudentNode newNode) {
        if (current == null) {
            return newNode;
        }

        if (newNode.getKey() < current.getKey()) {
            current.setLeft(insert2(current.getLeft(), newNode));
        }
        else {
            current.setRight(insert2(current.getRight(), newNode));
        }

        return current;
    }

    // Searches for a student using their student number
    public Student search(int key) {
        StudentNode current = root;

        while (current != null) {
            if (key == current.getKey()) {
                return current.getStudent();
            }
            else if (key < current.getKey()) {
                current = current.getLeft();
            }
            else {
                current = current.getRight();
            }
        }
        return null;
    }

    // Returns a student's email login
    public String searchEmail(int key) {
        Student s = search(key);

        if (s != null) {
            return s.getEmailLogin();
        }
        return null;
    }

    // Deletes a student using their student number
    public Student delete(int key) {
        Student s = search(key);

        if (s != null) {
            root = delete2(root, key);
            n--;
        }

        return s;
    }

    // Recursive helper method for deletion
    private StudentNode delete2(StudentNode current, int key) {
        if (current == null) {
            return null;
        }

        if (key < current.getKey()) {
            current.setLeft(delete2(current.getLeft(), key));
        }
        else if (key > current.getKey()) {
            current.setRight(delete2(current.getRight(), key));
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
            StudentNode successor = current.getRight();

            while (successor.getLeft() != null) {
                successor = successor.getLeft();
            }

            current.setStudent(successor.getStudent());

            current.setRight(delete2(current.getRight(),
                                     successor.getKey()));
        }

        return current;
    }

    // Prints students in ascending student-number order
    public void traverse() {
        System.out.printf("Student Number", "Last Name", "SSN", "Average Score");
        traverse2(root);
    }

    // Recursive in-order traversal
    private void traverse2(StudentNode current) {
        if (current != null) {
            traverse2(current.getLeft());

            Student s = current.getStudent();

            System.out.printf(s.getStudentNumber(), s.getLastName(), s.getSSN(), s.getAverageScore());

            traverse2(current.getRight());
        }
    }
}