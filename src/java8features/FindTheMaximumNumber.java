package java8features;


@FunctionalInterface 
interface Max{
	int max(int a,int b,int c);
}  
public class FindTheMaximumNumber {
  public static void main(String[] args) {
	
	  
	  Max max2=(a,b,c)-> Math.max(a, Math.max(b, c));
		 
	     System.out.println(  max2.max(10, 20, 30));
		 System.out.println(max2);
	  }

}

