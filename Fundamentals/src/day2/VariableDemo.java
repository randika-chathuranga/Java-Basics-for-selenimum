package day2;

public class VariableDemo {
	
	public static void main(String args[]) {
		int number = 10;         //declare and assign value
		String text = "Randika";
		
		System.out.println(number*2);
		System.out.println(text);
		
		
		//if all the variables belongs to same data type
		int a=10, b=20, c=30;
		System.out.println("a = " + a + " b = "+ b + " c = "+c);
		
		
		if(a>b) {
			System.out.println("This is not valid");
		}else {
			System.out.println("valid");
		}
		
		
		
		//increment and decrement in post and pre
		int res = a++;  /*post increment*/
		System.out.println(a);
		
		int res1 = ++a;
		System.out.println(a);  /*pre increment*/
		
		
		
		//Ternary operators
		int x = (1==1) ? 100 : 200;
		System.out.println(x);
	}

}
