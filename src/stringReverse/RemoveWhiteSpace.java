package stringReverse;

public class RemoveWhiteSpace 
{

	
       //Java code to remove white Spaces from given String 
	    public static void main(String[] args)
	    {
	        String str = "  Software Testing  ";
	        String result = "";

	        for (int i = 0; i < str.length(); i++)
	          {
	            if (str.charAt(i) != ' ') 
	              { // skip spaces
	                result += str.charAt(i);
	              }
	          }

	        System.out.println("Without spaces: " + result);
	    }
	

	
	
}
