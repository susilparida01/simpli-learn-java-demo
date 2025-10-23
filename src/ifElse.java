
public class ifElse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int month = 12;
		String season;
		
		if (month == 11 || month == 1 || month == 2)
			season = "Winter";
		else if (month == 3 || month == 4 || month == 5)
			season = "Summer";
		else if (month == 6 || month == 7 || month == 8)
			season = "Spring";
		else if (month == 9 || month == 10 || month == 11)
			season = "Rainy";
		else
			season = "Not a Month fall in Year";
		
		System.out.println("The season in month " + month + " is: " + season);

	}

}
