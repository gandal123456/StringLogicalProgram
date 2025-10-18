package stringOther;

public class SpecialCharacterPrint
{

	 // Java code to print only Special Characters from given String
	 public static void main(String[] args) 
	  {
	        String str = "@ihf&h!f8";

	        System.out.print("Special characters: ");

	        for (int i = 0; i < str.length(); i++) 
	         {
	            char ch = str.charAt(i);

	                  
	             // check if NOT letter or digit and print
	            
	            if (!Character.isLetterOrDigit(ch))
	              {
	                System.out.print(ch);
	              }
	         }   
	  }      
}
