package stringReverse;

public class ReverseEachWord 
{	

    //Java code to reverse each word of given String
	
	    public static void main(String[] args) 
	    {
	        String str = "Java is fun";
	        
	        String[] words = str.split(" ");   // words=["Java","is","fun"]
	        
	       

	        for (String word : words)
	        {
	            String r = "";

	            // reverse each word
	            for (int i = 0; i < word.length(); i++)
	            {
	                r = word.charAt(i) + r;  
	            }

	              System.out.print(r+" ");
	           
	        }

	                  
	    }
	

}
