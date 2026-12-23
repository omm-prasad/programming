package recursion;

public class CalculateSum {
public static void main(String[] args) {
	 int n=12345;
	 int sum=0;
	 System.out.println(fib(n,0));
	 }
	 public static int fib(int n,int sum) {
		 if(n==0) {
			 return sum;
		 }
		int rem=n%10;
		
		 
		sum+=rem;
		
		return fib(n=n/10,sum);
		
		
		 
	 }
}
		

