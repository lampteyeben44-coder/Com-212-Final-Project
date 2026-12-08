import java.io. *;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Test5 {
    public static void main(String[] args) {
    	PrintWriter out = null;
    	try  {
    		Scanner in = new Scanner(System.in);
    	    out = new PrintWriter("output.txt");
    	    readWrite(in,out);
    	}
    	catch(IOException e) {
    		System.out.println("Input/output error " + e);
    	}
    	catch(InputMismatchException e) {
        	System.out.println("The program is being haulted.");
        	System.out.println("The last entry was not a number.");
        	System.out.println();
        }
    	finally {
    		out.close();
    	}
    }
    
    //public static method
    public static void readWrite(Scanner in, PrintWriter out) throws IOException, InputMismatchException {
    		System.out.print("Enter number: ");
    		int inputNum = in.nextInt();
    		out.println(2 * inputNum);
    		readWrite(in, out);
    }
}