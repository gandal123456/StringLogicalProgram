
package stringOther;

import java.util.HashMap;

public class OccuranceEachChar
 {
	 // Java program to count character occurrences 	
   public static void main(String[] args)
	     {
	        String  str= "Apple";
                   
	   
	        HashMap<Character, Integer> count= new HashMap<Character, Integer>();
	        	        
	        for (char ch : str.toCharArray()) 
	         {
	            count.put(ch, count.getOrDefault(ch, 0) + 1);  
	            // count.put(Character , Integer);
	         }

	        System.out.println("Result : " + count);
	    }
   
 }
