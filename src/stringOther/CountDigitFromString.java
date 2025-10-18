package stringOther;

public class CountDigitFromString 
{
	
	    //Java code to print sum of digit from given String
	    public static void main(String[] args)
	    {
	        String str = "df7f7fas8f2";
	        int sum = 0;

	        // Loop through each character
	        for (int i = 0; i < str.length(); i++) 
	          {
	              char ch = str.charAt(i);

	               // Check if character is a digit
	              if (Character.isDigit(ch)) 
	                {
	                  sum=sum + Character.getNumericValue(ch); 
	                }
	          }

	        System.out.println("Sum of digits: " + sum);
	  }
	

}
