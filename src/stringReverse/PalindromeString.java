package stringReverse;

public class PalindromeString 
{
	   //Java code to check given String is Palindrome/not.
	    public static void main(String[] args) 
	    {
	        String str = "madam";
	        String rev = "";

	        // Reverse the string manually
	        for (int i = str.length()-1; i >= 0; i--)
	          {
	            rev += str.charAt(i);
	          }

	        // Compare original and reversed strings
	        if (str.equalsIgnoreCase(rev))
	          {
	            System.out.println(str + " : is a palindrome string.");
	          } 
	        else
	          {
	            System.out.println(str + " : is not a palindrome string.");
	          }
	   }
	

}
