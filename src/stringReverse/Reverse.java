package stringReverse;

public class Reverse
{
	
        //Program for Reverse  each character of given String 	
	  public static void main(String[] args) 
	  {		  		  
	        String str= "Hello World";         //length of String is 11
	                       
	        String r= "";                      //creating empty String
        	        
	        for (int i = 0; i < str.length(); i++)
	          {	          	          
	            r = str.charAt(i)+r; 	          
	          }
	        
	    System.out.println("reversed String is : " + r);	
	    
	                  //OR by using reverse()
	    
		// Object Initialised
        StringBuilder rev= new StringBuilder();

        // Appending elements of str in rev
        rev.append(str);

        // reverse StringBuilder rev
        rev.reverse();

        // print reversed String
        System.out.println("reversed String is : " + rev);	        	                       
	               
	 }	
	
}
