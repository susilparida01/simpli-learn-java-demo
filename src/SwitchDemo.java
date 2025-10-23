
public class SwitchDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for (int i = 0; i < 7; i++)                                                       // [0,1,2,3,4,5]
			switch(i) {
			case 0: System.out.println("i is zero");
					break;
			case 1: System.out.println("i is One.");
					break;
			case 2: System.out.println("i is Two.");
					break;
			case 3: System.out.println("i is Three.");
					break;
			case 4: System.out.println("i is Four.");
					break;
			default: System.out.println("i is greater than 4");
			}

	}

}
