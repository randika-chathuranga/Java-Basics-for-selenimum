package day4;

import java.util.Arrays;
import java.util.Scanner;


public class ArrayUsage {
	
	public static void main(String args[]) {
		//search an element in array(leaner search[every element is searched])
		int sampleArray[] = {200,300,450,800,100,100};
		int searchElement = 300;
		
		boolean status = false;
		
		
		for(int i=0; i<sampleArray.length; i++) {
			
			if(sampleArray[i] == searchElement) {
				
				System.out.println("element found");
				status = true;
				break;
			}
		}
		
		if(status == false) {
			System.out.println("element not found");
		}
		
		
		
		
		//check how to find how many times one element is included
		int num  = 100;
		int count = 0;
		for(int i=0; i<sampleArray.length; i++) {
					
			if(sampleArray[i] == num) {
				count ++;
			}			
		}
		System.out.println("count is "+count);
		
		
		
		//Sorting array
		/*pre-defined method for print array elements*/
		System.out.println(Arrays.toString(sampleArray));
		Arrays.sort(sampleArray);
		System.out.println(Arrays.toString(sampleArray));
		
		
		
		//reverse array
		for(int i=sampleArray.length-1; i>=0; i--) {
			System.out.println(sampleArray[i]);
		}
		
		
		
		//take inputs from the system
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter something ");
		
		int num1 = sc.nextInt();
		
		System.out.println("Entered input is " + num1);
		
		
		//we can use sc.nextDouble(); for taking decimal numbers
		//we can use sc.next(); for taking strings
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
				
		
	}
}
