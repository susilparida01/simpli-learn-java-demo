
public class OverloadDemo {
	
	void test() {
		System.out.println("No parameters");
	}
	
	void test(int a) {
		System.out.println("a: " + a);
	}
	
	void test(int a, float b) {
		System.out.println("a: " + a + " b: " + b);
	}
	
	void test(float b, int a) {
		System.out.println("b:" + b + "a: " + a);
	}
	
	double test(double a) {
		System.out.println("a:" + a );
		return 0;
	}

}
