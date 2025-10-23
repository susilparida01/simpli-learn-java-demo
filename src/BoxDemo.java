
public class BoxDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Box ob1 = new Box(10,20,30);
		Box ob2 = new Box(100,200,300);
		
		double volume1, volume2;
		volume1 = ob1.volume();
		volume2 = ob2.volume();
		
		System.out.println("Volume is: " + volume1);
		System.out.println("Volume is: " + volume2);

	}

}
