package ArithmeticOperators;

public class divisionOper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		Division
//		Divides one value by another
		
		int x = 12;
		int y = 3;
		System.out.println("Answer is " + x / y);
		
		
//		Sharing chocolates
		int chocolates = 24;
		int friend = 6;
		int getcholcolate = chocolates / friend;
		
		System.out.println("Each friend gets " + getcholcolate);
		
		System.out.println("----------------------------------------------");

//		Splitting money
		
		int money = 100;
		int people = 15;
		int person = money / people;
		
		System.out.println("Each person gets "+ person );
		
		System.out.println("----------------------------------------------");

//		Packing apples

		int apples = 45;
		int basketcapacity = 9;
		int basket = apples / basketcapacity;
		
		System.out.println(basket +" baskets needed");
		
		System.out.println("----------------------------------------------");
		
//		Distance per hour

		int distance = 240;
		int hours = 2;
		int km = distance / hours;
		
		System.out.println(km + " km per hour");
		
		System.out.println("----------------------------------------------");
		
//		Pages per day

		int pages = 60;
		int days = 3;
		int pagePer = pages / days;
		
		System.out.println(pagePer + " pages per day");
		
	}
	
}
