
public class StudentArray {
    private Student[] a;
    private int n;

    // Initialising instance variables
    public StudentArray() {
        a = new Student[10000];
        n = 0;
    }

    // Inserts a student using their SSN as the index
    public boolean insert(Student s) {
        int index = s.getStudentNumber();

        if (index >= 0 && index < 10000) {
            if (a[index] == null) {
                a[index] = s;
                n++;
                return true;
            }
        }
        return false;
    }

    // Searches for a student using their SSN
    public Student search(int id) {
        if (id >= 0 && id < 10000) {
            return a[id];
        }
        return null;
    }

    // Deletes a student using their SSN
    public Student delete(int id) {
        if (id >= 0 && id < 10000) {
            if (a[id] != null) {
                Student temp = a[id];
                a[id] = null;
                n--;
                return temp;
            }
        }
        return null;
    }

    // Checks whether the array is empty
    public boolean isEmpty() {
        return n == 0;
    }

    // Returns the number of students stored
    public int length() {
        return n;
    }

    // Checks whether the array is full
    public boolean isFull() {
        return n == 10000;
    }
}