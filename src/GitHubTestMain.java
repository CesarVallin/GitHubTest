import java.util.Scanner;

public class GitHubTestMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String message = "hello there from Eclipse";
		System.out.println(message);
		
		// Scanner example
		System.out.println("Enter your name ");
		
		Scanner scannerObject = new Scanner(System.in);
		
		String name = scannerObject.nextLine();
		
		System.out.println("Hello " + name + "!");
		
		// This is another change
		System.out.println("Another change to document");
		
		scannerObject.close();
	}

}
