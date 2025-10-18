package stringOther;

import java.util.Random;

public class AlphaNumericString
{

	 //Create Java code to create random alphanumeric String
	    public static void main(String[] args)
	      {
	        int length = 8;           // length of random string
	        String result = "";
	        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
                     //also we can add special char in above
	        Random rand = new Random();

	        for (int i = 0; i < length; i++)
	           {
	            result += characters.charAt(rand.nextInt(characters.length()));
	           }

	        System.out.println("Random String: " + result);
	          //every exection it create new String
	      }
	

}
