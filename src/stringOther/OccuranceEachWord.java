package stringOther;


import java.util.HashMap;


class OccuranceEachWord
 {
	
	// Java program to count each word occurrences 
	   public static void main(String[] args) 
	    {
		   
	    	 String str = "Java is good and Java is must";
	    	 
	         String[] words = str.toLowerCase().split(" "); 
	              // split into individual words and store into Array 

	         HashMap<String, Integer> count = new HashMap<>();

	         for (String word : words) 
	          {
	            count.put(word, count.getOrDefault(word, 0) + 1);
	          }

	         System.out.println("Result : " + count);
	     }
	   
 }



