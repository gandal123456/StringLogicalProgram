package stringother2;

public class Vowels_Consonant 
{
	     //Java code to count Vowels and Consonant with their counts
	  public static void main(String[] args)
	    {
	        String str = "Java Programming";
	        str = str.toLowerCase();   // convert to lowercase

	        String vowels = "", consonants = "";;
	       
	        int vowelCount = 0, consonantCount = 0;

	        for (int i = 0; i < str.length(); i++)
	        {
	            char ch = str.charAt(i);

	            if (ch >= 'a' && ch <= 'z')
	                {      // check only letters
	                       if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
	                          {
	                            vowels =vowels+ ch;
	                            vowelCount++;
	                          } 
	                      else
	                         {
	                           consonants =consonants+ ch;
	                           consonantCount++;
	                         }
	            }
	        }

	      System.out.println("Vowels--> " + vowels + " & their Count is : " + vowelCount );
	      System.out.println("Consonants--> " + consonants + " & their Count is : " + consonantCount );
	    }
	
}
