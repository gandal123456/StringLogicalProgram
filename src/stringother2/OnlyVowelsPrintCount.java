package stringother2;

public class OnlyVowelsPrintCount 
 {
	 //Java code to count and print vowels from given String
	    public static void main(String[] args) 
	     {
	        String str = "Java Programming";
	        str = str.toLowerCase();   // convert to lowercase

	        String vowels = "";
	        int vowelCount = 0;

	        for (int i = 0; i < str.length(); i++)
	          {
	             char ch = str.charAt(i);

	              // check if character is a vowel
	              if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
	                 {
	            	 vowels =vowels+ ch;
                     vowelCount++;
	                 }
	          }

	        System.out.println("Vowels: " + vowels);
	        System.out.println("Total vowels: " + vowelCount);
	    }
}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


