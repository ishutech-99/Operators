package ArithmeticOperators;



public class increment_opr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Increment
		
		int z = 5;
		++z;
		System.out.println(z);
		
		System.out.println("----------------------------------------------");
		
//		Simple Counter
//		Print numbers from 1 to 5 using increment operator.
		
		
		for(int a= 1;a <=5; a++) {
			System.out.println(a);
		}
		
		System.out.println("----------------------------------------------");
		
//	    Pre vs Post Increment What will be the output?
		
		int a =3;
		System.out.println(a++);
		System.out.println(++a);
		
		System.out.println("----------------------------------------------");
		
//		Even Numbers
//		Print first 5 even numbers using i++.
		
	   int count = 0;
	   for (int i = 1; count <4; i++) {
		   if (i % 2 == 0) {
			System.out.println(i + " ");
			count++;
		}
		
	}
	  
		
	
		
	   System.out.println("----------------------------------------------");
		
		
	}
}
