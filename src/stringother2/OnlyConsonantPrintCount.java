package stringother2;

public class OnlyConsonantPrintCount 
{

      //Java code to print and count consonants from given String	
	    public static void main(String[] args)
	      {
	        String str = "Java Programming";
	        str = str.toLowerCase();   // convert to lowercase

	        String consonants = "";
	        int consonantCount = 0;

	        for (int i = 0; i < str.length(); i++)
	          {
	            char ch = str.charAt(i);

	            // check if it's an alphabet
	             if (ch >= 'a' && ch <= 'z')
	               {
	                // check if it's NOT a vowel
	                  if (!(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')) 
	                     {
	                       consonants += ch;
	                       consonantCount++;
	                     }
	               }
	           }

	        System.out.println("Consonants: " + consonants);
	        System.out.println("Total consonants: " + consonantCount);
	     }
	    
}

	
	
	
	

