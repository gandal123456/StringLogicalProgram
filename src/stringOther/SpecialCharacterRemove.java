package stringOther;

public class SpecialCharacterRemove 
{

	
	
	    public static void main(String[] args) 
	    {
	        String str = "@ihf&h!f8";

	        System.out.print("Without special characters: ");

	        for (int i = 0; i < str.length(); i++)
	        {
	            char ch = str.charAt(i);

	            // print only letters and digits
	            if (Character.isLetterOrDigit(ch))
	            {
	                System.out.print(ch);
	            }
	        }
	    }


	
}
