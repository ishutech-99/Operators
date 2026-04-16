package logicalOperators;

public class exe_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	
//	 && operators Logical and eturns true if both statements are true	x < 5 &&  x < 10
	 int x = 3;
	 System.out.println("let's see the answer " + ( x < 5 && x < 10));
	// returns true because 5 is greater than 3 AND 5 is less than 10
	 System.out.println("----------------------------------------------");

//  || operators Logical or Returns true if one of the statements is true x < 5 || x < 4
	 int b = 5;
	 System.out.println("Let's see the Answer " + (b < 5 || b < 4));
	// returns true because one of the conditions are true (5 is greater than 3, but 5 is not less than 4)
	System.out.println("----------------------------------------------");
	
//	! operators Logical not Reverse the result, returns false if the result is true !(x < 5 && x < 10)  
	   int y = 5;
	   System.out.println("Let's see the Answer " + !(y > 3 && y < 10));
	  // returns false because ! (not) is used to reverse the result
	    
	System.out.println("----------------------------------------------");
	}

}
