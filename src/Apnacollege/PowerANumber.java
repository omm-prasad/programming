package Apnacollege;

public class PowerANumber {
   public static void main(String[] args) {
	 int n=84794;
	 int count=powerOfNumber(n);
	 System.out.println(count);
}
   public static int powerOfNumber(int n) {
	   
	   int sum=0;
	   if(n==0) {
		   return 0;
	   }
	  sum= powerOfNumber(n=n/10);
	  sum=sum+1;
	  return sum;
	   
   }
}
