package stringOther1;

import java.util.HashMap;

public class FirstNonRepeating
{
	
	   //Java code to find out first non-repeating characters from given String
	
	    public static void main(String[] args)
	     {
	         String str = "software testing";
	         str = str.replace(" ", ""); // remove spaces if any

	        HashMap<Character, Integer> count= new HashMap<>();

	        // Count frequency of each character
	        for (char ch : str.toCharArray())
	          {
	            count.put(ch, count.getOrDefault(ch, 0) + 1);
	          }

	        // Find first non-repeating character
	        for (char ch : str.toCharArray())
	          {
	            if (count.get(ch) == 1)
	               {
	                System.out.println("First non-repeating character: " + ch);
	                break;
	               }
	           }
	    
      	}
}
