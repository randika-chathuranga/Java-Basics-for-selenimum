package day5;

public class StringHandle {
	
	public static void main(String args[]) {
		//simply declare the variable
		String name = "Randika";
		
		//create new object and create new variable
		String name2 = new String("welcome");
		
		//length() => number of charactors in string
		System.out.println(name2.length());
		
		//concat() => join strings
		System.out.println(name.concat(name2));
		
		//trim() => remove the spaces right and left sides
		String s = "     set   ";
		System.out.println(s);
		System.out.println(s.trim());
		
		
		//charAt() => return a charactor from a string based on Index
		s.charAt(3);
		
		
		//contains() => returns true/false
		s.contains("a");
		
		//equals() => compare strings
		//s1.equals(s2)
		
		
		//replace() => replace single/multiple(sequence) of characters in a string
		//s1.replace('e', 'E')
		
		
		//SUBSTRING => extract some portion of the complete string .   ex ("wel", "com")
		//s1.substring(starting_index, ending_index)
		
		
		
		//toUpperCase()
		
		
		//split() => split the string into multiple parts based on delimeter(ex: @, ., space)
		/*s=abc123@gmail.com
		
		
		
		String a[] = s.split("@")   //split in to two parts===> abc   | gmail.com
		
		
		
		for taking the first part
		sout(a[0]);  this will return "abc"
		
		*/
		
		//Try to reverse the String
		
		//string buffer, string builder
		
		//immutable & Mutable
		
		//String comparison(Equal/)
		
		
		
		
		
		
	}
}
