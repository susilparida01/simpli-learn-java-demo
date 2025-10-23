import java.util.Scanner;

public class DemoClassExample {
	
	//User defined method
	public static int findEvenOdd(int num) {
		//Method body
		num = num + 20;
		return num;
				
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number: ");
		
		// Reading value from user
		int num = scan.nextInt();
		
		//Method calling
		int a = findEvenOdd(num);
		System.out.println("Value of a = " + a);
		scan.close();

	}

}
