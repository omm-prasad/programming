package Apnacollege;

public class Factorial {
   public static void main(String[]args) {
	   int n=5;
	  System.out.println(recursion(n));
   }
   public static int recursion(int n) {
	   if(n==0||n==1) {
		   return 1;
	   }
	    int total=n*recursion(n-1);
	    return total;
   }
}
