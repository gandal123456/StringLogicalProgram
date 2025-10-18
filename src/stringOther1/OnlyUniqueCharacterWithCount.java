package stringOther1;

import java.util.HashMap;

public class OnlyUniqueCharacterWithCount
{

	//Java code to print only Unique Character from given String
	
    public static void main(String[] args) 
      {
          String str = "QA Automation";
          str = str.replace(" ", "");              // remove space between 2 word

          HashMap<Character, Integer> count = new HashMap<>();

        // count frequency of each character
          for (char ch : str.toCharArray())
            {
              count.put(ch, count.getOrDefault(ch, 0) + 1);
            }
    
       // print only characters that appear once
         for (char ch : str.toCharArray()) 
           {
            if (count.get(ch) == 1) 
              {
                System.out.print(ch);  // need space between each char then > Syso(ch+" ");
              }
           }
      }	
	
	
	
	
	
	
	
	
}
