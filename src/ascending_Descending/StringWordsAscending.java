package ascending_Descending;


import java.util.TreeMap;

public class StringWordsAscending 
{

	//Java code to arrange words by length in Ascending order for given String
	
	    public static void main(String[] args)
	    {
	        String str = "Java is a powerful programming language";

	        String[] words = str.split(" ");  // split into words
	        TreeMap<Integer, String> map = new TreeMap<>(); 

	        // put words in map (key = length)
	        for (String w : words)
	          {
	            map.put(w.length(), map.getOrDefault(w.length(), "") + w + " ");
	          }

	        // print words in ascending order of length
	        System.out.println("Words arranged by length (ascending):");
	        for (String value : map.values())
	          {
	            System.out.print(value);
	          }
	    }
	
}
