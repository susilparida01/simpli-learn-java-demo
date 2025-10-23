
public class BreaKLoopDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for (int  i =0; i < 100; i++) {
			if (i == 10) break;  // terminate the loop if i is 10
			System.out.println("i: " +i);
		}
		
		System.out.println("Loop Completed");

	}

}
