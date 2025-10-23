
public class Box {
	
	double w;
	double h;
	double d;
	
	Box(double w, double h, double d){
		this.w = w;
		this.h = h;
		this.d = d;
	}
	
	double volume() {
		return w * h * d;
	}

}
