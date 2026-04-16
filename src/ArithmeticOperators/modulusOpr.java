package ArithmeticOperators;

public class modulusOpr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		Modulus %
//		Returns the division remainder

		int x = 8000;
		int y = 112;
		System.out.println("Answer is " + (x % y));
		System.out.println("----------------------------------------------");
		
//		Leftover pencils after distributing

		int pancils = 29;
		int students = 6;
		int Leftover = pancils % students;
		
		System.out.println("Leftover pencils: " + Leftover);
		
		System.out.println("----------------------------------------------");
		
//		Extra chairs after seating people
		
		int chairs = 100;
		int people = 12;
		int Unused = chairs %  people;
		
		System.out.println("Unused chairs: "+ Unused);
			
		System.out.println("----------------------------------------------");
		
//		Remainder when dividing candies
		
		int candies = 55;
		int kinds = 7;
		int candieleft = candies % kinds;
		
		System.out.println("Candies are left: " + candieleft);
		
		System.out.println("----------------------------------------------");
		
//		Check if number is divisible
		
		int number = 899;
		int divisor = 9;
		int reminder = number % divisor;
		
		System.out.println("Remainder: "+ reminder);
		
		
		System.out.println("----------------------------------------------");
		
//		Leftover minutes after full hours
		
		int minutes = 47;
		int hours = 5;
		int extra = minutes % hours;
		
		System.out.println("Extra minutes: "+ extra);
		
	}

}
