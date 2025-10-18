package stringReverse;

public class CountS {

	public static void main(String[] args)
	{

              String str="Hello Java";
             
              //count entire characters 
              System.out.println(str.length()); 
            
                  //AND
              
              //count words 
              String[] ans=str.split("\\s");
              
              System.out.println(ans.length);
              
     //split used to convert String into array where is whitespace,then length
	}

}
