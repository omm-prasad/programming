package recursion;

import java.util.Arrays;

public class Fiboneccic {
   public static void main(String[] args) {
	
	int n=10;
	for(int i=0;i<n;i++) {
		System.out.print(fibonecci(i)+" ");
	}
	
	
   } 
   public static int fibonecci(int n) {
	   if(n==0) {
		   return 0;
	   }
	    if(n==1) {
	    	return 1;
	    }
	    return fibonecci(n-1)+fibonecci(n-2);
	    
	 
	
	
}
   
   
	     
	   
	   
   }

