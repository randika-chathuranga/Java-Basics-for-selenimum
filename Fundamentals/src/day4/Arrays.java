package day4;

public class Arrays {
	public static void main(String args[]) {
		/*Approach 01- can use when know the array value quantity*/
		
		//1)declare an array
		int testArray[] = new int[2];
		
		//2)add values to array
		testArray[0]=100;
		testArray[1]=100;
		
		
		
		/*Approach 02*/
		int a[] = {100,200,300};
		
		//print elements
		System.out.println(a[0]);
		
		//find length of array
		System.out.println(a.length);
		
		
		
		
		//read all the values in array
		for(int i=0; i<a.length; i++) {
			System.out.println(a[i]);
		}
		
		
		//enhanced for loop
		for(int x:a) {
			System.out.println(x);
		}
		
		//check two dimentional array
	}

}
