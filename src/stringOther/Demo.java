package stringOther;

import java.util.HashMap;

public class Demo
{

	
	
	
	    public static void main(String[] args)
	    {
	        int[] a= {10, 25, 5, 60, 45, 60, 2};

	        if (a.length < 2) 
	          {
	            System.out.println("Array should have at least 2 elements.");
	            return;
	          }

	        int largest = Integer.MIN_VALUE;
	        int secondLargest = Integer.MIN_VALUE;
	        int smallest = Integer.MAX_VALUE;

	        for (int num : a)
	        {
	            // Find largest and second largest
	            if (num > largest)
	               {
	                secondLargest = largest;
	                largest = num;
	               } 
	            else if (num > secondLargest && num != largest)
	              {
	                secondLargest = num;
	              }

	            // Find smallest
	            if (num < smallest) 
	             {
	                smallest = num;
	              }
	        }

	        System.out.println("Largest element: " + largest);
	        System.out.println("Second largest element: " + secondLargest);
	        System.out.println("Smallest element: " + smallest);
	    }
	


	

	
	
	
}
