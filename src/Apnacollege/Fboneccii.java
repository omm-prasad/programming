package Apnacollege;

public class Fboneccii {
   public static void main(String[] args) {
	   int n=5;
	   recursion(n);
}
   public static int  recursion(int n) {
	   if((n==0)||(n==1)) {
		   return n;
		   
		  
	   }
	   int f1=recursion(n-1);
	   
		  
	   int f2=recursion(n-2);
	   	   int t=f1+f2;
	   return t;
	  
   }
}
