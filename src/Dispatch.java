
//Dynamic Method Dispatch

public class Dispatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A a = new A();   // object of type A
		B b = new B();   // object of type B
		C c = new C();   // object of type c
		
		A r;  // Obtain a reference of type A
		r = a; // r refers to an object A
		r.itsme();   // calls A's version of itsme
		
		r = b; //r referes to a B object
		r.itsme(); // calls B's version of itsme
		
		r = c; //r referes to a C object
		r.itsme(); // calls C's version of itsme

	}

}
