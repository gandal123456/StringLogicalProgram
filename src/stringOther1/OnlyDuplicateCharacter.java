package stringOther1;

import java.util.HashMap;

public class OnlyDuplicateCharacter
{

	//Java code to print only duplicate/repeated characters from String with their count
	
	    public static void main(String[] args) 
	    {
	        String str = "QA Automation";
	        str = str.toLowerCase().replace(" ", ""); // remove spaces and made all lowercase

	          
	        HashMap<Character, Integer> count = new HashMap<>();

	        // count frequency of each character
	        for (char ch : str.toCharArray())
	          {
	            count.put(ch, count.getOrDefault(ch, 0) + 1);
	          }

	        // print only characters that appear more than once and their count
	        System.out.println("Duplicate characters: ");
	        
	        for (char ch : count.keySet()) 
	          {
	            if (count.get(ch) > 1) 
	              {
	            	 System.out.println(ch + " → " + count.get(ch) + " times");
	              }
	          }	    
	    }
		
}
