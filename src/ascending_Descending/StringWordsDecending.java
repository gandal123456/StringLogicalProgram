package ascending_Descending;

import java.util.Collections;
import java.util.TreeMap;

public class StringWordsDecending
{
	
// Java code to arrange words by length in Decending Order	for given String
	    public static void main(String[] args) 
	      {
	        String str = "Java is a powerful programming language";

	        String[] words = str.split(" ");  // split string into words
	        TreeMap<Integer, String> map = new TreeMap<>(Collections.reverseOrder()); 

	        // store words in map (key = word length)
	        for (String w : words)
	          {
	            map.put(w.length(), map.getOrDefault(w.length(), "") + w + " ");
	          }

	        // print words from longest to shortest
	        System.out.println("Words arranged by length (descending):");
	        for (String value : map.values()) 
	          {
	            System.out.print(value);
	          } 
	    }
		
}
