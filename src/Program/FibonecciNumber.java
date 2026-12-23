package Program;

public class FibonecciNumber {
	public static int  fibonecci(int n) {
      if(n==0 || n==1) {
    	      return 1;
      }
      int fib1=fibonecci(n-1);
      int fib2=fibonecci(n-2);;
      int sum=fib1+fib2;
     
      System.out.println(sum);
      return 0;
	}
	
	public static void main(String[] args) {
       fibonecci(5);
	}
}
